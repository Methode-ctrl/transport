package views.Admin;

import controller.Admin.EmployeAdminController;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class EmployeAdminView extends JPanel {
    private JTable table;
    private DefaultTableModel tableModel;
    private JButton btnAjouter, btnModifier, btnSupprimer;
    private EmployeAdminController controller;

    public EmployeAdminView() {
        setLayout(new BorderLayout());

        tableModel = new DefaultTableModel(new Object[]{"ID", "Nom", "Prénom", "Poste", "Téléphone", "Email", "ID Agence"}, 0);
        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);

        JPanel panelBtn = new JPanel();
        btnAjouter = new JButton("Ajouter");
        btnModifier = new JButton("Modifier");
        btnSupprimer = new JButton("Supprimer");
        panelBtn.add(btnAjouter);
        panelBtn.add(btnModifier);
        panelBtn.add(btnSupprimer);

        add(scrollPane, BorderLayout.CENTER);
        add(panelBtn, BorderLayout.SOUTH);

        controller = new EmployeAdminController(this);
        controller.loadEmployes();

        btnAjouter.addActionListener(e -> controller.ajouterEmploye());
        btnModifier.addActionListener(e -> controller.modifierEmploye());
        btnSupprimer.addActionListener(e -> controller.supprimerEmploye());
    }

    public JTable getTable() {
        return table;
    }

    public DefaultTableModel getTableModel() {
        return tableModel;
    }
}
