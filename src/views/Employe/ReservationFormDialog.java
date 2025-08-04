package views.Employe;

import model.Reservation;
import model.Voyageur;
import model.Trajet;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;

public class ReservationFormDialog extends JDialog {
    // Couleurs du thème
    private static final Color PRIMARY_COLOR = new Color(51, 122, 183);
    private static final Color SUCCESS_COLOR = new Color(92, 184, 92);
    private static final Color DANGER_COLOR = new Color(217, 83, 79);
    private static final Color BACKGROUND_COLOR = new Color(248, 249, 250);
    private static final Color CARD_COLOR = Color.WHITE;
    private static final Color TEXT_COLOR = new Color(52, 58, 64);
    private static final Color BORDER_COLOR = new Color(222, 226, 230);

    private JComboBox<VoyageurItem> comboVoyageur;
    private JComboBox<TrajetItem> comboTrajet;
    private JComboBox<String> comboStatut;
    private JTextField txtDateReservation;
    private JButton btnValider, btnAnnuler;
    
    private boolean isConfirmed = false;
    private Reservation reservation;
    private List<Voyageur> voyageurs;
    private List<Trajet> trajets;

    public ReservationFormDialog(Frame parent, List<Voyageur> voyageurs, List<Trajet> trajets, Reservation reservationToEdit) {
        super(parent, reservationToEdit == null ? "➕ Nouvelle Réservation" : "✏️ Modifier Réservation", true);
        
        this.voyageurs = voyageurs;
        this.trajets = trajets;
        this.reservation = reservationToEdit;
        
        initializeComponents();
        setupLayout();
        setupEvents();
        
        if (reservationToEdit != null) {
            populateFields(reservationToEdit);
        }
        
        setSize(500, 450);
        setLocationRelativeTo(parent);
        setResizable(false);
    }

