// package views.Admin;

// import javax.swing.*;
// import javax.swing.table.DefaultTableModel;
// import java.awt.*;

// public class AccueilAdminView extends JPanel {

//     private final JTable table;
//     private final DefaultTableModel model;
//     private final JPanel center;

//     public AccueilAdminView() {
//         this.setLayout(new BorderLayout());
//         this.setBackground(Color.WHITE);

//         this.table = new JTable();
//         this.model = new DefaultTableModel();
//         this.center = new JPanel(new BorderLayout());

//         this.add(center, BorderLayout.CENTER);
//         showHome();
//     }

//     private void showHome() {
//         center.removeAll();

//         JPanel accueilPanel = new JPanel();
//         accueilPanel.setLayout(new BoxLayout(accueilPanel, BoxLayout.Y_AXIS));
//         accueilPanel.setBackground(Color.WHITE);
//         accueilPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

//         // Image
//         JLabel imageLabel = new JLabel();
//         ImageIcon imageIcon = new ImageIcon(getClass().getResource("/Image/Bus.png"));
//         Image img = imageIcon.getImage().getScaledInstance(600, 300, Image.SCALE_SMOOTH);
//         imageLabel.setIcon(new ImageIcon(img));
//         imageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

//         // Titre principal
//         JLabel titre = new JLabel("Bienvenue chez Transport Express");
//         titre.setFont(new Font("Segoe UI", Font.BOLD, 30));
//         titre.setForeground(new Color(30, 144, 255));
//         titre.setAlignmentX(Component.CENTER_ALIGNMENT);
//         titre.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));

//         // Sous-titre
//         JLabel sousTitre = new JLabel("Gérez vos réservations, trajets, horaires et bien plus !");
//         sousTitre.setFont(new Font("Segoe UI", Font.PLAIN, 20));
//         sousTitre.setAlignmentX(Component.CENTER_ALIGNMENT);
//         sousTitre.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));

//         // Description
//         JTextArea description = new JTextArea(
//             "Votre solution rapide et fiable pour la gestion des trajets, des réservations et des paiements dans le secteur du transport.\n\n"
//           + "Que vous soyez administrateur, employé ou voyageur, notre plateforme vous permet d’organiser, consulter et suivre toutes les opérations liées à vos déplacements en toute simplicité.");
//         description.setFont(new Font("Segoe UI", Font.PLAIN, 18));
//         description.setEditable(false);
//         description.setLineWrap(true);
//         description.setWrapStyleWord(true);
//         description.setOpaque(false);
//         description.setAlignmentX(Component.CENTER_ALIGNMENT);
//         description.setMaximumSize(new Dimension(800, 160));

//         // Infos
//         JLabel info1 = new JLabel("✔️ Horaires disponibles 7j/7");
//         JLabel info2 = new JLabel("🚌 Flotte de bus moderne");
//         JLabel info3 = new JLabel("📞 Service client réactif");

//         for (JLabel label : new JLabel[] { info1, info2, info3 }) {
//             label.setFont(new Font("Segoe UI", Font.PLAIN, 16));
//             label.setForeground(new Color(70, 70, 70));
//             label.setAlignmentX(Component.CENTER_ALIGNMENT);
//             label.setBorder(BorderFactory.createEmptyBorder(5, 0, 0, 0));
//         }

//         // Ajout des composants
//         accueilPanel.add(imageLabel);
//         accueilPanel.add(titre);
//         accueilPanel.add(sousTitre);
//         accueilPanel.add(description);
//         accueilPanel.add(Box.createRigidArea(new Dimension(0, 20)));
//         accueilPanel.add(info1);
//         accueilPanel.add(info2);
//         accueilPanel.add(info3);

//         center.add(accueilPanel, BorderLayout.CENTER);
//         center.revalidate();
//         center.repaint();
//     }
// }



package views.Admin;

import javax.swing.*;
import javax.swing.border.AbstractBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

public class AccueilAdminView extends JPanel {

    private final JTable table;
    private final DefaultTableModel model;
    private final JPanel center;
    
    // Couleurs du thème
    private final Color PRIMARY_COLOR = new Color(30, 144, 255);
    private final Color SECONDARY_COLOR = new Color(0, 102, 204);
    private final Color ACCENT_COLOR = new Color(102, 178, 255);
    private final Color BACKGROUND_COLOR = new Color(248, 250, 252);
    private final Color CARD_COLOR = Color.WHITE;
    private final Color TEXT_PRIMARY = new Color(51, 51, 51);
    private final Color TEXT_SECONDARY = new Color(107, 114, 128);
    private final Color SUCCESS_COLOR = new Color(16, 185, 129);

