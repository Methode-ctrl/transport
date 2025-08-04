package views.Employe;

import controller.Employe.IncidentEmployeController;
import dao.IncidentDAO;
import model.Incident;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class IncidentEmployeView extends JPanel {
    private JTable table;
    private DefaultTableModel model;
    private JButton btnAjouter, btnModifier, btnSupprimer;
    private IncidentEmployeController controller;

    public IncidentEmployeView(IncidentEmployeController controller) {
        this.controller = controller;
        initComponents();
        initEvents();
    }

    private void initComponents() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        model = new DefaultTableModel(new String[]{"ID", "Type", "Date", "Localisation", "Employé"}, 0) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setRowHeight(25);

        JScrollPane scrollPane = new JScrollPane(table);

        JPanel buttonPanel = new JPanel();
        btnAjouter = new JButton("Ajouter");
        btnModifier = new JButton("Modifier");
        btnSupprimer = new JButton("Supprimer");

        buttonPanel.add(btnAjouter);
        buttonPanel.add(btnModifier);
        buttonPanel.add(btnSupprimer);

        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void initEvents() {
        btnAjouter.addActionListener(e -> controller.ajouterIncident());
        btnModifier.addActionListener(e -> controller.modifierIncident());
        btnSupprimer.addActionListener(e -> controller.supprimerIncident());
    }

    public int getSelectedIncidentId() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow != -1) {
            return (int) model.getValueAt(selectedRow, 0);
        }
        return -1;
    }

    public void setIncidentData(List<Incident> incidents) {
        model.setRowCount(0);
        for (Incident i : incidents) {
            model.addRow(new Object[]{
                i.getId(),
                i.getTypeIncid(),
                i.getDateIncid(),
                i.getLocalisation(),
                i.getIdEmploye()
            });
        }
    }

    public void refreshTable() {
    try {
        IncidentDAO dao = new IncidentDAO();
        List<Incident> incidents = dao.getAllIncidents(); // Méthode correcte à utiliser
        setIncidents(incidents); // Met à jour la JTable avec la nouvelle liste
    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this, "Erreur lors du rechargement de la liste : " + ex.getMessage());
    }
}

    private void setIncidents(List<Incident> incidents) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setIncidents'");
    }


}