    private void initializeComponents() {
        // Configuration de la fenêtre
        setBackground(BACKGROUND_COLOR);
        getContentPane().setBackground(BACKGROUND_COLOR);

        // ComboBox Voyageur
        comboVoyageur = new JComboBox<>();
        for (Voyageur v : voyageurs) {
            comboVoyageur.addItem(new VoyageurItem(v));
        }
        styleComboBox(comboVoyageur);

        // ComboBox Trajet
        comboTrajet = new JComboBox<>();
        for (Trajet t : trajets) {
            comboTrajet.addItem(new TrajetItem(t));
        }
        styleComboBox(comboTrajet);

        // ComboBox Statut
        comboStatut = new JComboBox<>(new String[]{"En attente", "Confirmé", "Annulé"});
        styleComboBox(comboStatut);

        // Champ date
        txtDateReservation = new JTextField();
        txtDateReservation.setText(LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        styleTextField(txtDateReservation);

        // Boutons
        btnValider = createStyledButton("✅ Valider", SUCCESS_COLOR);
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

        // Titre
        JLabel titleLabel = new JLabel(reservation == null ? "📝 Créer une nouvelle réservation" : "✏️ Modifier la réservation", JLabel.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titleLabel.setForeground(TEXT_COLOR);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        
        // Panel du formulaire
        JPanel formPanel = createFormPanel();
        
        // Panel des boutons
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
        gbc.insets = new Insets(10, 10, 10, 10);
        
        // Voyageur
        gbc.gridx = 0; gbc.gridy = 0; gbc.anchor = GridBagConstraints.WEST;
        formPanel.add(createLabel("👤 Voyageur :"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        formPanel.add(comboVoyageur, gbc);

        // Trajet
        gbc.gridx = 0; gbc.gridy = 1; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        formPanel.add(createLabel("🚌 Trajet :"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        formPanel.add(comboTrajet, gbc);

        // Statut
        gbc.gridx = 0; gbc.gridy = 2; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        formPanel.add(createLabel("📊 Statut :"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        formPanel.add(comboStatut, gbc);

        // Date
        gbc.gridx = 0; gbc.gridy = 3; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        formPanel.add(createLabel("📅 Date (JJ/MM/AAAA) :"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        formPanel.add(txtDateReservation, gbc);

        // Panel d'information
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2; gbc.fill = GridBagConstraints.HORIZONTAL;
        JPanel infoPanel = createInfoPanel();
        formPanel.add(infoPanel, gbc);

        return formPanel;
    }

    private JPanel createInfoPanel() {
        JPanel infoPanel = new JPanel(new BorderLayout());
        infoPanel.setBackground(new Color(217, 237, 247));
        infoPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(126, 182, 193)),
            BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));

        JLabel infoLabel = new JLabel("<html><b>ℹ️ Information :</b><br/>• Sélectionnez un voyageur et un trajet<br/>• La date par défaut est aujourd'hui<br/>• Le statut peut être modifié ultérieurement</html>");
        infoLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        infoLabel.setForeground(new Color(49, 112, 143));

        infoPanel.add(infoLabel, BorderLayout.CENTER);
        return infoPanel;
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
        button.setPreferredSize(new Dimension(120, 40));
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
        btnValider.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (validateForm()) {
                    isConfirmed = true;
                    setVisible(false);
                }
            }
        });

        btnAnnuler.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                isConfirmed = false;
                setVisible(false);
            }
        });

        // Validation en temps réel de la date
        txtDateReservation.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyReleased(java.awt.event.KeyEvent e) {
                validateDateField();
            }
        });
    }

    private void validateDateField() {
        try {
            String dateText = txtDateReservation.getText().trim();
            if (!dateText.isEmpty()) {
                LocalDate.parse(dateText, DateTimeFormatter.ofPattern("dd/MM/yyyy"));
                txtDateReservation.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(SUCCESS_COLOR),
                    BorderFactory.createEmptyBorder(8, 12, 8, 12)
                ));
            }
        } catch (DateTimeParseException e) {
            txtDateReservation.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(DANGER_COLOR),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)
            ));
        }
    }

    private boolean validateForm() {
        StringBuilder errors = new StringBuilder();

        if (comboVoyageur.getSelectedItem() == null) {
            errors.append("• Veuillez sélectionner un voyageur\n");
        }

        if (comboTrajet.getSelectedItem() == null) {
            errors.append("• Veuillez sélectionner un trajet\n");
        }

        if (comboStatut.getSelectedItem() == null) {
            errors.append("• Veuillez sélectionner un statut\n");
        }

        try {
            String dateText = txtDateReservation.getText().trim();
            if (dateText.isEmpty()) {
                errors.append("• Veuillez saisir une date\n");
            } else {
                LocalDate.parse(dateText, DateTimeFormatter.ofPattern("dd/MM/yyyy"));
            }
        } catch (DateTimeParseException e) {
            errors.append("• Format de date invalide (utilisez JJ/MM/AAAA)\n");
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

    private void populateFields(Reservation reservation) {
        // Sélectionner le voyageur
        for (int i = 0; i < comboVoyageur.getItemCount(); i++) {
            VoyageurItem item = (VoyageurItem) comboVoyageur.getItemAt(i);
            if (item.getVoyageur().getIdVoyageur() == reservation.getVoyageur().getIdVoyageur()) {
                comboVoyageur.setSelectedIndex(i);
                break;
            }
        }

        // Sélectionner le trajet
        for (int i = 0; i < comboTrajet.getItemCount(); i++) {
            TrajetItem item = (TrajetItem) comboTrajet.getItemAt(i);
            if (item.getTrajet().getIdTrajet() == reservation.getTrajet().getIdTrajet()) {
                comboTrajet.setSelectedIndex(i);
                break;
            }
        }

        // Sélectionner le statut
        comboStatut.setSelectedItem(reservation.getStatut());

        // Date
        if (reservation.getDateReservation() != null) {
            txtDateReservation.setText(reservation.getDateReservation().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        }
    }

    public boolean isConfirmed() {
        return isConfirmed;
    }

    public Reservation getReservation() {
        if (!isConfirmed) return null;

        try {
            VoyageurItem voyageurItem = (VoyageurItem) comboVoyageur.getSelectedItem();
            TrajetItem trajetItem = (TrajetItem) comboTrajet.getSelectedItem();
            String statut = (String) comboStatut.getSelectedItem();
            LocalDate dateReservation = LocalDate.parse(txtDateReservation.getText().trim(), 
                                                       DateTimeFormatter.ofPattern("dd/MM/yyyy"));

            if (reservation != null) {
                // Modification d'une réservation existante
                reservation.setVoyageur(voyageurItem.getVoyageur());
                reservation.setTrajet(trajetItem.getTrajet());
                reservation.setStatut(statut);
                reservation.setDateReservation(dateReservation);
                return reservation;
            } else {
                // Nouvelle réservation
                Reservation nouvelleReservation = new Reservation(getDefaultCloseOperation(), null, null, statut, dateReservation);
                nouvelleReservation.setVoyageur(voyageurItem.getVoyageur());
                nouvelleReservation.setTrajet(trajetItem.getTrajet());
                nouvelleReservation.setStatut(statut);
                nouvelleReservation.setDateReservation(dateReservation);
                return nouvelleReservation;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                "❌ Erreur lors de la création de la réservation : " + e.getMessage(),
                "Erreur",
                JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }

    // Classes internes pour les items des ComboBox
    private static class VoyageurItem {
        private Voyageur voyageur;

        public VoyageurItem(Voyageur voyageur) {
            this.voyageur = voyageur;
        }

        public Voyageur getVoyageur() {
            return voyageur;
        }

        @Override
        public String toString() {
            return voyageur.getNom() + " " + voyageur.getPrenom() + 
                   " (ID: " + voyageur.getIdVoyageur() + ")";
        }
    }

    private static class TrajetItem {
        private Trajet trajet;

        public TrajetItem(Trajet trajet) {
            this.trajet = trajet;
        }

        public Trajet getTrajet() {
            return trajet;
        }

        @Override
        public String toString() {
            return trajet.getVilleDepart() + " → " + trajet.getVilleArrivee() + 
                   " (" + trajet.getHeureDepart();
        }
    }
}