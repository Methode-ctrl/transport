package views.Admin;

import controller.Admin.BusAdminController;
import model.Bus;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class BusAdminView extends JPanel {
    private JTable table;
    private DefaultTableModel tableModel;
    private JButton btnAjouter, btnModifier, btnSupprimer;
    private BusAdminController controller;

    public BusAdminView() {
        setLayout(new BorderLayout());

        tableModel = new DefaultTableModel(new Object[]{"ID", "Plaque", "Modèle", "ID Employé", "ID Agence"}, 0);
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel panelBtns = new JPanel();
        btnAjouter = new JButton("Ajouter");
        btnModifier = new JButton("Modifier");
        btnSupprimer = new JButton("Supprimer");

        panelBtns.add(btnAjouter);
        panelBtns.add(btnModifier);
        panelBtns.add(btnSupprimer);
        add(panelBtns, BorderLayout.SOUTH);

        controller = new BusAdminController(this);
        controller.loadBuses();

        btnAjouter.addActionListener(e -> controller.ajouterBus());
        btnModifier.addActionListener(e -> controller.modifierBus());
        btnSupprimer.addActionListener(e -> controller.supprimerBus());
    }

    public void setBusList(List<Bus> busList) {
        tableModel.setRowCount(0);
        for (Bus b : busList) {
            tableModel.addRow(new Object[]{
                b.getId(), b.getNumeroPlaque(), b.getModele(), b.getIdEmploye(), b.getIdAgence()
            });
        }
    }

    public int getSelectedBusId() {
        int row = table.getSelectedRow();
        if (row == -1) return -1;
        return (int) tableModel.getValueAt(row, 0);
    }

    public Bus getSelectedBus() {
        int row = table.getSelectedRow();
        if (row == -1) return null;
        return new Bus(
            (int) tableModel.getValueAt(row, 0),
            (int) tableModel.getValueAt(row, 3),
            (int) tableModel.getValueAt(row, 4),
            (String) tableModel.getValueAt(row, 1),
            (String) tableModel.getValueAt(row, 2)
        );
    }
}
