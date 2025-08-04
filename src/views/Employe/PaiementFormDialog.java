// package views.Employe;

// import model.Paiement;
// import model.Reservation;

// import javax.swing.*;
// import java.awt.*;
// import java.text.SimpleDateFormat;
// import java.util.Date;
// import java.util.List;

// public class PaiementFormDialog extends JDialog {
//     private JTextField txtMontant;
//     private JFormattedTextField txtDatePaiement;
//     private JComboBox<Integer> comboReservationId;
//     private boolean isConfirmed = false;

//     public PaiementFormDialog(Frame parent, String title, List<Reservation> reservations, Paiement paiement) {
//         super(parent, title, true);
//         setSize(400, 300);
//         setLocationRelativeTo(parent);
//         setLayout(new BorderLayout());

//         // Formulaire
//         JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));
//         formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

//         formPanel.add(new JLabel("Montant :"));
//         txtMontant = new JTextField();
//         formPanel.add(txtMontant);

//         formPanel.add(new JLabel("Date Paiement :"));
//         txtDatePaiement = new JFormattedTextField(new SimpleDateFormat("yyyy-MM-dd"));
//         txtDatePaiement.setValue(new Date());
//         formPanel.add(txtDatePaiement);

//         formPanel.add(new JLabel("ID Réservation :"));
//         comboReservationId = new JComboBox<>();
//         for (Reservation r : reservations) {
//             comboReservationId.addItem(r.getId_reservation());
//         }
//         formPanel.add(comboReservationId);

//         add(formPanel, BorderLayout.CENTER);

//         // Boutons
//         JPanel buttonPanel = new JPanel();
//         JButton btnValider = new JButton("Valider");
//         JButton btnAnnuler = new JButton("Annuler");

//         buttonPanel.add(btnValider);
//         buttonPanel.add(btnAnnuler);

//         add(buttonPanel, BorderLayout.SOUTH);

//         // Pré-remplir si modification
//         if (paiement != null) {
//             txtMontant.setText(String.valueOf(paiement.getMontant()));
//             txtDatePaiement.setValue(paiement.getDate_paiement());
//             comboReservationId.setSelectedItem(paiement.getId_reservation());
//         }

//         // Action
//         btnValider.addActionListener(e -> {
//             isConfirmed = true;
//             setVisible(false);
//         });

//         btnAnnuler.addActionListener(e -> {
//             isConfirmed = false;
//             setVisible(false);
//         });
//     }

//     public boolean isConfirmed() {
//         return isConfirmed;
//     }

//     public Paiement getPaiement(int idPaiement) {
//         try {
//             double montant = Double.parseDouble(txtMontant.getText());
//             Date datePaiement = (Date) txtDatePaiement.getValue();
//             int idReservation = (int) comboReservationId.getSelectedItem();

//             return new Paiement(idPaiement, montant, datePaiement, idReservation);
//         } catch (Exception e) {
//             JOptionPane.showMessageDialog(this, "Veuillez remplir tous les champs correctement.", "Erreur", JOptionPane.ERROR_MESSAGE);
//             return null;
//         }
//     }
// }



package views.Employe;

