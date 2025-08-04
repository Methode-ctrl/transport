// package views;

// import javax.swing.*;
// import java.awt.*;
// import java.net.URL;

// public class LoginView extends JFrame {
//     public JTextField txtUsername;
//     public JPasswordField txtPassword;
//     public JComboBox<String> comboRole;
//     public JButton btnLogin;

//     public LoginView() {
//         setTitle("Système de Gestion de Transport - Connexion");
//         setSize(600, 480);
//         setDefaultCloseOperation(EXIT_ON_CLOSE);
//         setLocationRelativeTo(null);
//         setResizable(false);

//         // Look and Feel FlatLaf
//         try {
//             UIManager.setLookAndFeel("com.formdev.flatlaf.FlatLightLaf");
//         } catch (Exception e) {
//             System.out.println("FlatLaf non chargé : " + e.getMessage());
//         }

//         JPanel mainPanel = new JPanel(new BorderLayout());
//         mainPanel.setBackground(Color.WHITE);

//         // === Haut : Image + nom bus + titre Connexion ===
//         JPanel topPanel = new JPanel();
//         topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));
//         topPanel.setBackground(Color.WHITE);

//         // Image + nom du bus côte à côte
//         JPanel logoPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
//         logoPanel.setBackground(Color.WHITE);

//         // Image
//         JLabel imageLabel = new JLabel();
//         URL imageURL = getClass().getResource("/Image/Bus.png");
//         if (imageURL != null) {
//             ImageIcon imageIcon = new ImageIcon(imageURL);
//             Image img = imageIcon.getImage().getScaledInstance(200, 100, Image.SCALE_SMOOTH);
//             imageLabel.setIcon(new ImageIcon(img));
//         } else {
//             imageLabel.setText("❌ Image manquante");
//             imageLabel.setForeground(Color.RED);
//         }

//         // Nom de la compagnie
//         JLabel nomBusLabel = new JLabel("Transport Express");
//         nomBusLabel.setFont(new Font("Arial", Font.BOLD, 22));
//         nomBusLabel.setForeground(new Color(0, 51, 153));

//         logoPanel.add(imageLabel);
//         logoPanel.add(nomBusLabel);

//         // Titre
//         JLabel lblTitle = new JLabel(" Connexion", SwingConstants.CENTER);
//         lblTitle.setFont(new Font("Arial", Font.BOLD, 28));
//         lblTitle.setForeground(new Color(0, 102, 204));
//         lblTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
//         lblTitle.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));

//         topPanel.add(logoPanel);
//         topPanel.add(lblTitle);

//         mainPanel.add(topPanel, BorderLayout.NORTH);

//         // === Centre : Formulaire ===
//         JPanel formPanel = new JPanel(new GridLayout(3, 2, 12, 12));
//         formPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 10, 50));
//         formPanel.setBackground(Color.WHITE);

//         formPanel.add(createStyledLabel("Nom d'utilisateur :"));
//         txtUsername = new JTextField();
//         formPanel.add(txtUsername);

//         formPanel.add(createStyledLabel("Mot de passe :"));
//         txtPassword = new JPasswordField();
//         formPanel.add(txtPassword);

//         formPanel.add(createStyledLabel("Rôle :"));
//         comboRole = new JComboBox<>(new String[] { "Admin", "Employe" });
//         formPanel.add(comboRole);

//         mainPanel.add(formPanel, BorderLayout.CENTER);

//         // === Bas : Bouton ===
//         btnLogin = new JButton(" Se connecter");
//         btnLogin.setBackground(new Color(0, 102, 204));
//         btnLogin.setForeground(Color.WHITE);
//         btnLogin.setFont(new Font("Arial", Font.BOLD, 16));

//         JPanel btnPanel = new JPanel();
//         btnPanel.setBackground(Color.WHITE);
//         btnPanel.add(btnLogin);

//         mainPanel.add(btnPanel, BorderLayout.SOUTH);

//         // === Finalisation ===
//         setContentPane(mainPanel);
//         SwingUtilities.invokeLater(() -> txtUsername.requestFocusInWindow());
//         setVisible(true);
//     }

//     private JLabel createStyledLabel(String text) {
//         JLabel label = new JLabel(text, SwingConstants.RIGHT);
//         label.setFont(new Font("Arial", Font.PLAIN, 16));
//         return label;
//     }
// }

package views;

import javax.swing.*;
import javax.swing.border.AbstractBorder;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.RoundRectangle2D;

