package views;

//import model.Agence;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class AgenceView extends JPanel {
    public JTable table;
    public DefaultTableModel model;
    public JTextField txtNom, txtAdresse, txtTelephone;
    public JButton btnModifier, btnAjouter, btnSupprimer;

    public AgenceView() {
        setLayout(new BorderLayout());

        // Tableau
        model = new DefaultTableModel(new String[] { "ID", "Nom", "Adresse", "Telephone" }, 0);
        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // Formulaire
        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createTitledBorder("Informations Agence"));

        formPanel.add(new JLabel("Nom :"));
        txtNom = new JTextField();
        formPanel.add(txtNom);

        formPanel.add(new JLabel("Adresse :"));
        txtAdresse = new JTextField();
        formPanel.add(txtAdresse);

        formPanel.add(new JLabel("Telephone :"));
        txtTelephone = new JTextField();
        formPanel.add(txtTelephone);

        // Boutons
        btnModifier = new JButton("Modifier");
        btnAjouter = new JButton("Ajouter");
        btnSupprimer = new JButton("Supprimer");
        formPanel.add(btnModifier);
        formPanel.add(btnAjouter);
        // formPanel.add(btnSupprimer);

        // Bas de page
        JPanel south = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        south.add(btnSupprimer);

        add(south, BorderLayout.SOUTH);
        add(formPanel, BorderLayout.NORTH);
    }

    public void clearForm() {
        txtNom.setText("");
        txtAdresse.setText("");
        txtTelephone.setText("");
        table.clearSelection();
    }

    public void remplirFormDepuisTable() {
        int row = table.getSelectedRow();
        if (row >= 0) {
            txtNom.setText(model.getValueAt(row, 1).toString());
            txtAdresse.setText(model.getValueAt(row, 2).toString());
            txtTelephone.setText(model.getValueAt(row, 3).toString());
        }
    }

    public int getSelectedId() {
        int row = table.getSelectedRow();
        return (row >= 0) ? Integer.parseInt(model.getValueAt(row, 0).toString()) : -1;
    }
}
