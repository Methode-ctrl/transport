package views.Employe;

import model.Horaire;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

import dao.HoraireDAO;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class HorairesEmployeView extends JPanel {
    private JTable table;
    private DefaultTableModel model;
    private final JButton btnRafraichir;

    // Couleurs du thème
    private final Color PRIMARY_COLOR = new Color(52, 152, 219); // Bleu
    private final Color SUCCESS_COLOR = new Color(46, 204, 113); // Vert
    private final Color INFO_COLOR = new Color(23, 162, 184); // Bleu info
    private final Color BACKGROUND_COLOR = new Color(248, 249, 250); // Gris clair
    private final Color CARD_COLOR = Color.WHITE;
    private final Color TEXT_COLOR = new Color(52, 58, 64);
    private final Color ACCENT_COLOR = new Color(108, 117, 125);
    private List<Horaire> horaires;

    public HorairesEmployeView(List<Horaire> horaires) {
        setLayout(new BorderLayout(15, 15));
        setBackground(BACKGROUND_COLOR);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        btnRafraichir = createStyledButton("🔄 Rafraîchir", INFO_COLOR);
        
        initComponents();
        setupTable();
        // chargerHoraires(horaires);
        this.horaires = new HoraireDAO().getAllHoraires();
        if (this.horaires == null) {
             this.horaires = new ArrayList<>();
        }
    }

    private void initComponents() {
        // En-tête avec titre et statistiques
        JPanel headerPanel = createHeaderPanel();
        add(headerPanel, BorderLayout.NORTH);

        // Panneau principal de la table
        JPanel mainPanel = createMainPanel();
        add(mainPanel, BorderLayout.CENTER);

        // Pied de page avec boutons
        JPanel footerPanel = createFooterPanel();
        add(footerPanel, BorderLayout.SOUTH);
    }

    private JPanel createHeaderPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BACKGROUND_COLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));

        // Titre principal
        JLabel mainTitle = new JLabel("🚌 Mes Horaires de Transport", SwingConstants.CENTER);
        mainTitle.setFont(new Font("Segoe UI", Font.BOLD, 26));
        mainTitle.setForeground(TEXT_COLOR);

        // Sous-titre
        JLabel subtitle = new JLabel("Consultez vos horaires et trajets assignés", SwingConstants.CENTER);
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitle.setForeground(ACCENT_COLOR);
        subtitle.setBorder(BorderFactory.createEmptyBorder(5, 0, 0, 0));

        // Panneau de statistiques
        JPanel statsPanel = createStatsPanel();

        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.setBackground(BACKGROUND_COLOR);
        titlePanel.add(mainTitle, BorderLayout.CENTER);
        titlePanel.add(subtitle, BorderLayout.SOUTH);

        panel.add(titlePanel, BorderLayout.CENTER);
        panel.add(statsPanel, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createStatsPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));
        panel.setBackground(BACKGROUND_COLOR);

        // Carte de statistique
        JPanel totalCard = createStatCard("📊 Total", "0", PRIMARY_COLOR);
        JPanel todayCard = createStatCard("📅 Aujourd'hui", "0", SUCCESS_COLOR);
        JPanel weekCard = createStatCard("📆 Cette semaine", "0", INFO_COLOR);

        panel.add(totalCard);
        panel.add(todayCard);
        panel.add(weekCard);

        return panel;
    }

    private JPanel createStatCard(String title, String value, Color accentColor) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(CARD_COLOR);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(accentColor, 2),
                BorderFactory.createEmptyBorder(15, 20, 15, 20)));
        card.setPreferredSize(new Dimension(150, 80));

        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        titleLabel.setForeground(accentColor);

        JLabel valueLabel = new JLabel(value, SwingConstants.CENTER);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        valueLabel.setForeground(TEXT_COLOR);

        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);

        return card;
    }

    private JPanel createMainPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(CARD_COLOR);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(222, 226, 230), 1),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)));

        // En-tête de la section table
        JPanel tableHeader = new JPanel(new BorderLayout());
        tableHeader.setBackground(CARD_COLOR);
        tableHeader.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));

        JLabel tableTitle = new JLabel("📋 Planning des horaires");
        tableTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        tableTitle.setForeground(TEXT_COLOR);

        JLabel tableSubtitle = new JLabel("Liste de tous vos horaires assignés");
        tableSubtitle.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tableSubtitle.setForeground(ACCENT_COLOR);

        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.setBackground(CARD_COLOR);
        titlePanel.add(tableTitle, BorderLayout.NORTH);
        titlePanel.add(tableSubtitle, BorderLayout.SOUTH);

        tableHeader.add(titlePanel, BorderLayout.WEST);

        panel.add(tableHeader, BorderLayout.NORTH);

        return panel;
    }

    private void setupTable() {
        String[] columns = { "🆔 ID", "👤 Employé", "🚌 Trajet", "📅 Date", "🕐 Heure", "📍 Statut" };
        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);

        // Style général de la table
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setRowHeight(40);
        table.setShowGrid(false);
        table.setIntercellSpacing(new Dimension(0, 1));
        table.setSelectionBackground(PRIMARY_COLOR.brighter().brighter());
        table.setSelectionForeground(TEXT_COLOR);
        table.setBackground(CARD_COLOR);

        // Style de l'en-tête
        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 13));
        header.setBackground(new Color(73, 80, 87));
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(0, 45));
        header.setBorder(BorderFactory.createEmptyBorder());

        // Configuration des largeurs de colonnes
        table.getColumnModel().getColumn(0).setPreferredWidth(60); // ID
        table.getColumnModel().getColumn(1).setPreferredWidth(180); // Employé
        table.getColumnModel().getColumn(2).setPreferredWidth(220); // Trajet
        table.getColumnModel().getColumn(3).setPreferredWidth(100); // Date
        table.getColumnModel().getColumn(4).setPreferredWidth(80); // Heure
        table.getColumnModel().getColumn(5).setPreferredWidth(100); // Statut

        // Renderer personnalisé pour les colonnes
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        table.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
        table.getColumnModel().getColumn(3).setCellRenderer(centerRenderer);
        table.getColumnModel().getColumn(4).setCellRenderer(centerRenderer);

        // Renderer pour le statut avec couleurs
        table.getColumnModel().getColumn(5).setCellRenderer(new StatusCellRenderer());

        // ScrollPane avec style
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(222, 226, 230), 1));
        scrollPane.getViewport().setBackground(CARD_COLOR);

        // Ajout de lignes alternées
        table.setDefaultRenderer(Object.class, new AlternatingRowRenderer());

        // Ajouter à la panel principale
        ((JPanel) getComponent(1)).add(scrollPane, BorderLayout.CENTER);
    }

    private JPanel createFooterPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BACKGROUND_COLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(15, 0, 0, 0));

        // Info à gauche
        JLabel infoLabel = new JLabel("💡 Astuce: Double-cliquez sur une ligne pour voir plus de détails");
        infoLabel.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        infoLabel.setForeground(ACCENT_COLOR);

        // Boutons à droite
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        buttonPanel.setBackground(BACKGROUND_COLOR);
        buttonPanel.add(btnRafraichir);

        panel.add(infoLabel, BorderLayout.WEST);
        panel.add(buttonPanel, BorderLayout.EAST);

        return panel;
    }

    private JButton createStyledButton(String text, Color backgroundColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setBackground(backgroundColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(130, 35));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Effet hover
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(backgroundColor.brighter());
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(backgroundColor);
            }
        });

        return button;
    }

    private void chargerHoraires(List<Horaire> horaires) {
        model.setRowCount(0);
        for (Horaire h : horaires) {
            // Déterminer le statut basé sur la date/heure
            String statut = determinerStatut(h.getDateDepart(), h.getHeureDepart());

            model.addRow(new Object[] {
                    h.getIdHoraire(),
                    h.getNomCompletEmploye(),
                    h.getTrajetComplet(),
                    h.getDateDepart(),
                    h.getHeureDepart(),
                    statut
            });
        }

        // Mettre à jour les statistiques
        updateStatistics(horaires);
    }

    private String determinerStatut(String date, String heure) {
        // Logique simple pour déterminer le statut
        // Dans une vraie application, comparer avec la date/heure actuelle
        return "À venir"; // ou "En cours", "Terminé", etc.
    }

    private void updateStatistics(List<Horaire> horaires) {
        // Mettre à jour les cartes de statistiques
        // Cette logique devrait être améliorée pour calculer les vraies statistiques
        JPanel statsPanel = (JPanel) ((JPanel) getComponent(0)).getComponent(1);

        // Trouver et mettre à jour la première carte (Total)
        JPanel totalCard = (JPanel) statsPanel.getComponent(0);
        JLabel totalValue = (JLabel) totalCard.getComponent(1);
        totalValue.setText(String.valueOf(horaires.size()));
    }

    public JButton getBtnRafraichir() {
        return btnRafraichir;
    }

    public void majHoraires(List<Horaire> horaires) {
        chargerHoraires(horaires);
    }

    // Renderer pour les lignes alternées
    private class AlternatingRowRenderer extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

            if (!isSelected) {
                if (row % 2 == 0) {
                    c.setBackground(CARD_COLOR);
                } else {
                    c.setBackground(new Color(248, 249, 250));
                }
            }
            return c;
        }
    }

    // Renderer pour la colonne statut
    private class StatusCellRenderer extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

            setHorizontalAlignment(JLabel.CENTER);
            setFont(new Font("Segoe UI", Font.BOLD, 11));

            String status = value.toString();
            switch (status) {
                case "À venir":
                    setForeground(new Color(0, 123, 255));
                    setText("🟢 " + status);
                    break;
                case "En cours":
                    setForeground(new Color(255, 193, 7));
                    setText("🟡 " + status);
                    break;
                case "Terminé":
                    setForeground(new Color(108, 117, 125));
                    setText("⚪ " + status);
                    break;
                default:
                    setForeground(TEXT_COLOR);
                    setText(status);
            }

            return c;
        }
    }
}