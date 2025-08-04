package views.Admin;

import dao.HoraireDAO;
import model.Horaire;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class HoraireFormDialog extends JDialog {
    private boolean succeeded;
    private final JComboBox<ComboItem> cmbEmploye = new JComboBox<>();
    private final JComboBox<ComboItem> cmbTrajet = new JComboBox<>();
    private final JTextField txtDate = new JTextField();
    private final JTextField txtHeure = new JTextField();
    private JButton btnSave;
    private JButton btnCancel;
    
    private Horaire horaire;
    private final HoraireDAO horaireDAO = new HoraireDAO();
    
    // Couleurs du thème
    private final Color PRIMARY_COLOR = new Color(52, 152, 219);
    private final Color SUCCESS_COLOR = new Color(46, 204, 113);
    private final Color DANGER_COLOR = new Color(231, 76, 60);
    private final Color BACKGROUND_COLOR = new Color(248, 249, 250);
    private final Color CARD_COLOR = Color.WHITE;

    public HoraireFormDialog(Horaire h) {
        setupDialog();
        initComponents();
        loadComboBoxData();
        
        // Créer les boutons
        btnSave = createStyledButton("💾 Enregistrer", SUCCESS_COLOR);
        btnCancel = createStyledButton("❌ Annuler", DANGER_COLOR);
        
        addButtons();
        setupEventListeners(h);
        
        if (h != null) {
            populateFields(h);
        }
    }

    private void setupDialog() {
        setTitle("📝 Formulaire Horaire");
        setModal(true);
        setSize(450, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(false);
        
        // Panneau principal avec padding
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BACKGROUND_COLOR);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setContentPane(mainPanel);
    }

    private void initComponents() {
        // Titre
        JLabel titleLabel = new JLabel("📅 Nouveau Horaire", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titleLabel.setForeground(new Color(52, 58, 64));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        
        // Panneau du formulaire
        JPanel formPanel = createFormPanel();
        
        getContentPane().add(titleLabel, BorderLayout.NORTH);
        getContentPane().add(formPanel, BorderLayout.CENTER);
    }

    private JPanel createFormPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(CARD_COLOR);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(222, 226, 230), 1),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.anchor = GridBagConstraints.WEST;

        // Employé
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(createLabel("👤 Employé:", true), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        panel.add(styleComboBox(cmbEmploye), gbc);

        // Trajet  
        gbc.gridx = 0; gbc.gridy = 1; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        panel.add(createLabel("🚌 Trajet:", true), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        panel.add(styleComboBox(cmbTrajet), gbc);

        // Date
        gbc.gridx = 0; gbc.gridy = 2; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        panel.add(createLabel("📅 Date départ:", true), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        panel.add(styleTextField(txtDate, "YYYY-MM-DD"), gbc);

        // Heure
        gbc.gridx = 0; gbc.gridy = 3; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        panel.add(createLabel("🕐 Heure départ:", true), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        panel.add(styleTextField(txtHeure, "HH:MM"), gbc);

        return panel;
    }

    private JLabel createLabel(String text, boolean required) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 12));
        label.setForeground(new Color(52, 58, 64));
        if (required) {
            label.setText(text + " *");
            // Rendre l'astérisque rouge
            label.setForeground(new Color(108, 117, 125));
        }
        return label;
    }

    private JTextField styleTextField(JTextField textField, String placeholder) {
        textField.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        textField.setPreferredSize(new Dimension(200, 35));
        textField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(206, 212, 218), 1),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        
        // Placeholder effect
        textField.setForeground(Color.GRAY);
        textField.setText(placeholder);
        textField.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                if (textField.getText().equals(placeholder)) {
                    textField.setText("");
                    textField.setForeground(Color.BLACK);
                }
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                if (textField.getText().isEmpty()) {
                    textField.setForeground(Color.GRAY);
                    textField.setText(placeholder);
                }
            }
        });
        
        return textField;
    }

    private JComboBox<ComboItem> styleComboBox(JComboBox<ComboItem> comboBox) {
        comboBox.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        comboBox.setPreferredSize(new Dimension(200, 35));
        comboBox.setBackground(Color.WHITE);
        comboBox.setBorder(BorderFactory.createLineBorder(new Color(206, 212, 218), 1));
        return comboBox;
    }

    private void loadComboBoxData() {
        // Charger les employés
        List<Object[]> employes = horaireDAO.getAllEmployes();
        cmbEmploye.addItem(new ComboItem(0L, "-- Sélectionner un employé --"));
        for (Object[] emp : employes) {
            cmbEmploye.addItem(new ComboItem((Long) emp[0], (String) emp[1]));
        }

        // Charger les trajets
        List<Object[]> trajets = horaireDAO.getAllTrajets();
        cmbTrajet.addItem(new ComboItem(0L, "-- Sélectionner un trajet --"));
        for (Object[] trajet : trajets) {
            cmbTrajet.addItem(new ComboItem((Long) trajet[0], (String) trajet[1]));
        }
    }

    private void populateFields(Horaire h) {
        this.horaire = h;
        
        // Sélectionner l'employé correspondant
        for (int i = 0; i < cmbEmploye.getItemCount(); i++) {
            ComboItem item = cmbEmploye.getItemAt(i);
            if (item.getId().equals(h.getIdEmploye())) {
                cmbEmploye.setSelectedIndex(i);
                break;
            }
        }
        
        // Sélectionner le trajet correspondant
        for (int i = 0; i < cmbTrajet.getItemCount(); i++) {
            ComboItem item = cmbTrajet.getItemAt(i);
            if (item.getId().equals(h.getIdTrajet())) {
                cmbTrajet.setSelectedIndex(i);
                break;
            }
        }
        
        // Remplir les champs texte
        txtDate.setText(h.getDateDepart());
        txtDate.setForeground(Color.BLACK);
        txtHeure.setText(h.getHeureDepart());
        txtHeure.setForeground(Color.BLACK);
    }

    private void setupEventListeners(Horaire h) {
        // Ajouter les listeners maintenant que les boutons existent
        btnSave.addActionListener(e -> {
            if (validerChamps()) {
                try {
                    ComboItem selectedEmploye = (ComboItem) cmbEmploye.getSelectedItem();
                    ComboItem selectedTrajet = (ComboItem) cmbTrajet.getSelectedItem();
                    
                    horaire = new Horaire(
                            h != null ? h.getIdHoraire() : 0,
                            selectedEmploye.getId(),
                            selectedTrajet.getId(),
                            getTextFieldValue(txtDate),
                            getTextFieldValue(txtHeure)
                    );
                    succeeded = true;
                    dispose();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, 
                        "Erreur lors de la validation des données: " + ex.getMessage(), 
                        "Erreur", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        btnCancel.addActionListener(e -> {
            succeeded = false;
            dispose();
        });
    }

    private JButton createStyledButton(String text, Color backgroundColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setBackground(backgroundColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(140, 35));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Effet hover
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(backgroundColor.darker());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(backgroundColor);
            }
        });

        return button;
    }

    private void addButtons() {
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        buttonPanel.setBackground(BACKGROUND_COLOR);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));

        buttonPanel.add(btnCancel);
        buttonPanel.add(btnSave);
        
        getContentPane().add(buttonPanel, BorderLayout.SOUTH);
    }

    private String getTextFieldValue(JTextField textField) {
        String value = textField.getText().trim();
        // Vérifier si c'est le placeholder
        if (value.equals("YYYY-MM-DD") || value.equals("HH:MM")) {
            return "";
        }
        return value;
    }

    private boolean validerChamps() {
        // Vérifier la sélection de l'employé
        ComboItem selectedEmploye = (ComboItem) cmbEmploye.getSelectedItem();
        if (selectedEmploye == null || selectedEmploye.getId() == 0) {
            showError("Veuillez sélectionner un employé.");
            return false;
        }

        // Vérifier la sélection du trajet
        ComboItem selectedTrajet = (ComboItem) cmbTrajet.getSelectedItem();
        if (selectedTrajet == null || selectedTrajet.getId() == 0) {
            showError("Veuillez sélectionner un trajet.");
            return false;
        }

        // Vérifier la date
        String date = getTextFieldValue(txtDate);
        if (date.isEmpty()) {
            showError("Veuillez saisir une date de départ.");
            txtDate.requestFocus();
            return false;
        }

        // Validation format date (basique)
        if (!date.matches("\\d{4}-\\d{2}-\\d{2}")) {
            showError("Format de date invalide. Utilisez YYYY-MM-DD.");
            txtDate.requestFocus();
            return false;
        }

        // Vérifier l'heure
        String heure = getTextFieldValue(txtHeure);
        if (heure.isEmpty()) {
            showError("Veuillez saisir une heure de départ.");
            txtHeure.requestFocus();
            return false;
        }

        // Validation format heure (basique)
        if (!heure.matches("\\d{2}:\\d{2}")) {
            showError("Format d'heure invalide. Utilisez HH:MM.");
            txtHeure.requestFocus();
            return false;
        }

        return true;
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Erreur de validation", JOptionPane.ERROR_MESSAGE);
    }

    public boolean isSucceeded() {
        return succeeded;
    }

    public Horaire getHoraire() {
        return horaire;
    }

    // Classe interne pour les items des ComboBox
    private static class ComboItem {
        private final Long id;
        private final String label;

        public ComboItem(Long id, String label) {
            this.id = id;
            this.label = label;
        }

        public Long getId() {
            return id;
        }

        @Override
        public String toString() {
            return label;
        }
    }
}