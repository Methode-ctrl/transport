package views.Admin;

import dao.AgenceDAO;
import model.Agence;
import model.Trajet;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.List;

public class TrajetFormDialog extends JDialog {
    private JTextField departField, arriveeField, dateField, heureField;
    private JComboBox<Agence> agenceComboBox;
    private boolean saved = false;

    public TrajetFormDialog(Frame parent, Trajet trajet) {
        super(parent, trajet == null ? "Ajouter un Trajet" : "Modifier le Trajet", true);
        setLayout(new GridLayout(6, 2, 10, 10));
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);

        departField = new JTextField(trajet != null ? trajet.getVilleDepart() : "", 20);
        arriveeField = new JTextField(trajet != null ? trajet.getVilleArrivee() : "", 20);
        dateField = new JTextField(trajet != null && trajet.getDateDepart() != null ?
                                   trajet.getDateDepart().toString() : LocalDate.now().toString(), 20);
        heureField = new JTextField(trajet != null && trajet.getHeureDepart() != null ?
                                    trajet.getHeureDepart().toString() : "08:00", 20);

        agenceComboBox = new JComboBox<>();
        loadAgences();
        if (trajet != null) {
            selectAgenceById(trajet.getId_agence());
        }

        add(new JLabel("Ville de départ:"));
        add(departField);
        add(new JLabel("Ville d'arrivée:"));
        add(arriveeField);
        add(new JLabel("Date de départ (yyyy-MM-dd):"));
        add(dateField);
        add(new JLabel("Heure de départ (HH:mm):"));
        add(heureField);
        add(new JLabel("Agence:"));
        add(agenceComboBox);

        JButton saveButton = new JButton("Enregistrer");
        saveButton.addActionListener(e -> {
            if (validateFields()) {
                saved = true;
                setVisible(false);
                dispose();
            }
        });

        JButton cancelButton = new JButton("Annuler");
        cancelButton.addActionListener(e -> {
            setVisible(false);
            dispose();
        });

        add(saveButton);
        add(cancelButton);

        pack();
        setLocationRelativeTo(parent);
        departField.requestFocusInWindow();
    }

    private void loadAgences() {
        try {
            List<Agence> agences = new AgenceDAO().getAll();
            for (Agence a : agences) {
                agenceComboBox.addItem(a);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erreur de chargement des agences: " + e.getMessage());
        }
    }

    private void selectAgenceById(long id_agence) {
        for (int i = 0; i < agenceComboBox.getItemCount(); i++) {
            Agence a = agenceComboBox.getItemAt(i);
            if (a.getId() == id_agence) {
                agenceComboBox.setSelectedIndex(i);
                break;
            }
        }
    }

    private boolean validateFields() {
    try {
        if (departField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Veuillez saisir la ville de départ.");
            departField.requestFocus();
            return false;
        }

        if (arriveeField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Veuillez saisir la ville d'arrivée.");
            arriveeField.requestFocus();
            return false;
        }

        if (departField.getText().trim().equalsIgnoreCase(arriveeField.getText().trim())) {
            JOptionPane.showMessageDialog(this, "La ville de départ et d'arrivée ne peuvent pas être identiques.");
            return false;
        }

        LocalDate date = getDateDepart();
        if (date == null) {
            JOptionPane.showMessageDialog(this, "Date de départ invalide ou vide. Veuillez saisir une date au format yyyy-MM-dd.");
            dateField.requestFocus();
            return false;
        }

        LocalTime.parse(heureField.getText().trim());

        if (agenceComboBox.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Veuillez sélectionner une agence.");
            return false;
        }

        return true;

    } catch (DateTimeParseException e) {
        JOptionPane.showMessageDialog(this, "Format incorrect. Utilisez yyyy-MM-dd pour la date et HH:mm pour l'heure.");
        return false;
    }
}


    public boolean isSaved() {
        return saved;
    }

    public String getDepart() {
        return departField.getText().trim();
    }

    public String getArrivee() {
        return arriveeField.getText().trim();
    }

    // public LocalDate getDateDepart() {
    //     return LocalDate.parse(dateField.getText().trim());
    // }
    public LocalDate getDateDepart() {
    try {
        String dateText = dateField.getText().trim();
        if (dateText.isEmpty()) {
            return null; // ou LocalDate.now() si tu préfères une valeur par défaut
        }
        return LocalDate.parse(dateText);
    } catch (DateTimeParseException e) {
        return null; // Ou lever une exception si tu préfères
    }
}


    public LocalTime getHeureDepart() {
        return LocalTime.parse(heureField.getText().trim());
    }

    public long getSelectedAgence() {
        Agence agence = (Agence) agenceComboBox.getSelectedItem();
        return (agence != null) ? agence.getId() : -1;
    }
}