public class LoginView extends JFrame {
    public JTextField txtUsername;
    public JPasswordField txtPassword;
    public JComboBox<String> comboRole;
    public JButton btnLogin;
    
    // Couleurs personnalisées
    private final Color PRIMARY_COLOR = new Color(0, 102, 204);
    private final Color SECONDARY_COLOR = new Color(0, 51, 153);
    private final Color ACCENT_COLOR = new Color(102, 178, 255);
    private final Color BACKGROUND_COLOR = new Color(245, 248, 251);
    private final Color WHITE = Color.WHITE;
    private final Color LIGHT_GRAY = new Color(240, 240, 240);
    private final Color TEXT_COLOR = new Color(51, 51, 51);

    public LoginView() {
        initializeFrame();
        setupLookAndFeel();
        createComponents();
        setupLayout();
        addEventListeners();
        finalizeFrame();
    }

    private void initializeFrame() {
        setTitle("Système de Gestion de Transport - Connexion");
        setSize(650, 520);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        
        // Coins arrondis pour la fenêtre (Java 11+)
        try {
            setShape(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 20, 20));
        } catch (Exception e) {
            // Ignore si non supporté
        }
    }

    private void setupLookAndFeel() {
        try {
            UIManager.setLookAndFeel("com.formdev.flatlaf.FlatLightLaf");
            
            // Personnalisation FlatLaf
            UIManager.put("Button.arc", 12);
            UIManager.put("Component.arc", 8);
            UIManager.put("TextComponent.arc", 8);
            UIManager.put("Button.focusedBackground", ACCENT_COLOR);
            
        } catch (Exception e) {
            System.out.println("FlatLaf non chargé : " + e.getMessage());
            try {
                UIManager.setLookAndFeel(UIManager.getLookAndFeel());
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }

    private void createComponents() {
        // Champs de saisie avec style moderne
        txtUsername = createStyledTextField("Entrez votre nom d'utilisateur");
        txtPassword = createStyledPasswordField("Entrez votre mot de passe");
        
        // ComboBox stylée
        comboRole = new JComboBox<>(new String[]{"Admin", "Employe"});
        styleComboBox(comboRole);
        
        // Bouton de connexion moderne
        btnLogin = createStyledButton("Se Connecter");
    }

    private JTextField createStyledTextField(String placeholder) {
        JTextField field = new JTextField() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Fond avec coins arrondis
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                
                super.paintComponent(g);
                g2.dispose();
            }
        };
        
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setBorder(new RoundedBorder(12, LIGHT_GRAY));
        field.setBackground(WHITE);
        field.setForeground(TEXT_COLOR);
        field.setPreferredSize(new Dimension(0, 45));
        
        // Placeholder
        addPlaceholder(field, placeholder);
        
        return field;
    }

    private JPasswordField createStyledPasswordField(String placeholder) {
        JPasswordField field = new JPasswordField() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                
                super.paintComponent(g);
                g2.dispose();
            }
        };
        
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setBorder(new RoundedBorder(12, LIGHT_GRAY));
        field.setBackground(WHITE);
        field.setForeground(TEXT_COLOR);
        field.setPreferredSize(new Dimension(0, 45));
        
        // Placeholder pour password
        addPlaceholder(field, placeholder);
        
        return field;
    }

    private void styleComboBox(JComboBox<String> combo) {
        combo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        combo.setBackground(WHITE);
        combo.setForeground(TEXT_COLOR);
        combo.setBorder(new RoundedBorder(12, LIGHT_GRAY));
        combo.setPreferredSize(new Dimension(0, 45));
        
        // Style du renderer
        combo.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value,
                    int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                
                if (isSelected) {
                    setBackground(ACCENT_COLOR);
                    setForeground(WHITE);
                } else {
                    setBackground(WHITE);
                    setForeground(TEXT_COLOR);
                }
                
                setBorder(new EmptyBorder(8, 12, 8, 12));
                return this;
            }
        });
    }

    private JButton createStyledButton(String text) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Gradient background
                GradientPaint gradient = new GradientPaint(
                    0, 0, PRIMARY_COLOR,
                    0, getHeight(), SECONDARY_COLOR
                );
                g2.setPaint(gradient);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
                
                // Texte
                g2.setColor(WHITE);
                g2.setFont(getFont());
                FontMetrics fm = g2.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(getText())) / 2;
                int y = (getHeight() + fm.getAscent()) / 2 - 2;
                g2.drawString(getText(), x, y);
                
                g2.dispose();
            }
        };
        
        button.setFont(new Font("Segoe UI", Font.BOLD, 16));
        button.setPreferredSize(new Dimension(200, 50));
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        return button;
    }

    private void setupLayout() {
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BACKGROUND_COLOR);
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        // === Header Panel ===
        JPanel headerPanel = createHeaderPanel();
        
        // === Form Panel ===
        JPanel formPanel = createFormPanel();
        
        // === Button Panel ===
        JPanel buttonPanel = createButtonPanel();

        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(formPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        setContentPane(mainPanel);
    }

    private JPanel createHeaderPanel() {
        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));
        headerPanel.setBackground(BACKGROUND_COLOR);
        headerPanel.setBorder(new EmptyBorder(10, 0, 30, 0));

        // Logo Panel
        JPanel logoPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        logoPanel.setBackground(BACKGROUND_COLOR);

        // Icône de bus moderne
        JLabel iconLabel = new JLabel("🚌");
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 48));
        
        // Nom de la compagnie
        JLabel companyLabel = new JLabel("Transport Express");
        companyLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        companyLabel.setForeground(SECONDARY_COLOR);

        logoPanel.add(iconLabel);
        logoPanel.add(companyLabel);

        // Titre de connexion
        JLabel titleLabel = new JLabel("Connexion", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(PRIMARY_COLOR);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        titleLabel.setBorder(new EmptyBorder(15, 0, 0, 0));

        headerPanel.add(logoPanel);
        headerPanel.add(titleLabel);

        return headerPanel;
    }

    private JPanel createFormPanel() {
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(BACKGROUND_COLOR);
        formPanel.setBorder(new EmptyBorder(20, 40, 20, 40));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 5, 10, 5);
        gbc.anchor = GridBagConstraints.WEST;

        // Username
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(createStyledLabel("Nom d'utilisateur :"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        formPanel.add(txtUsername, gbc);

        // Password
        gbc.gridx = 0; gbc.gridy = 1; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        formPanel.add(createStyledLabel("Mot de passe :"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        formPanel.add(txtPassword, gbc);

        // Role
        gbc.gridx = 0; gbc.gridy = 2; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        formPanel.add(createStyledLabel("Rôle :"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        formPanel.add(comboRole, gbc);

        return formPanel;
    }

    private JPanel createButtonPanel() {
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.setBackground(BACKGROUND_COLOR);
        buttonPanel.setBorder(new EmptyBorder(20, 0, 10, 0));
        buttonPanel.add(btnLogin);
        
        return buttonPanel;
    }

    private JLabel createStyledLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 14));
        label.setForeground(TEXT_COLOR);
        return label;
    }

    private void addEventListeners() {
        // Effets de focus pour les champs
        addFocusEffects(txtUsername);
        addFocusEffects(txtPassword);
        
        // Effet hover pour le bouton
        btnLogin.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btnLogin.setBackground(ACCENT_COLOR);
                btnLogin.repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                btnLogin.setBackground(PRIMARY_COLOR);
                btnLogin.repaint();
            }
        });
    }

    private void addFocusEffects(JComponent component) {
        component.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                component.setBorder(new RoundedBorder(12, PRIMARY_COLOR));
            }

            @Override
            public void focusLost(FocusEvent e) {
                component.setBorder(new RoundedBorder(12, LIGHT_GRAY));
            }
        });
    }

    private void addPlaceholder(JTextField field, String placeholder) {
        field.setText(placeholder);
        field.setForeground(Color.GRAY);
        
        field.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (field.getText().equals(placeholder)) {
                    field.setText("");
                    field.setForeground(TEXT_COLOR);
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (field.getText().isEmpty()) {
                    field.setText(placeholder);
                    field.setForeground(Color.GRAY);
                }
            }
        });
    }

    private void finalizeFrame() {
        SwingUtilities.invokeLater(() -> {
            txtUsername.requestFocusInWindow();
            if (txtUsername.getText().equals("Entrez votre nom d'utilisateur")) {
                txtUsername.selectAll();
            }
        });
        setVisible(true);
    }

    // Classe pour bordures arrondies
    private static class RoundedBorder extends AbstractBorder {
        private final int radius;
        private final Color color;

        public RoundedBorder(int radius, Color color) {
            this.radius = radius;
            this.color = color;
        }

        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(color);
            g2.setStroke(new BasicStroke(2));
            g2.drawRoundRect(x + 1, y + 1, width - 2, height - 2, radius, radius);
            g2.dispose();
        }

        @Override
        public Insets getBorderInsets(Component c) {
            return new Insets(8, 12, 8, 12);
        }
    }

}