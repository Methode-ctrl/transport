package views.Admin;

import controller.Admin.BrancheAdminController;
import model.Branche;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class BrancheAdminView extends JPanel {
    private JTable table;
    private DefaultTableModel model;
    private final BrancheAdminController controller;

    public BrancheAdminView(BrancheAdminController controller, List<Branche> branches) {
        this.controller = controller;
        setLayout(new BorderLayout());

        model = new DefaultTableModel(new String[]{"ID", "Nom", "Adresse", "ID Agence"}, 0);
        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);

        JPanel btnPanel = new JPanel();
        JButton btnAjouter = new JButton("Ajouter");
        JButton btnModifier = new JButton("Modifier");
        JButton btnSupprimer = new JButton("Supprimer");

        btnPanel.add(btnAjouter);
        btnPanel.add(btnModifier);
        btnPanel.add(btnSupprimer);

        add(scrollPane, BorderLayout.CENTER);
        add(btnPanel, BorderLayout.SOUTH);

        setData(branches);

        btnAjouter.addActionListener(e -> controller.ajouterBranche());
        btnModifier.addActionListener(e -> controller.modifierBranche(getSelectedBranche()));
        btnSupprimer.addActionListener(e -> controller.supprimerBranche(getSelectedBranche()));
    }

    public void setData(List<Branche> branches) {
        model.setRowCount(0);
        for (Branche b : branches) {
            model.addRow(new Object[]{b.getIdBranche(), b.getNom(), b.getAdresse(), b.getIdAgence()});
        }
    }

    public Branche getSelectedBranche() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) return null;

        long id = Long.parseLong(model.getValueAt(selectedRow, 0).toString());
        String nom = model.getValueAt(selectedRow, 1).toString();
        String adresse = model.getValueAt(selectedRow, 2).toString();
        long idAgence = Long.parseLong(model.getValueAt(selectedRow, 3).toString());

        return new Branche(id, nom, adresse, idAgence);
    }
}
