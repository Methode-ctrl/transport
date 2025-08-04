package views.Admin;

import dao.ReservationDAO;
import model.Reservation;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.List;
import java.util.logging.Logger;
import java.util.logging.Level;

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
        loadReservations();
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
        setupTable();

        // Boutons d'action admin
        btnRefresh = createAdminButton("🔄 Actualiser", ADMIN_INFO);
        btnExport = createAdminButton("📊 Exporter", ADMIN_SUCCESS);
        btnStats = createAdminButton("📈 Statistiques", ADMIN_WARNING);

        add(titleLabel, BorderLayout.NORTH);
    }

    private void setupLayout() {
        // Panel principal du tableau
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(ADMIN_CARD);
        mainPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(ADMIN_BORDER, 2),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        // Panel de statistiques en haut
        JPanel statsPanel = createStatsPanel();
        mainPanel.add(statsPanel, BorderLayout.NORTH);

        // Tableau avec scroll
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(ADMIN_BORDER),
                "📋 Liste Complète des Réservations",
                0, 0,
                new Font("Segoe UI", Font.BOLD, 14),
                ADMIN_TEXT
            ),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        scrollPane.getViewport().setBackground(Color.WHITE);
        
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // Panel des boutons admin
        JPanel adminButtonPanel = createAdminButtonPanel();
        mainPanel.add(adminButtonPanel, BorderLayout.SOUTH);

        add(mainPanel, BorderLayout.CENTER);

        // Panel d'informations en bas
        JPanel footerPanel = createFooterPanel();
        add(footerPanel, BorderLayout.SOUTH);
    }

    private void setupTable() {
        // Style de l'en-tête
        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 13));
        header.setBackground(ADMIN_PRIMARY);
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(0, 40));

        // Style du tableau
        table.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        table.setRowHeight(35);
        table.setGridColor(ADMIN_BORDER);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setSelectionBackground(new Color(ADMIN_INFO.getRed(), ADMIN_INFO.getGreen(), ADMIN_INFO.getBlue(), 100));
        table.setSelectionForeground(ADMIN_TEXT);

        // Configuration des largeurs de colonnes
        table.getColumnModel().getColumn(0).setPreferredWidth(60);  // ID
        table.getColumnModel().getColumn(1).setPreferredWidth(180); // Voyageur
        table.getColumnModel().getColumn(2).setPreferredWidth(220); // Trajet
        table.getColumnModel().getColumn(3).setPreferredWidth(120); // Date
        table.getColumnModel().getColumn(4).setPreferredWidth(120); // Statut

        // Renderers personnalisés
        table.getColumnModel().getColumn(4).setCellRenderer(new AdminStatusRenderer());
        
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        table.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
        table.getColumnModel().getColumn(3).setCellRenderer(centerRenderer);

        // Alternance des couleurs de lignes
        table.setDefaultRenderer(Object.class, new AlternatingRowRenderer());
    }

    private JPanel createStatsPanel() {
        JPanel statsPanel = new JPanel(new GridLayout(1, 4, 15, 0));
        statsPanel.setBackground(ADMIN_CARD);
        statsPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));

        // Cartes de statistiques avec références aux labels
        JPanel totalCard = createStatCard("📊 Total", "0", "réservations", ADMIN_INFO);
        JPanel confirmedCard = createStatCard("✅ Confirmées", "0", "réservations", ADMIN_SUCCESS);
        JPanel pendingCard = createStatCard("⏳ En attente", "0", "réservations", ADMIN_WARNING);
        JPanel cancelledCard = createStatCard("❌ Annulées", "0", "réservations", ADMIN_DANGER);

        statsPanel.add(totalCard);
        statsPanel.add(confirmedCard);
        statsPanel.add(pendingCard);
        statsPanel.add(cancelledCard);

        return statsPanel;
    }

    private JPanel createStatCard(String title, String value, String subtitle, Color color) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(color, 2),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        JLabel titleLabel = new JLabel(title, JLabel.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        titleLabel.setForeground(color);

        JLabel valueLabel = new JLabel(value, JLabel.CENTER);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        valueLabel.setForeground(ADMIN_TEXT);

        JLabel subtitleLabel = new JLabel(subtitle, JLabel.CENTER);
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        subtitleLabel.setForeground(new Color(108, 117, 125));

        // 🔥 CORRECTION: Stocker les références aux labels de valeur
        if (title.contains("Total")) {
            lblTotalValue = valueLabel;
        } else if (title.contains("Confirmées")) {
            lblConfirmedValue = valueLabel;
        } else if (title.contains("En attente")) {
            lblPendingValue = valueLabel;
        } else if (title.contains("Annulées")) {
            lblCancelledValue = valueLabel;
        }

        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);
        card.add(subtitleLabel, BorderLayout.SOUTH);

        return card;
    }

    private JPanel createAdminButtonPanel() {
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 20));
        buttonPanel.setBackground(ADMIN_CARD);

        buttonPanel.add(btnRefresh);
        buttonPanel.add(Box.createHorizontalStrut(10));
        buttonPanel.add(btnExport);
        buttonPanel.add(btnStats);

        return buttonPanel;
    }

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

    private JButton createAdminButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(140, 40));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Effet hover plus prononcé pour admin
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            Color originalColor = button.getBackground();
            
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                button.setBackground(color.darker());
                button.setBorder(BorderFactory.createRaisedBevelBorder());
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                button.setBackground(originalColor);
                button.setBorder(null);
            }
        });

        return button;
    }

    // 🔥 CORRECTION PRINCIPALE: Méthode loadReservations corrigée avec debugging
    public void loadReservations() {
        try {
            LOGGER.info("=== DÉBUT CHARGEMENT RÉSERVATIONS ADMIN ===");
            
            // 🔥 CORRECTION: Créer le DAO et récupérer les réservations
            ReservationDAO dao = new ReservationDAO();
            List<Reservation> reservations = dao.getAllReservations();
            
            LOGGER.info("Nombre de réservations récupérées: " + (reservations != null ? reservations.size() : "null"));
            
            // Vider le tableau existant sur EDT
            SwingUtilities.invokeLater(() -> {
                tableModel.setRowCount(0);
                LOGGER.info("Tableau vidé");
            });
            
            if (reservations == null || reservations.isEmpty()) {
                LOGGER.warning("Aucune réservation trouvée dans la base de données");
                SwingUtilities.invokeLater(() -> {
                    updateStatsDisplay(0, 0, 0, 0);
                    JOptionPane.showMessageDialog(this, 
                        "Aucune réservation trouvée dans la base de données.",
                        "Information", 
                        JOptionPane.INFORMATION_MESSAGE);
                });
                return;
            }
            
            // Variables pour les statistiques
            int total = 0, confirmed = 0, pending = 0, cancelled = 0;
            
            // 🔥 CORRECTION: Parcourir les objets Reservation avec logs détaillés
            for (int i = 0; i < reservations.size(); i++) {
                Reservation r = reservations.get(i);
                LOGGER.info("Traitement réservation " + (i+1) + "/" + reservations.size());
                
                if (r != null) {
                    try {
                        // Debug des données de la réservation
                        LOGGER.info("ID: " + r.getId_reservation());
                        LOGGER.info("Voyageur: " + (r.getVoyageur() != null ? "OK" : "NULL"));
                        LOGGER.info("Trajet: " + (r.getTrajet() != null ? "OK" : "NULL"));
                        LOGGER.info("Statut: " + r.getStatut());
                        
                        // Formatage sécurisé des données d'affichage
                        String voyageurInfo = formatVoyageurInfo(r);
                        String trajetInfo = formatTrajetInfo(r);
                        String dateInfo = formatDateInfo(r);
                        String statutInfo = r.getStatut() != null ? r.getStatut() : "Non défini";
                        
                        LOGGER.info("Données formatées - Voyageur: " + voyageurInfo + ", Trajet: " + trajetInfo);
                        
                        // Ajouter la ligne au tableau sur EDT
                        final Object[] rowData = {
                            r.getId_reservation(),
                            voyageurInfo,
                            trajetInfo,
                            dateInfo,
                            statutInfo
                        };
                        
                        SwingUtilities.invokeLater(() -> {
                            tableModel.addRow(rowData);
                            LOGGER.info("Ligne ajoutée au tableau: ID " + rowData[0]);
                        });
                        
                        // Comptage des statuts
                        total++;
                        if (statutInfo != null) {
                            String statut = statutInfo.toLowerCase().trim();
                            if (statut.contains("confirmé") || statut.contains("confirme")) {
                                confirmed++;
                            } else if (statut.contains("attente")) {
                                pending++;
                            } else if (statut.contains("annulé") || statut.contains("annule")) {
                                cancelled++;
                            }
                        }
                        
                    } catch (Exception e) {
                        LOGGER.log(Level.WARNING, "Erreur lors du traitement de la réservation " + r.getId_reservation(), e);
                        // Continuer avec la suivante
                    }
                } else {
                    LOGGER.warning("Réservation null à l'index " + i);
                }
            }
            
            // Mise à jour des statistiques sur EDT
            final int finalTotal = total;
            final int finalConfirmed = confirmed;
            final int finalPending = pending;
            final int finalCancelled = cancelled;
            
            SwingUtilities.invokeLater(() -> {
                updateStatsDisplay(finalTotal, finalConfirmed, finalPending, finalCancelled);
                LOGGER.info("Statistiques mises à jour");
            });
            
            LOGGER.info(String.format("=== CHARGEMENT TERMINÉ: %d réservations (Confirmées: %d, En attente: %d, Annulées: %d) ===", 
                       total, confirmed, pending, cancelled));
            
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "ERREUR CRITIQUE lors du chargement des réservations: " + e.getMessage(), e);
            e.printStackTrace(); // Pour voir la stack trace complète
            
            SwingUtilities.invokeLater(() -> {
                JOptionPane.showMessageDialog(this, 
                    "❌ ERREUR CRITIQUE de chargement des réservations :\n" + 
                    e.getClass().getSimpleName() + ": " + e.getMessage() + "\n\n" +
                    "Vérifiez la console pour plus de détails.",
                    "Erreur Admin", 
                    JOptionPane.ERROR_MESSAGE);
                
                // Afficher des statistiques vides en cas d'erreur
                updateStatsDisplay(0, 0, 0, 0);
            });
        }
    }

    // 🔥 NOUVELLES MÉTHODES UTILITAIRES POUR LE FORMATAGE SÉCURISÉ

    private String formatVoyageurInfo(Reservation r) {
        try {
            // Utiliser la méthode du modèle si elle existe
            if (r != null) {
                String result = r.getVoyageurNomComplet();
                if (result != null && !result.trim().isEmpty()) {
                    return result;
                }
            }
        } catch (Exception e) {
            LOGGER.warning("Erreur avec getVoyageurNomComplet(), utilisation du formatage manuel");
        }
        
        // Formatage manuel en fallback
        if (r == null || r.getVoyageur() == null) {
            return "Voyageur inconnu";
        }
        
        String nom = r.getVoyageur().getNom();
        String prenom = r.getVoyageur().getPrenom();
        
        // Debug logs
        LOGGER.info("Debug Voyageur - Nom: '" + nom + "', Prénom: '" + prenom + "'");
        
        if (nom == null || nom.equals("null")) nom = "Nom inconnu";
        if (prenom == null || prenom.equals("null")) prenom = "";
        
        String result = (nom + " " + prenom).trim();
        LOGGER.info("Résultat formatage voyageur: '" + result + "'");
        return result;
    }

    private String formatTrajetInfo(Reservation r) {
        try {
            // Utiliser la méthode du modèle si elle existe
            if (r != null) {
                String result = r.getTrajetDescription();
                if (result != null && !result.trim().isEmpty()) {
                    return result;
                }
            }
        } catch (Exception e) {
            LOGGER.warning("Erreur avec getTrajetDescription(), utilisation du formatage manuel");
        }
        
        // Formatage manuel en fallback
        if (r == null || r.getTrajet() == null) {
            return "Trajet non défini";
        }
        
        String depart = r.getTrajet().getVilleDepart();
        String arrivee = r.getTrajet().getVilleArrivee();
        
        // Debug logs
        LOGGER.info("Debug Trajet - Départ: '" + depart + "', Arrivée: '" + arrivee + "'");
        
        if (depart == null || depart.equals("null") || depart.trim().isEmpty()) depart = "?";
        if (arrivee == null || arrivee.equals("null") || arrivee.trim().isEmpty()) arrivee = "?";
        
        String result = depart + " → " + arrivee;
        LOGGER.info("Résultat formatage trajet: '" + result + "'");
        return result;
    }

    private String formatDateInfo(Reservation r) {
        try {
            // Utiliser la méthode du modèle si elle existe
            if (r != null) {
                String result = r.getDateReservationFormatted();
                if (result != null && !result.trim().isEmpty()) {
                    return result;
                }
            }
        } catch (Exception e) {
            LOGGER.warning("Erreur avec getDateReservationFormatted(), utilisation du formatage manuel");
        }
        
        // Formatage manuel en fallback
        if (r == null || r.getDateReservation() == null) {
            return "Date inconnue";
        }
        
        try {
            return r.getDateReservation().toString();
        } catch (Exception e) {
            LOGGER.warning("Erreur de formatage de date pour réservation " + r.getId_reservation());
            return "Format invalide";
        }
    }

    // 🔥 CORRECTION: Mise à jour des statistiques avec les vrais labels
    private void updateStatsDisplay(int total, int confirmed, int pending, int cancelled) {
        SwingUtilities.invokeLater(() -> {
            if (lblTotalValue != null) {
                lblTotalValue.setText(String.valueOf(total));
            }
            if (lblConfirmedValue != null) {
                lblConfirmedValue.setText(String.valueOf(confirmed));
            }
            if (lblPendingValue != null) {
                lblPendingValue.setText(String.valueOf(pending));
            }
            if (lblCancelledValue != null) {
                lblCancelledValue.setText(String.valueOf(cancelled));
            }
            
            LOGGER.info("Statistiques mises à jour dans l'interface");
        });
    }

    // 🔥 MÉTHODE DE TEST POUR DIAGNOSTIQUER LES PROBLÈMES
    public void testDatabaseConnection() {
        try {
            LOGGER.info("=== TEST DE CONNEXION BASE DE DONNÉES ===");
            ReservationDAO dao = new ReservationDAO();
            
            // Test 1: Récupérer juste les IDs
            List<Reservation> ids = dao.getAllReservations();
            LOGGER.info("Test 1 - IDs récupérés: " + (ids != null ? ids.size() : "null"));
            if (ids != null && !ids.isEmpty()) {
                LOGGER.info("Premiers IDs: " + ids.subList(0, Math.min(3, ids.size())));
            }
            
            // Test 2: Récupérer les réservations complètes
            List<Reservation> reservations = dao.getAllReservations();
            LOGGER.info("Test 2 - Réservations complètes: " + (reservations != null ? reservations.size() : "null"));
            
            if (reservations != null && !reservations.isEmpty()) {
                Reservation first = reservations.get(0);
                LOGGER.info("Première réservation - ID: " + first.getId_reservation());
                LOGGER.info("  - Voyageur null? " + (first.getVoyageur() == null));
                if (first.getVoyageur() != null) {
                    LOGGER.info("  - Nom voyageur: '" + first.getVoyageur().getNom() + "'");
                    LOGGER.info("  - Prénom voyageur: '" + first.getVoyageur().getPrenom() + "'");
                }
                LOGGER.info("  - Trajet null? " + (first.getTrajet() == null));
                LOGGER.info("  - Statut: '" + first.getStatut() + "'");
            }
            
            LOGGER.info("=== FIN TEST - TOUT SEMBLE FONCTIONNEL ===");
            
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "PROBLÈME DÉTECTÉ lors du test de connexion:", e);
            JOptionPane.showMessageDialog(this, 
                "🔍 DIAGNOSTIC:\n" +
                "Problème de connexion à la base de données:\n" + 
                e.getClass().getSimpleName() + ": " + e.getMessage(),
                "Diagnostic", 
                JOptionPane.WARNING_MESSAGE);
        }
    }

    // 🔥 MÉTHODE PUBLIQUE POUR RAFRAÎCHIR DEPUIS L'EXTÉRIEUR
    public void refresh() {
        LOGGER.info("Rafraîchissement demandé");
        loadReservations();
    }

    // Getters pour les boutons
    public JButton getBtnRefresh() { return btnRefresh; }
    public JButton getBtnExport() { return btnExport; }
    public JButton getBtnStats() { return btnStats; }
    public JTable getTable() { return table; }

    // 🔥 MÉTHODE POUR OBTENIR LA RÉSERVATION SÉLECTIONNÉE
    public Reservation getSelectedReservation() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            try {
                int reservationId = (Integer) tableModel.getValueAt(selectedRow, 0);
                ReservationDAO dao = new ReservationDAO();
                return dao.getReservationById(reservationId);
            } catch (Exception e) {
                LOGGER.log(Level.WARNING, "Erreur lors de la récupération de la réservation sélectionnée", e);
            }
        }
        return null;
    }

    // Renderer pour l'alternance des couleurs de lignes
    private static class AlternatingRowRenderer extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
            
            if (!isSelected) {
                if (row % 2 == 0) {
                    setBackground(Color.WHITE);
                } else {
                    setBackground(new Color(248, 249, 250));
                }
            }
            
            return this;
        }
    }

    // Renderer personnalisé pour le statut en mode admin
    private static class AdminStatusRenderer extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
            
            if (value != null) {
                String statut = value.toString().toLowerCase().trim();
                setText("  " + value.toString() + "  ");
                setHorizontalAlignment(JLabel.CENTER);
                setOpaque(true);
                setFont(new Font("Segoe UI", Font.BOLD, 11));
                
                if (!isSelected) {
                    if (statut.contains("confirmé") || statut.contains("confirme")) {
                        setBackground(ADMIN_SUCCESS);
                        setForeground(Color.WHITE);
                    } else if (statut.contains("attente")) {
                        setBackground(ADMIN_WARNING);
                        setForeground(Color.BLACK);
                    } else if (statut.contains("annulé") || statut.contains("annule")) {
                        setBackground(ADMIN_DANGER);
                        setForeground(Color.WHITE);
                    } else {
                        setBackground(ADMIN_INFO);
                        setForeground(Color.WHITE);
                    }
                }
            }
            
            return this;
        }
    }
}