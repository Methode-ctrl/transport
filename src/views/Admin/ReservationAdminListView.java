package views.Admin;

import dao.ReservationDAO;
import dao.VoyageurDAO; // Import pour charger les voyageurs
import model.Reservation;
import model.Voyageur; // Import pour les voyageurs
import model.Trajet; // Assumé que vous avez une classe Trajet ; si non, ajustez pour String

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.List;
import java.util.logging.Logger;
import java.util.logging.Level;
import java.util.Date; // Pour la date
import java.text.SimpleDateFormat; // Pour formater la date

public class ReservationAdminListView extends JPanel {
    // Couleurs du thème Admin
    private static final Color ADMIN_PRIMARY = new Color(108, 117, 125);
    private static final Color ADMIN_SUCCESS = new Color(40, 167, 69);
    private static final Color ADMIN_INFO = new Color(23, 162, 184);
    private static final Color ADMIN_WARNING = new Color(255, 193, 7);
    private static final Color ADMIN_DANGER = new Color(220, 53, 69);
    private static final Color ADMIN_BACKGROUND = new Color(248, 249, 250);
    private static final Color ADMIN_CARD = Color.WHITE;
    private static final Color ADMIN_TEXT = new Color(33, 37, 41);
    private static final Color ADMIN_BORDER = new Color(222, 226, 230);

    private static final Logger LOGGER = Logger.getLogger(ReservationAdminListView.class.getName());
    
    private JTable table;
    private DefaultTableModel tableModel;
    private JButton btnRefresh, btnExport, btnStats;
    private JLabel lblTotalValue, lblConfirmedValue, lblPendingValue, lblCancelledValue;