    public AccueilAdminView() {
        this.setLayout(new BorderLayout());
        this.setBackground(BACKGROUND_COLOR);

        this.table = new JTable();
        this.model = new DefaultTableModel();
        this.center = new JPanel(new BorderLayout());
        this.center.setBackground(BACKGROUND_COLOR);

        this.add(center, BorderLayout.CENTER);
        showHome();
    }

    private void showHome() {
        center.removeAll();

        // Panel principal avec scroll
        JPanel mainContainer = new JPanel(new BorderLayout());
        mainContainer.setBackground(BACKGROUND_COLOR);
        
        JScrollPane scrollPane = new JScrollPane(createWelcomePanel());
        scrollPane.setBorder(null);
        scrollPane.setBackground(BACKGROUND_COLOR);
        scrollPane.getViewport().setBackground(BACKGROUND_COLOR);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        
        // Style moderne pour la scrollbar
        scrollPane.getVerticalScrollBar().setUI(new ModernScrollBarUI());
        
        mainContainer.add(scrollPane, BorderLayout.CENTER);
        center.add(mainContainer, BorderLayout.CENTER);
        
        center.revalidate();
        center.repaint();
    }

    private JPanel createWelcomePanel() {
        JPanel welcomePanel = new JPanel();
        welcomePanel.setLayout(new BoxLayout(welcomePanel, BoxLayout.Y_AXIS));
        welcomePanel.setBackground(BACKGROUND_COLOR);
        welcomePanel.setBorder(new EmptyBorder(40, 40, 40, 40));

        // Header avec carte
        JPanel headerCard = createHeaderCard();
        welcomePanel.add(headerCard);
        welcomePanel.add(Box.createRigidArea(new Dimension(0, 30)));

        // Section principale avec image et contenu
        JPanel mainSection = createMainSection();
        welcomePanel.add(mainSection);
        welcomePanel.add(Box.createRigidArea(new Dimension(0, 30)));

        // Section des fonctionnalités
        JPanel featuresSection = createFeaturesSection();
        welcomePanel.add(featuresSection);
        welcomePanel.add(Box.createRigidArea(new Dimension(0, 30)));

        // Section des statistiques
        JPanel statsSection = createStatsSection();
        welcomePanel.add(statsSection);

        return welcomePanel;
    }

