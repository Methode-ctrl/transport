package views.Employe;

import model.Ticket;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class TicketFormDialog extends JDialog {
    public JTextField numeroField;
    public JTextField prixField;
    public JTextField dateField;
    public JTextField reservationField;
    private boolean isConfirmed = false;
    private boolean isEditMode = false;

    public TicketFormDialog(JFrame parent) {
        this(parent, false);
    }

    public TicketFormDialog(JFrame parent, boolean editMode) {
        super(parent, editMode ? "Modifier Ticket" : "Nouveau Ticket", true);
        this.isEditMode = editMode;
        initComponents();
        setupEventListeners();
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    }

    private void initComponents() {
        setLayout(new BorderLayout());

        // Panel principal avec GridBagLayout pour un meilleur alignement
        JPanel mainPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Titre
        JLabel titleLabel = new JLabel(isEditMode ? "✏️ Modifier le Ticket" : "➕ Nouveau Ticket");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2; gbc.insets = new Insets(0, 0, 20, 0);
        mainPanel.add(titleLabel, gbc);

        // Champs de saisie
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(5, 0, 5, 10);

        // Numéro
        gbc.gridx = 0; gbc.gridy = 1;
        mainPanel.add(new JLabel("Numéro du ticket:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL;
        numeroField = createStyledTextField();
        numeroField.setToolTipText("Ex: T001, TK2024001, etc.");
        mainPanel.add(numeroField, gbc);

        // Prix
        gbc.gridx = 0; gbc.gridy = 2; gbc.fill = GridBagConstraints.NONE;
        mainPanel.add(new JLabel("Prix (FCFA):"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL;
        prixField = createStyledTextField();
        prixField.setToolTipText("Prix en francs CFA (ex: 2500.00)");
        mainPanel.add(prixField, gbc);

        // Date
        gbc.gridx = 0; gbc.gridy = 3; gbc.fill = GridBagConstraints.NONE;
        mainPanel.add(new JLabel("Date d'émission:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL;
        dateField = createStyledTextField();
        dateField.setText(LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
        dateField.setToolTipText("Format: yyyy-MM-dd (ex: 2024-12-25)");
        mainPanel.add(dateField, gbc);

        // ID Réservation
        gbc.gridx = 0; gbc.gridy = 4; gbc.fill = GridBagConstraints.NONE;
        mainPanel.add(new JLabel("ID Réservation:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL;
        reservationField = createStyledTextField();
        reservationField.setToolTipText("Identifiant de la réservation associée");
        mainPanel.add(reservationField, gbc);

        add(mainPanel, BorderLayout.CENTER);

        // Panel des boutons
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));

        JButton okButton = createStyledButton(isEditMode ? "💾 Sauvegarder" : "✅ Créer", 
                                            new Color(46, 125, 50));
        JButton cancelButton = createStyledButton("❌ Annuler", 
                                                new Color(244, 67, 54));

        buttonPanel.add(okButton);
        buttonPanel.add(Box.createHorizontalStrut(10));
        buttonPanel.add(cancelButton);

        add(buttonPanel, BorderLayout.SOUTH);

        // Configuration de la fenêtre
        setSize(400, 350);
        setLocationRelativeTo(getParent());
        setResizable(false);
    }

    private JTextField createStyledTextField() {
        JTextField field = new JTextField(15);
        field.setFont(new Font("SansSerif", Font.PLAIN, 12));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.GRAY),
            BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
        return field;
    }

    private JButton createStyledButton(String text, Color backgroundColor) {
        JButton button = new JButton(text);
        button.setBackground(backgroundColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setFont(new Font("SansSerif", Font.BOLD, 12));
        button.setPreferredSize(new Dimension(130, 35));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }

    private void setupEventListeners() {
        // Bouton OK/Sauvegarder
        Component[] buttons = ((JPanel)((BorderLayout)getContentPane().getLayout())
                              .getLayoutComponent(BorderLayout.SOUTH)).getComponents();
        
        for (Component comp : buttons) {
            if (comp instanceof JButton) {
                JButton btn = (JButton) comp;
                if (btn.getText().contains("Sauvegarder") || btn.getText().contains("Créer")) {
                    btn.addActionListener(new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent e) {
                            if (validateForm()) {
                                isConfirmed = true;
                                dispose();
                            }
                        }
                    });
                } else if (btn.getText().contains("Annuler")) {
                    btn.addActionListener(new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent e) {
                            isConfirmed = false;
                            dispose();
                        }
                    });
                }
            }
        }

        // Validation en temps réel pour les champs numériques
        prixField.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                char c = evt.getKeyChar();
                if (!Character.isDigit(c) && c != '.' && c != java.awt.event.KeyEvent.VK_BACK_SPACE) {
                    evt.consume();
                }
            }
        });

        reservationField.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                char c = evt.getKeyChar();
                if (!Character.isDigit(c) && c != java.awt.event.KeyEvent.VK_BACK_SPACE) {
                    evt.consume();
                }
            }
        });
    }

    private boolean validateForm() {
        StringBuilder errors = new StringBuilder();

        // Validation du numéro
        if (numeroField.getText().trim().isEmpty()) {
            errors.append("- Le numéro du ticket est obligatoire\n");
        }

        // Validation du prix
        try {
            double prix = Double.parseDouble(prixField.getText().trim());
            if (prix <= 0) {
                errors.append("- Le prix doit être supérieur à 0\n");
            }
        } catch (NumberFormatException e) {
            errors.append("- Le prix doit être un nombre valide\n");
        }

        // Validation de la date
        try {
            LocalDate.parse(dateField.getText().trim(), DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        } catch (DateTimeParseException e) {
            errors.append("- La date doit être au format yyyy-MM-dd\n");
        }

        // Validation de l'ID réservation
        try {
            int idReservation = Integer.parseInt(reservationField.getText().trim());
            if (idReservation <= 0) {
                errors.append("- L'ID de réservation doit être supérieur à 0\n");
            }
        } catch (NumberFormatException e) {
            errors.append("- L'ID de réservation doit être un nombre entier\n");
        }

        if (errors.length() > 0) {
            JOptionPane.showMessageDialog(this, 
                "Veuillez corriger les erreurs suivantes:\n\n" + errors.toString(),
                "Erreurs de validation", 
                JOptionPane.ERROR_MESSAGE);
            return false;
        }

        return true;
    }

    public boolean isConfirmed() {
        return isConfirmed;
    }

    public Ticket getTicket() {
        if (!isConfirmed) return null;

        try {
            Ticket t = new Ticket();
            t.setNumero(numeroField.getText().trim());
            t.setPrix(Double.parseDouble(prixField.getText().trim()));
            t.setDate_emission(java.sql.Date.valueOf(dateField.getText().trim()));
            t.setId_reservation(Integer.parseInt(reservationField.getText().trim()));
            return t;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "Erreur lors de la création du ticket: " + e.getMessage(),
                "Erreur", 
                JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }

    public void setTicket(Ticket ticket) {
        if (ticket != null) {
            numeroField.setText(ticket.getNumero());
            prixField.setText(String.valueOf(ticket.getPrix()));
            if (ticket.getDate_emission() != null) {
                dateField.setText(ticket.getDate_emission().toString());
            }
            reservationField.setText(String.valueOf(ticket.getId_reservation()));
        }
    }
}