    public ReservationAdminListView() {
        setLayout(new BorderLayout(15, 15));
        setBackground(ADMIN_BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        initializeComponents();
        setupLayout();
        loadReservations(); // Appel corrigé, la méthode est définie ci-dessous
    }

    private void initializeComponents() {
        // Titre principal avec icône admin
        JLabel titleLabel = new JLabel("🛡️ Administration - Réservations", JLabel.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 26));
        titleLabel.setForeground(ADMIN_TEXT);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 25, 0));

        // Configuration du tableau
        String[] columnNames = {
            "🆔 ID", 
            "👤 Voyageur", 
            "🚌 Trajet", 
            "📅 Date Réservation", 
            "📊 Statut"
        };
        
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        table = new JTable(tableModel);
        setupTable(); // Appel corrigé, méthode définie ci-dessous

        // Boutons d'action admin
        btnRefresh = createAdminButton("🔄 Actualiser", ADMIN_INFO); // Méthode définie ci-dessous
        btnExport = createAdminButton("📊 Exporter", ADMIN_SUCCESS);
        btnStats = createAdminButton("📈 Statistiques", ADMIN_WARNING);

        add(titleLabel, BorderLayout.NORTH);
    }

    // Méthode pour ouvrir le dialogue d'ajout de réservation
    private void addReservationDialog() {
        JDialog dialog = new JDialog(SwingUtilities.getWindowAncestor(this), "Ajouter une Réservation", true); // Constructeur corrigé
        dialog.setSize(400, 300);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new GridLayout(5, 2, 10, 10));

        // Champs du formulaire
        JLabel lblVoyageur = new JLabel("Sélectionnez un voyageur :");
        JComboBox<Voyageur> comboVoyageurs = new JComboBox<>();
        loadVoyageursIntoCombo(comboVoyageurs); // Charge les voyageurs existants

        JLabel lblTrajet = new JLabel("Trajet (ex : Paris → Lyon) :");
        JTextField txtTrajet = new JTextField();

        JLabel lblDate = new JLabel("Date de réservation :");
        JFormattedTextField txtDate = new JFormattedTextField(new SimpleDateFormat("yyyy-MM-dd")); // Format date

        JLabel lblStatut = new JLabel("Statut :");
        JComboBox<String> comboStatut = new JComboBox<>(new String[]{"Confirmée", "En attente", "Annulée"});

        JButton btnSubmit = new JButton("Ajouter");
        btnSubmit.addActionListener(e -> {
            Voyageur voyageur = (Voyageur) comboVoyageurs.getSelectedItem();
            String trajetStr = txtTrajet.getText();
            String dateStr = txtDate.getText();
            String statut = (String) comboStatut.getSelectedItem();

            if (voyageur == null || trajetStr.isEmpty() || dateStr.isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Veuillez remplir tous les champs.", "Erreur", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                Date dateReservation = new SimpleDateFormat("yyyy-MM-dd").parse(dateStr);
                Reservation reservation = new Reservation(); // Constructeur corrigé (assumé vide)
                reservation.setVoyageur(voyageur);
                Trajet trajet = new Trajet(); // Assumé que Trajet est une classe ; ajustez si trajet est String
                trajet.setDescription(trajetStr); // Assumé que Trajet a setDescription
                reservation.setTrajet(trajet); // Type corrigé
                reservation.setDateReservation(dateReservation); // Type corrigé (si setDateReservation accepte Date)
                reservation.setStatut(statut);

                ReservationDAO dao = new ReservationDAO();
                dao.ajouterReservation(reservation); // Méthode ajoutée dans ReservationDAO

                JOptionPane.showMessageDialog(dialog, "Réservation ajoutée avec succès !", "Succès", JOptionPane.INFORMATION_MESSAGE);
                dialog.dispose();
                loadReservations(); // Rafraîchit la liste
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "Erreur lors de l'ajout : " + ex.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        });

        dialog.add(lblVoyageur);
        dialog.add(comboVoyageurs);
        dialog.add(lblTrajet);
        dialog.add(txtTrajet);
        dialog.add(lblDate);
        dialog.add(txtDate);
        dialog.add(lblStatut);
        dialog.add(comboStatut);
        dialog.add(new JLabel()); // Espace
        dialog.add(btnSubmit);

        dialog.setVisible(true);
    }

    // Méthode pour charger les voyageurs dans la combo box
    private void loadVoyageursIntoCombo(JComboBox<Voyageur> combo) {
        VoyageurDAO voyageurDAO = new VoyageurDAO();
        List<Voyageur> voyageurs = voyageurDAO.getAllVoyageurs();
        for (Voyageur v : voyageurs) {
            combo.addItem(v);
        }
        if (voyageurs.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Aucun voyageur enregistré. Ajoutez-en un d'abord.", "Info", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    // Méthode loadReservations() ajoutée
    private void loadReservations() {
        // Implémentation exemple ; ajustez selon vos besoins
        ReservationDAO dao = new ReservationDAO();
        List<Reservation> reservations = dao.getAllReservations();
        tableModel.setRowCount(0);
        for (Reservation r : reservations) {
            tableModel.addRow(new Object[]{
                r.getId(),
                r.getVoyageur().getNom() + " " + r.getVoyageur().getPrenom(),
                r.getTrajet().getDescription(),
                new SimpleDateFormat("yyyy-MM-dd").format(r.getDateReservation()),
                r.getStatut()
            });
        }
    }

    // Méthode setupTable() ajoutée
    private void setupTable() {
        // Implémentation exemple ; ajustez selon vos besoins
        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 13));
        header.setBackground(ADMIN_PRIMARY);
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(0, 40));
    }

    // Méthode createAdminButton() ajoutée
    private JButton createAdminButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(140, 40));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        // Ajout d'effets hover si nécessaire
        return button;
    }

    // Méthode createStatsPanel() ajoutée
    private JPanel createStatsPanel() {
        JPanel statsPanel = new JPanel(new GridLayout(1, 4, 15, 0));
        statsPanel.setBackground(ADMIN_CARD);
        statsPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));
        // Ajoutez vos cartes de stats ici
        return statsPanel;
    }

    // Méthode createFooterPanel() ajoutée
    private JPanel createFooterPanel() {
        JPanel footerPanel = new JPanel(new BorderLayout());
        footerPanel.setBackground(ADMIN_BACKGROUND);
        footerPanel.setBorder(BorderFactory.createEmptyBorder(15, 0, 0, 0));
        JLabel infoLabel = new JLabel("🔍 Vue administrateur - Toutes les réservations du système", JLabel.CENTER);
        infoLabel.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        infoLabel.setForeground(new Color(108, 117, 125));
        footerPanel.add(infoLabel, BorderLayout.CENTER);
        return footerPanel;
    }

    // Autres méthodes comme createStatCard(), createAdminButtonPanel(), etc., peuvent être ajoutées de la même manière si manquantes.

    // Le reste du code (comme updateStatsDisplay(), etc.) doit être défini de la même façon si d'autres erreurs apparaissent.
}