package views.Employe;

import model.Reservation;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.List;

public class ReservationEmployeView extends JPanel {
    // Couleurs du thème
    private static final Color PRIMARY_COLOR = new Color(51, 122, 183);
    private static final Color SUCCESS_COLOR = new Color(92, 184, 92);
    private static final Color WARNING_COLOR = new Color(240, 173, 78);
    private static final Color DANGER_COLOR = new Color(217, 83, 79);
    private static final Color BACKGROUND_COLOR = new Color(248, 249, 250);
    private static final Color CARD_COLOR = Color.WHITE;
    private static final Color TEXT_COLOR = new Color(52, 58, 64);
    private static final Color BORDER_COLOR = new Color(222, 226, 230);

    private JTable table;
    private DefaultTableModel tableModel;
    private JButton btnAjouter, btnModifier, btnSupprimer, btnActualiser;

    public ReservationEmployeView() {
        setLayout(new BorderLayout(10, 10));
        setBackground(BACKGROUND_COLOR);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        initializeComponents();
        setupLayout();
        applyStyles();
    }

    private void initializeComponents() {
        // Titre avec icône
        JLabel titleLabel = new JLabel("📋 Gestion des Réservations", JLabel.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(TEXT_COLOR);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));

        // Colonnes du tableau
        String[] columns = {
            "ID", 
            "👤 Voyageur", 
            "🚌 Trajet", 
            "📅 Date", 
            "📊 Statut"
        };

        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);
        
        // Boutons avec icônes
        btnAjouter = createStyledButton("➕ Ajouter", SUCCESS_COLOR);
        btnModifier = createStyledButton("✏️ Modifier", WARNING_COLOR);
        btnSupprimer = createStyledButton("🗑️ Supprimer", DANGER_COLOR);
        btnActualiser = createStyledButton("🔄 Actualiser", PRIMARY_COLOR);

        add(titleLabel, BorderLayout.NORTH);
    }

    private void setupLayout() {
        // Panel principal du tableau
        JPanel tablePanel = new JPanel(new BorderLayout(10, 10));
        tablePanel.setBackground(CARD_COLOR);
        tablePanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_COLOR, 1),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        // Configuration du tableau
        setupTable();
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(BORDER_COLOR));
        scrollPane.getViewport().setBackground(Color.WHITE);

        tablePanel.add(scrollPane, BorderLayout.CENTER);

        // Panel des boutons
        JPanel buttonPanel = createButtonPanel();
        tablePanel.add(buttonPanel, BorderLayout.SOUTH);

        add(tablePanel, BorderLayout.CENTER);

        // Panel d'informations
        JPanel infoPanel = createInfoPanel();
        add(infoPanel, BorderLayout.SOUTH);
    }

    private void setupTable() {
        // Style de l'en-tête
        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 12));
        header.setBackground(PRIMARY_COLOR);
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(0, 35));

        // Style du tableau
        table.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        table.setRowHeight(30);
        table.setGridColor(BORDER_COLOR);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setSelectionBackground(new Color(PRIMARY_COLOR.getRed(), PRIMARY_COLOR.getGreen(), PRIMARY_COLOR.getBlue(), 50));
        table.setSelectionForeground(TEXT_COLOR);

        // Largeurs des colonnes
        table.getColumnModel().getColumn(0).setPreferredWidth(50);  // ID
        table.getColumnModel().getColumn(1).setPreferredWidth(150); // Voyageur
        table.getColumnModel().getColumn(2).setPreferredWidth(200); // Trajet
        table.getColumnModel().getColumn(3).setPreferredWidth(100); // Date
        table.getColumnModel().getColumn(4).setPreferredWidth(120); // Statut

        // Renderer personnalisé pour le statut
        table.getColumnModel().getColumn(4).setCellRenderer(new StatusCellRenderer());

        // Centrer certaines colonnes
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        table.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
        table.getColumnModel().getColumn(3).setCellRenderer(centerRenderer);
    }

    private JPanel createButtonPanel() {
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 15));
        buttonPanel.setBackground(CARD_COLOR);

        buttonPanel.add(btnAjouter);
        buttonPanel.add(btnModifier);
        buttonPanel.add(btnSupprimer);
        buttonPanel.add(Box.createHorizontalStrut(20));
        buttonPanel.add(btnActualiser);

        return buttonPanel;
    }

    private JPanel createInfoPanel() {
        JPanel infoPanel = new JPanel(new BorderLayout());
        infoPanel.setBackground(BACKGROUND_COLOR);
        infoPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));

        JLabel infoLabel = new JLabel("💡 Cliquez sur une ligne pour sélectionner une réservation", JLabel.CENTER);
        infoLabel.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        infoLabel.setForeground(new Color(108, 117, 125));

        infoPanel.add(infoLabel, BorderLayout.CENTER);
        return infoPanel;
    }

    private JButton createStyledButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 11));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(120, 35));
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

    private void applyStyles() {
        // Styles globaux déjà appliqués dans les méthodes de création
    }

    // ✅ Lier la liste des réservations au tableau
    public void setReservationList(List<Reservation> reservations) {
        tableModel.setRowCount(0);
        for (Reservation r : reservations) {
            tableModel.addRow(new Object[]{
                r.getId_reservation(),
                r.getVoyageurNomComplet(),
                r.getTrajetDescription(),
                r.getDateReservationFormatted(),
                r.getStatut()
            });
        }
        
        // Mettre à jour le compteur
        updateReservationCount(reservations.size());
    }

    private void updateReservationCount(int count) {
        // Vous pouvez ajouter un label de comptage si nécessaire
    }

    // ✅ Retourne la réservation sélectionnée dans le tableau
    public Reservation getReservationSelectionnee() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) return null;

        try {
            int id = (int) tableModel.getValueAt(selectedRow, 0);
            // Retourner un objet avec l'ID pour que le contrôleur puisse récupérer les détails complets
            Reservation res = new Reservation(id, null, null, null, null);
            return res;
        } catch (Exception e) {
            return null;
        }
    }

    // Getters pour les boutons
    public JButton getBtnAjouter() { return btnAjouter; }
    public JButton getBtnModifier() { return btnModifier; }
    public JButton getBtnSupprimer() { return btnSupprimer; }
    public JButton getBtnActualiser() { return btnActualiser; }
    public JTable getTable() { return table; }

    // Classe pour le rendu personnalisé du statut
    private static class StatusCellRenderer extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, 
                boolean isSelected, boolean hasFocus, int row, int column) {
            super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
            
            if (value != null) {
                String statut = value.toString().toLowerCase();
                setText("  " + value.toString() + "  ");
                setHorizontalAlignment(JLabel.CENTER);
                setOpaque(true);
                
                if (!isSelected) {
                    switch (statut) {
                        case "confirmé":
                        case "confirme":
                            setBackground(new Color(212, 237, 218));
                            setForeground(new Color(21, 87, 36));
                            break;
                        case "en attente":
                            setBackground(new Color(255, 243, 205));
                            setForeground(new Color(133, 100, 4));
                            break;
                        case "annulé":
                        case "annule":
                            setBackground(new Color(248, 215, 218));
                            setForeground(new Color(114, 28, 36));
                            break;
                        default:
                            setBackground(new Color(207, 226, 255));
                            setForeground(new Color(6, 44, 82));
                    }
                }
            }
            
            return this;
        }
    }
}