import model.Paiement;
import model.Reservation;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class PaiementFormDialog extends JDialog {
    // Couleurs du thème
    private static final Color PRIMARY_COLOR = new Color(51, 122, 183);
    private static final Color SUCCESS_COLOR = new Color(92, 184, 92);
    private static final Color DANGER_COLOR = new Color(217, 83, 79);
    private static final Color WARNING_COLOR = new Color(240, 173, 78);
    private static final Color BACKGROUND_COLOR = new Color(248, 249, 250);
    private static final Color CARD_COLOR = Color.WHITE;
    private static final Color TEXT_COLOR = new Color(52, 58, 64);
    private static final Color BORDER_COLOR = new Color(222, 226, 230);

    private JTextField txtMontant;
    private JFormattedTextField txtDatePaiement;
    private JComboBox<ReservationItem> comboReservation;
    private JComboBox<String> comboMethodePaiement;
    private JTextArea txtNotes;
    private JButton btnValider, btnAnnuler;
    private JLabel lblReservationDetails;
    
    private boolean isConfirmed = false;
    private List<Reservation> reservations;

    public PaiementFormDialog(Frame parent, String title, List<Reservation> reservations, Paiement paiement) {
        super(parent, title, true);
        
        this.reservations = reservations;
        
        initializeComponents();
        setupLayout();
        setupEvents();
        
        if (paiement != null) {
            populateFields(paiement);
        }

        setSize(550, 500);
        setLocationRelativeTo(parent);
        setResizable(false);
    }

    private void initializeComponents() {
        setBackground(BACKGROUND_COLOR);
        getContentPane().setBackground(BACKGROUND_COLOR);

        // Champ montant avec validation
        txtMontant = new JTextField();
        styleTextField(txtMontant);
        txtMontant.setToolTipText("Saisissez le montant en euros (ex: 25.50)");

        // Champ date formaté
        txtDatePaiement = new JFormattedTextField(new SimpleDateFormat("dd/MM/yyyy"));
        txtDatePaiement.setValue(new Date());
        styleTextField(txtDatePaiement);
        txtDatePaiement.setToolTipText("Date du paiement (JJ/MM/AAAA)");

        // ComboBox réservation
        comboReservation = new JComboBox<>();
        for (Reservation r : reservations) {
            comboReservation.addItem(new ReservationItem(r));
        }
        styleComboBox(comboReservation);

        // ComboBox méthode de paiement
        comboMethodePaiement = new JComboBox<>(new String[]{
            "💳 Carte bancaire", 
            "💰 Espèces", 
            "🏦 Virement", 
            "📱 Paiement mobile",
            "💸 Chèque"
        });
        styleComboBox(comboMethodePaiement);

        // Zone de notes
        txtNotes = new JTextArea(3, 20);
        txtNotes.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        txtNotes.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_COLOR),
            BorderFactory.createEmptyBorder(8, 8, 8, 8)
        ));
        txtNotes.setLineWrap(true);
        txtNotes.setWrapStyleWord(true);
        txtNotes.setToolTipText("Notes optionnelles sur le paiement");

        // Label détails réservation
        lblReservationDetails = new JLabel(" ");
        lblReservationDetails.setFont(new Font("Segoe UI", Font.ITALIC, 10));
        lblReservationDetails.setForeground(new Color(108, 117, 125));

        // Boutons
        btnValider = createStyledButton("✅ Valider Paiement", SUCCESS_COLOR);
        btnAnnuler = createStyledButton("❌ Annuler", DANGER_COLOR);
    }

    private void setupLayout() {
        setLayout(new BorderLayout(20, 20));
        
        // Panel principal
        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(CARD_COLOR);
        mainPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_COLOR, 2),
            BorderFactory.createEmptyBorder(25, 25, 25, 25)
        ));

        // Titre avec icône
        JLabel titleLabel = new JLabel("💰 Enregistrer un Paiement", JLabel.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titleLabel.setForeground(TEXT_COLOR);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));

        // Panel formulaire
        JPanel formPanel = createFormPanel();
        
        // Panel boutons
        JPanel buttonPanel = createButtonPanel();

        mainPanel.add(titleLabel, BorderLayout.NORTH);
        mainPanel.add(formPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel, BorderLayout.CENTER);
        
        // Bordure externe
        ((JComponent) getContentPane()).setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
    }

    private JPanel createFormPanel() {
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(CARD_COLOR);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);

        // Réservation
        gbc.gridx = 0; gbc.gridy = 0; gbc.anchor = GridBagConstraints.WEST;
        formPanel.add(createLabel("🎫 Réservation :"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        formPanel.add(comboReservation, gbc);

        // Détails réservation
        gbc.gridx = 1; gbc.gridy = 1; gbc.gridwidth = 1;
        formPanel.add(lblReservationDetails, gbc);

        // Montant
        gbc.gridx = 0; gbc.gridy = 2; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0; gbc.gridwidth = 1;
        formPanel.add(createLabel("💰 Montant (€) :"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        formPanel.add(txtMontant, gbc);

        // Date paiement
        gbc.gridx = 0; gbc.gridy = 3; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        formPanel.add(createLabel("📅 Date Paiement :"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        formPanel.add(txtDatePaiement, gbc);

        // Méthode de paiement
        gbc.gridx = 0; gbc.gridy = 4; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        formPanel.add(createLabel("💳 Méthode :"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        formPanel.add(comboMethodePaiement, gbc);

        // Notes
        gbc.gridx = 0; gbc.gridy = 5; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        formPanel.add(createLabel("📝 Notes :"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.BOTH; gbc.weightx = 1.0; gbc.weighty = 1.0;
        JScrollPane notesScroll = new JScrollPane(txtNotes);
        notesScroll.setPreferredSize(new Dimension(0, 80));
        notesScroll.setBorder(BorderFactory.createLineBorder(BORDER_COLOR));
        formPanel.add(notesScroll, gbc);

        // Panel d'aide
        gbc.gridx = 0; gbc.gridy = 6; gbc.gridwidth = 2; gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weighty = 0; gbc.insets = new Insets(15, 10, 5, 10);
        JPanel helpPanel = createHelpPanel();
        formPanel.add(helpPanel, gbc);

        return formPanel;
    }

    private JPanel createHelpPanel() {
        JPanel helpPanel = new JPanel(new BorderLayout());
        helpPanel.setBackground(new Color(255, 248, 225));
        helpPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(WARNING_COLOR),
            BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));

        JLabel helpLabel = new JLabel("<html><b>💡 Aide :</b><br/>• Sélectionnez la réservation concernée<br/>• Le montant doit être un nombre décimal (ex: 25.50)<br/>• Vérifiez la date avant de valider</html>");
        helpLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        helpLabel.setForeground(new Color(133, 100, 4));

        helpPanel.add(helpLabel, BorderLayout.CENTER);
        return helpPanel;
    }

    private JPanel createButtonPanel() {
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));
        buttonPanel.setBackground(CARD_COLOR);
        
        buttonPanel.add(btnValider);
        buttonPanel.add(btnAnnuler);
        
        return buttonPanel;
    }

    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 12));
        label.setForeground(TEXT_COLOR);
        return label;
    }

    private void styleTextField(JTextField textField) {
        textField.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        textField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_COLOR),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        textField.setPreferredSize(new Dimension(0, 35));
    }

    private void styleComboBox(JComboBox<?> comboBox) {
        comboBox.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        comboBox.setPreferredSize(new Dimension(0, 35));
        comboBox.setBackground(Color.WHITE);
        comboBox.setBorder(BorderFactory.createLineBorder(BORDER_COLOR));
    }

    private JButton createStyledButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(160, 40));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Effet hover
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            Color originalColor = button.getBackground();
            
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                button.setBackground(color.darker());
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                button.setBackground(originalColor);
            }
        });

        return button;
    }

    private void setupEvents() {
        // Action validation
        btnValider.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (validateForm()) {
                    isConfirmed = true;
                    setVisible(false);
                }
            }
        });

        // Action annulation
        btnAnnuler.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                isConfirmed = false;
                setVisible(false);
            }
        });

        // Mise à jour des détails lors du changement de réservation
        comboReservation.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateReservationDetails();
            }
        });

        // Validation en temps réel du montant
        txtMontant.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyReleased(java.awt.event.KeyEvent e) {
                validateMontantField();
            }
        });

        // Initialiser les détails
        updateReservationDetails();
    }

    private void updateReservationDetails() {
        ReservationItem selected = (ReservationItem) comboReservation.getSelectedItem();
        if (selected != null) {
            Reservation res = selected.getReservation();
            lblReservationDetails.setText(String.format("📍 %s | 👤 %s | 📅 %s", 
                res.getTrajetDescription(),
                res.getVoyageurNomComplet(),
                res.getDateReservationFormatted()
            ));
            
            // Suggérer le montant basé sur le prix du trajet
            if (res.getTrajet() != null && txtMontant.getText().trim().isEmpty()) {
                DecimalFormat df = new DecimalFormat("#0.00");
                txtMontant.setText(df.format(res.getTrajet()));
            }
        }
    }

    private void validateMontantField() {
        try {
            String montantText = txtMontant.getText().trim();
            if (!montantText.isEmpty()) {
                double montant = Double.parseDouble(montantText.replace(",", "."));
                if (montant > 0) {
                    txtMontant.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(SUCCESS_COLOR),
                        BorderFactory.createEmptyBorder(8, 12, 8, 12)
                    ));
                } else {
                    throw new NumberFormatException("Montant doit être positif");
                }
            }
        } catch (NumberFormatException e) {
            txtMontant.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(DANGER_COLOR),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)
            ));
        }
    }

    private boolean validateForm() {
        StringBuilder errors = new StringBuilder();

        // Validation réservation
        if (comboReservation.getSelectedItem() == null) {
            errors.append("• Veuillez sélectionner une réservation\n");
        }

        // Validation montant
        try {
            String montantText = txtMontant.getText().trim();
            if (montantText.isEmpty()) {
                errors.append("• Veuillez saisir un montant\n");
            } else {
                double montant = Double.parseDouble(montantText.replace(",", "."));
                if (montant <= 0) {
                    errors.append("• Le montant doit être positif\n");
                }
            }
        } catch (NumberFormatException e) {
            errors.append("• Format de montant invalide\n");
        }

        // Validation date
        if (txtDatePaiement.getValue() == null) {
            errors.append("• Veuillez saisir une date valide\n");
        }

        // Validation méthode
        if (comboMethodePaiement.getSelectedItem() == null) {
            errors.append("• Veuillez sélectionner une méthode de paiement\n");
        }

        if (errors.length() > 0) {
            JOptionPane.showMessageDialog(this,
                "⚠️ Veuillez corriger les erreurs suivantes :\n\n" + errors.toString(),
                "Erreurs de validation",
                JOptionPane.WARNING_MESSAGE);
            return false;
        }

        return true;
    }

    private void populateFields(Paiement paiement) {
        if (paiement != null) {
            txtMontant.setText(String.valueOf(paiement.getMontant()));
            txtDatePaiement.setValue(paiement.getDate_paiement());
            
            // Sélectionner la réservation correspondante
            for (int i = 0; i < comboReservation.getItemCount(); i++) {
                ReservationItem item = (ReservationItem) comboReservation.getItemAt(i);
                if (item.getReservation().getId_reservation() == paiement.getId_reservation()) {
                    comboReservation.setSelectedIndex(i);
                    break;
                }
            }
        }
    }

    public boolean isConfirmed() {
        return isConfirmed;
    }

    public Paiement getPaiement(int idPaiement) {
        try {
            double montant = Double.parseDouble(txtMontant.getText().trim().replace(",", "."));
            Date datePaiement = (Date) txtDatePaiement.getValue();
            ReservationItem selectedReservation = (ReservationItem) comboReservation.getSelectedItem();
            int idReservation = selectedReservation.getReservation().getId_reservation();

            return new Paiement(idPaiement, montant, datePaiement, idReservation);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "❌ Erreur lors de la création du paiement : " + e.getMessage(), 
                "Erreur", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }

    // Classe interne pour les items de réservation
    private static class ReservationItem {
        private final Reservation reservation;

        public ReservationItem(Reservation reservation) {
            this.reservation = reservation;
        }

        public Reservation getReservation() {
            return reservation;
        }

        @Override
        public String toString() {
            return String.format("🎫 #%d - %s (%s)", 
                reservation.getId_reservation(),
                reservation.getVoyageurNomComplet(),
                reservation.getStatutStyled()
            );
        }
    }
}