    private JPanel createHeaderCard() {
        JPanel headerCard = new JPanel();
        headerCard.setLayout(new BoxLayout(headerCard, BoxLayout.Y_AXIS));
        headerCard.setBackground(CARD_COLOR);
        headerCard.setBorder(new RoundedBorder(20, new Color(226, 232, 240), true));

        // Titre principal avec icône
        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 20));
        titlePanel.setBackground(CARD_COLOR);

        JLabel iconLabel = new JLabel("🏠");
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 32));

        JLabel titre = new JLabel("Bienvenue chez Transport Express");
        titre.setFont(new Font("Segoe UI", Font.BOLD, 34));
        titre.setForeground(PRIMARY_COLOR);

        titlePanel.add(iconLabel);
        titlePanel.add(titre);

        // Sous-titre avec style moderne
        JLabel sousTitre = new JLabel("Gérez vos réservations, trajets, horaires et bien plus !");
        sousTitre.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        sousTitre.setForeground(TEXT_SECONDARY);
        sousTitre.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Date et heure
        JLabel dateLabel = new JLabel("Tableau de bord administrateur - " + java.time.LocalDate.now().toString());
        dateLabel.setFont(new Font("Segoe UI", Font.ITALIC, 14));
        dateLabel.setForeground(TEXT_SECONDARY);
        dateLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        headerCard.add(titlePanel);
        headerCard.add(sousTitre);
        headerCard.add(Box.createRigidArea(new Dimension(0, 10)));
        headerCard.add(dateLabel);
        headerCard.add(Box.createRigidArea(new Dimension(0, 20)));

        return headerCard;
    }

    private JPanel createMainSection() {
        JPanel mainSection = new JPanel(new BorderLayout(30, 0));
        mainSection.setBackground(BACKGROUND_COLOR);

        // Panel gauche avec image
        JPanel imagePanel = new JPanel();
        imagePanel.setBackground(CARD_COLOR);
        imagePanel.setBorder(new RoundedBorder(15, new Color(226, 232, 240), true));
        imagePanel.setLayout(new BorderLayout());

        JLabel imageLabel = new JLabel();
        try {
            ImageIcon imageIcon = new ImageIcon(getClass().getResource("/Image/Bus.png"));
            Image img = imageIcon.getImage().getScaledInstance(500, 250, Image.SCALE_SMOOTH);
            imageLabel.setIcon(new ImageIcon(img));
        } catch (Exception e) {
            imageLabel.setText("🚌 Image du bus");
            imageLabel.setFont(new Font("Segoe UI", Font.PLAIN, 48));
            imageLabel.setForeground(PRIMARY_COLOR);
        }
        imageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        imagePanel.add(imageLabel, BorderLayout.CENTER);

        // Panel droit avec description
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(CARD_COLOR);
        contentPanel.setBorder(new RoundedBorder(15, new Color(226, 232, 240), true));
        contentPanel.setBorder(BorderFactory.createCompoundBorder(
            new RoundedBorder(15, new Color(226, 232, 240), true),
            new EmptyBorder(30, 25, 30, 25)
        ));

        JLabel descTitle = new JLabel("À propos de notre plateforme");
        descTitle.setFont(new Font("Segoe UI", Font.BOLD, 22));
        descTitle.setForeground(TEXT_PRIMARY);
        descTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        JTextArea description = new JTextArea(
            "Votre solution rapide et fiable pour la gestion des trajets, des réservations et des paiements dans le secteur du transport.\n\n"
            + "Que vous soyez administrateur, employé ou voyageur, notre plateforme vous permet d'organiser, consulter et suivre toutes les opérations liées à vos déplacements en toute simplicité.");
        description.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        description.setForeground(TEXT_SECONDARY);
        description.setEditable(false);
        description.setLineWrap(true);
        description.setWrapStyleWord(true);
        description.setOpaque(false);
        description.setAlignmentX(Component.LEFT_ALIGNMENT);

        contentPanel.add(descTitle);
        contentPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        contentPanel.add(description);

        mainSection.add(imagePanel, BorderLayout.WEST);
        mainSection.add(contentPanel, BorderLayout.CENTER);

        return mainSection;
    }

    private JPanel createFeaturesSection() {
        JPanel featuresSection = new JPanel();
        featuresSection.setLayout(new BoxLayout(featuresSection, BoxLayout.Y_AXIS));
        featuresSection.setBackground(BACKGROUND_COLOR);

        // Titre de section
        JLabel sectionTitle = new JLabel("Nos Services");
        sectionTitle.setFont(new Font("Segoe UI", Font.BOLD, 24));
        sectionTitle.setForeground(TEXT_PRIMARY);
        sectionTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Grid des fonctionnalités
        JPanel featuresGrid = new JPanel(new GridLayout(1, 3, 20, 0));
        featuresGrid.setBackground(BACKGROUND_COLOR);

        String[][] features = {
            {"⏰", "Horaires disponibles 7j/7", "Consultez les horaires en temps réel"},
            {"🚌", "Flotte de bus moderne", "Véhicules récents et confortables"},
            {"📞", "Service client réactif", "Support disponible 24h/24"}
        };

        for (String[] feature : features) {
            JPanel featureCard = createFeatureCard(feature[0], feature[1], feature[2]);
            featuresGrid.add(featureCard);
        }

        featuresSection.add(sectionTitle);
        featuresSection.add(Box.createRigidArea(new Dimension(0, 20)));
        featuresSection.add(featuresGrid);

        return featuresSection;
    }

    private JPanel createFeatureCard(String icon, String title, String description) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(CARD_COLOR);
        card.setBorder(BorderFactory.createCompoundBorder(
            new RoundedBorder(15, new Color(226, 232, 240), true),
            new EmptyBorder(25, 20, 25, 20)
        ));

        // Animation hover
        card.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                card.setBackground(new Color(249, 250, 251));
                card.setBorder(BorderFactory.createCompoundBorder(
                    new RoundedBorder(15, ACCENT_COLOR, true),
                    new EmptyBorder(25, 20, 25, 20)
                ));
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                card.setBackground(CARD_COLOR);
                card.setBorder(BorderFactory.createCompoundBorder(
                    new RoundedBorder(15, new Color(226, 232, 240), true),
                    new EmptyBorder(25, 20, 25, 20)
                ));
            }
        });

        JLabel iconLabel = new JLabel(icon);
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 40));
        iconLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        titleLabel.setForeground(TEXT_PRIMARY);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel descLabel = new JLabel("<html><center>" + description + "</center></html>");
        descLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        descLabel.setForeground(TEXT_SECONDARY);
        descLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(iconLabel);
        card.add(Box.createRigidArea(new Dimension(0, 15)));
        card.add(titleLabel);
        card.add(Box.createRigidArea(new Dimension(0, 10)));
        card.add(descLabel);

        return card;
    }

    private JPanel createStatsSection() {
        JPanel statsSection = new JPanel();
        statsSection.setLayout(new BoxLayout(statsSection, BoxLayout.Y_AXIS));
        statsSection.setBackground(BACKGROUND_COLOR);

        JLabel statsTitle = new JLabel("Statistiques Rapides");
        statsTitle.setFont(new Font("Segoe UI", Font.BOLD, 24));
        statsTitle.setForeground(TEXT_PRIMARY);
        statsTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel statsGrid = new JPanel(new GridLayout(1, 4, 15, 0));
        statsGrid.setBackground(BACKGROUND_COLOR);

        String[][] stats = {
            {"🎫", "1,250", "Réservations actives"},
            {"🚌", "45", "Bus en service"},
            {"👥", "850", "Clients satisfaits"},
            {"📍", "28", "Destinations"}
        };

        for (String[] stat : stats) {
            JPanel statCard = createStatCard(stat[0], stat[1], stat[2]);
            statsGrid.add(statCard);
        }

        statsSection.add(statsTitle);
        statsSection.add(Box.createRigidArea(new Dimension(0, 20)));
        statsSection.add(statsGrid);

        return statsSection;
    }

    private JPanel createStatCard(String icon, String number, String label) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(CARD_COLOR);
        card.setBorder(BorderFactory.createCompoundBorder(
            new RoundedBorder(12, SUCCESS_COLOR, true),
            new EmptyBorder(20, 15, 20, 15)
        ));

        JLabel iconLabel = new JLabel(icon);
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 28));
        iconLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel numberLabel = new JLabel(number);
        numberLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        numberLabel.setForeground(SUCCESS_COLOR);
        numberLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel labelLabel = new JLabel(label);
        labelLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        labelLabel.setForeground(TEXT_SECONDARY);
        labelLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(iconLabel);
        card.add(Box.createRigidArea(new Dimension(0, 8)));
        card.add(numberLabel);
        card.add(Box.createRigidArea(new Dimension(0, 5)));
        card.add(labelLabel);

        return card;
    }

    // Classe pour bordures arrondies avec ombre
    private static class RoundedBorder extends AbstractBorder {
        private final int radius;
        private final Color borderColor;
        private final boolean withShadow;

        public RoundedBorder(int radius, Color borderColor, boolean withShadow) {
            this.radius = radius;
            this.borderColor = borderColor;
            this.withShadow = withShadow;
        }

        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            if (withShadow) {
                // Ombre
                g2.setColor(new Color(0, 0, 0, 20));
                g2.fillRoundRect(x + 2, y + 2, width - 4, height - 4, radius, radius);
            }

            // Bordure
            g2.setColor(borderColor);
            g2.setStroke(new BasicStroke(1.5f));
            g2.drawRoundRect(x, y, width - 1, height - 1, radius, radius);
            g2.dispose();
        }

        @Override
        public Insets getBorderInsets(Component c) {
            return new Insets(10, 15, 10, 15);
        }
    }

    // ScrollBar moderne
    private static class ModernScrollBarUI extends javax.swing.plaf.basic.BasicScrollBarUI {
        @Override
        protected void configureScrollBarColors() {
            this.thumbColor = new Color(200, 200, 200);
            this.thumbDarkShadowColor = new Color(150, 150, 150);
            this.thumbHighlightColor = new Color(220, 220, 220);
            this.thumbLightShadowColor = new Color(180, 180, 180);
            this.trackColor = new Color(240, 240, 240);
        }

        @Override
        protected JButton createDecreaseButton(int orientation) {
            return createZeroButton();
        }

        @Override
        protected JButton createIncreaseButton(int orientation) {
            return createZeroButton();
        }

        private JButton createZeroButton() {
            JButton button = new JButton();
            button.setPreferredSize(new Dimension(0, 0));
            button.setMinimumSize(new Dimension(0, 0));
            button.setMaximumSize(new Dimension(0, 0));
            return button;
        }
    }
}
