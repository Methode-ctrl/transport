package views.Employe;

import dao.EmployeDAO;
import model.Incident;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class IncidentEmployeFormDialog extends JDialog {

    private JTextField typeField;
    private JTextField localisationField;
    private JComboBox<Integer> employeComboBox;
    private JButton btnSave, btnCancel;
    private Incident incident;
    private boolean confirmed = false;

    public IncidentEmployeFormDialog() {
       super((Frame) null, "Ajouter un incident", true);
        setSize(400, 300);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Type Incident
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Type Incident:"), gbc);
        gbc.gridx = 1;
        typeField = new JTextField();
        formPanel.add(typeField, gbc);

        // Localisation
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Localisation:"), gbc);
        gbc.gridx = 1;
        localisationField = new JTextField();
        formPanel.add(localisationField, gbc);

        // ID Employé
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Employé (ID):"), gbc);
        gbc.gridx = 1;
        employeComboBox = new JComboBox<>();
        try {
            loadEmployeIds();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erreur lors du chargement des employés: " + e.getMessage());
        }
        formPanel.add(employeComboBox, gbc);

        // Boutons
        JPanel buttonPanel = new JPanel();
        btnSave = new JButton("Enregistrer");
        btnCancel = new JButton("Annuler");

        btnSave.addActionListener(e -> enregistrerIncident());
        btnCancel.addActionListener(e -> {
            confirmed = false;
            dispose();
        });

        buttonPanel.add(btnSave);
        buttonPanel.add(btnCancel);

        add(formPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private static Frame getParen() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getParen'");
    }

    private void loadEmployeIds() throws SQLException {
        EmployeDAO employeDAO = new EmployeDAO();
        List<Integer> ids = employeDAO.getAllEmployeIds();
        for (Integer id : ids) {
            employeComboBox.addItem(id);
        }
    }

    private void enregistrerIncident() {
        try {
            String type = typeField.getText().trim();
            String localisation = localisationField.getText().trim();
            int idEmploye = (Integer) employeComboBox.getSelectedItem();

            if (type.isEmpty() || localisation.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Veuillez remplir tous les champs.");
                return;
            }

            incident = new Incident();
            incident.setTypeIncid(type);
            incident.setDateIncid(LocalDate.now());
            incident.setLocalisation(localisation);
            incident.setIdEmploye(idEmploye);

            confirmed = true;
            dispose();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erreur: " + e.getMessage());
        }
    }

    public Incident getIncident() {
        return incident;
    }

    public boolean isConfirmed() {
        return confirmed;
    }
}
