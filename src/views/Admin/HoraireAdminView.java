package views.Admin;

import model.Horaire;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.List;

public class HoraireAdminView extends JPanel {

    private JTable table;
    private DefaultTableModel model;
    private JButton btnAjouter;
    private JButton btnModifier;
    private JButton btnSupprimer;
    
    // Couleurs du thème
    private final Color PRIMARY_COLOR = new Color(52, 152, 219);      // Bleu
    private final Color SUCCESS_COLOR = new Color(46, 204, 113);      // Vert
    private final Color WARNING_COLOR = new Color(241, 196, 15);      // Jaune
    private final Color DANGER_COLOR = new Color(231, 76, 60);        // Rouge
    private final Color BACKGROUND_COLOR = new Color(248, 249, 250);   // Gris clair
    private final Color CARD_COLOR = Color.WHITE;
    private final Color TEXT_COLOR = new Color(52, 58, 64);

    public HoraireAdminView() {
        setLayout(new BorderLayout(15, 15));
        setBackground(BACKGROUND_COLOR);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        initComponents();
        setupTable();
        setupButtons();
    }

    private void initComponents() {
        // Titre avec icône
        JPanel headerPanel = createHeaderPanel();
        add(headerPanel, BorderLayout.NORTH);

        // Table dans un panneau avec bordure
        JPanel tablePanel = createTablePanel();
        add(tablePanel, BorderLayout.CENTER);

        // Panneau des boutons
        JPanel buttonPanel = createButtonPanel();
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private JPanel createHeaderPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BACKGROUND_COLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));

        JLabel title = new JLabel("📅 Gestion des Horaires", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(TEXT_COLOR);

        JLabel subtitle = new JLabel("Administration des horaires de transport", SwingConstants.CENTER);
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitle.setForeground(Color.GRAY);

        panel.add(title, BorderLayout.CENTER);
        panel.add(subtitle, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(CARD_COLOR);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(222, 226, 230), 1),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        // Titre de la section
        JLabel tableTitle = new JLabel("📊 Liste des horaires");
        tableTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
        tableTitle.setForeground(TEXT_COLOR);
        tableTitle.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        panel.add(tableTitle, BorderLayout.NORTH);

        return panel;
    }

    private void setupTable() {
        String[] columns = {"ID", "👤 Employé", "🚌 Trajet", "📅 Date", "🕐 Heure"};
        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);
        
        // Style de la table
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setRowHeight(35);
        table.setShowGrid(true);
        table.setGridColor(new Color(238, 238, 238));
        table.setSelectionBackground(PRIMARY_COLOR.brighter());
        table.setSelectionForeground(Color.WHITE);
        table.setBackground(Color.WHITE);
        
        // Style de l'en-tête
        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 13));
        header.setBackground(PRIMARY_COLOR);
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(0, 40));

        // Largeurs des colonnes
        table.getColumnModel().getColumn(0).setPreferredWidth(50);   // ID
        table.getColumnModel().getColumn(1).setPreferredWidth(150);  // Employé
        table.getColumnModel().getColumn(2).setPreferredWidth(200);  // Trajet
        table.getColumnModel().getColumn(3).setPreferredWidth(100);  // Date
        table.getColumnModel().getColumn(4).setPreferredWidth(80);   // Heure

        // Renderer personnalisé pour centrer le contenu
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        table.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
        table.getColumnModel().getColumn(3).setCellRenderer(centerRenderer);
        table.getColumnModel().getColumn(4).setCellRenderer(centerRenderer);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(222, 226, 230), 1));
        scrollPane.getViewport().setBackground(Color.WHITE);
        
        // Ajouter à la table panel
        ((JPanel) getComponent(1)).add(scrollPane, BorderLayout.CENTER);
    }

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        panel.setBackground(BACKGROUND_COLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(15, 0, 0, 0));

        return panel;
    }

    private void setupButtons() {
        btnAjouter = createStyledButton("➕ Ajouter", SUCCESS_COLOR);
        btnModifier = createStyledButton("✏️ Modifier", WARNING_COLOR);
        btnSupprimer = createStyledButton("🗑️ Supprimer", DANGER_COLOR);

        JPanel buttonPanel = (JPanel) getComponent(2);
        buttonPanel.add(btnAjouter);
        buttonPanel.add(btnModifier);
        buttonPanel.add(btnSupprimer);
    }

    private JButton createStyledButton(String text, Color backgroundColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setBackground(backgroundColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(120, 35));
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

    public void updateTable(List<Horaire> horaires) {
        model.setRowCount(0);
        for (Horaire h : horaires) {
            model.addRow(new Object[]{
                    h.getIdHoraire(),
                    h.getNomCompletEmploye(),
                    h.getTrajetComplet(),
                    h.getDateDepart(),
                    h.getHeureDepart()
            });
        }
    }

    public Horaire getHoraireSelectionne() {
        int row = table.getSelectedRow();
        if (row == -1) {
            return null;
        }
        
        // Récupérer les données de la ligne sélectionnée
        Long idHoraire = (Long) model.getValueAt(row, 0);
        String dateDepart = (String) model.getValueAt(row, 3);
        String heureDepart = (String) model.getValueAt(row, 4);
        
        // Créer un objet Horaire simple avec l'ID pour permettre la récupération complète
        return new Horaire(idHoraire, 0, 0, dateDepart, heureDepart);
    }

    // Getters pour les boutons
    public JButton getBtnAjouter() { return btnAjouter; }
    public JButton getBtnModifier() { return btnModifier; }
    public JButton getBtnSupprimer() { return btnSupprimer; }
}