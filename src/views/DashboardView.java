// package views;

// import dao.*;
// import model.*;
// import views.Admin.*;
// import views.Employe.IncidentEmployeView;
// import views.Employe.PaiementEmployeView;
// import views.Employe.TrajetEmployeView;
// import controller.TrajetController;
// import controller.Admin.*;
// import controller.Employe.IncidentEmployeController;
// import controller.Employe.ReservationEmployeController;

// import javax.swing.*;
// import javax.swing.border.EmptyBorder;
// import java.awt.*;
// import java.awt.event.MouseAdapter;
// import java.awt.event.MouseEvent;
// import java.sql.SQLException;
// import java.util.List;
// import java.util.ArrayList;

// public class DashboardView extends JFrame {

//     // ========== CONSTANTES DE DESIGN ==========
//     private static final Color PRIMARY_COLOR = new Color(45, 52, 73);
//     private static final Color SECONDARY_COLOR = new Color(34, 40, 49);
//     private static final Color ACCENT_COLOR = new Color(76, 175, 80);
//     private static final Color DANGER_COLOR = new Color(244, 67, 54);
//     private static final Color WARNING_COLOR = new Color(255, 152, 0);
//     private static final Color TEXT_WHITE = Color.WHITE;
//     private static final Color BACKGROUND_LIGHT = new Color(248, 249, 250);
//     private static final Color HOVER_COLOR = new Color(63, 81, 181);
    
//     private static final Font TITLE_FONT = new Font("Segoe UI", Font.BOLD, 16);
//     private static final Font BUTTON_FONT = new Font("Segoe UI", Font.PLAIN, 14);
//     private static final Font USER_FONT = new Font("Segoe UI", Font.BOLD, 15);

//     // ========== COMPOSANTS INTERFACE ==========
//     private JPanel sidebar;
//     private JPanel contentPanel;
//     private JLabel lblUser;
//     private JButton btnDeconnexion;
//     private JButton btnQuitter;

//     // ========== DONNÉES ==========
//     private final Utilisateur utilisateur;

//     // ========== DAOs ==========
//     private BrancheDAO brancheDAO;
//     private TicketDAO ticketDAO;
//     private IncidentDAO incidentDAO;

//     // ========== CONTROLLERS ==========
//     private BrancheAdminController brancheController;
//     private TicketAdminController ticketController;
//     private IncidentEmployeController incidentController;

//     // ========== CONSTRUCTEUR ==========
//     public DashboardView(Utilisateur utilisateur) throws SQLException {
//         this.utilisateur = utilisateur;
        
//         // Initialiser les DAOs
//         initializeDAOs();
        
//         // Initialiser les Controllers
//         initializeControllers();
        
//         // Configuration de la fenêtre principale
//         setupMainFrame();
        
//         // Créer l'interface utilisateur
//         createUserInterface();
        
//         // Configurer les événements
//         setupEventHandlers();
        
//         // Afficher la fenêtre
//         setVisible(true);
//     }

//     // ========== MÉTHODES D'INITIALISATION ==========
    
//     private void initializeDAOs() throws SQLException {
//         this.brancheDAO = new BrancheDAO();
//         this.ticketDAO = new TicketDAO();
//         this.incidentDAO = new IncidentDAO();
//     }

//     private void initializeControllers() {
//         try {
//             this.brancheController = new BrancheAdminController();
//             this.ticketController = new TicketAdminController();  
//             this.incidentController = new IncidentEmployeController();
//         } catch (Exception e) {
//             System.out.println("⚠️ Controllers non disponibles: " + e.getMessage());
//         }
//     }

//     private void setupMainFrame() {
//         setTitle("🚌 Système de Gestion Transport - " + utilisateur.getRole().toUpperCase());
//         setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//         setSize(1200, 800);
//         setLocationRelativeTo(null);
//         setLayout(new BorderLayout());
        
//         // Icône de l'application (optionnel)
//         try {
//             setIconImage(new ImageIcon(getClass().getResource("/icons/bus.png")).getImage());
//         } catch (Exception e) {
//             // Ignorer si l'icône n'existe pas
//         }
//     }

//     private void createUserInterface() {
//         // Créer la sidebar
//         createSidebar();
        
//         // Créer le panel de contenu
//         createContentPanel();
        
//         // Créer le panel supérieur
//         createTopPanel();
        
//         // Assembler l'interface
//         add(sidebar, BorderLayout.WEST);
//         add(contentPanel, BorderLayout.CENTER);
//     }

//     // ========== CRÉATION DE LA SIDEBAR ==========
    
//     private void createSidebar() {
//         sidebar = new JPanel();
//         sidebar.setLayout(new BorderLayout());
//         sidebar.setBackground(PRIMARY_COLOR);
//         sidebar.setPreferredSize(new Dimension(250, getHeight()));
//         sidebar.setBorder(new EmptyBorder(20, 0, 20, 0));

//         // Panel pour l'utilisateur
//         JPanel userPanel = createUserPanel();
        
//         // Panel pour les boutons
//         JPanel buttonsPanel = createButtonsPanel();
        
//         // Panel pour les actions (déconnexion, quitter)
//         JPanel actionsPanel = createActionsPanel();

//         sidebar.add(userPanel, BorderLayout.NORTH);
//         sidebar.add(buttonsPanel, BorderLayout.CENTER);
//         sidebar.add(actionsPanel, BorderLayout.SOUTH);
//     }

//     private JPanel createUserPanel() {
//         JPanel userPanel = new JPanel(new BorderLayout());
//         userPanel.setBackground(PRIMARY_COLOR);
//         userPanel.setBorder(new EmptyBorder(0, 20, 30, 20));

//         // Avatar utilisateur
//         JLabel avatarLabel = new JLabel("👤", SwingConstants.CENTER);
//         avatarLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 40));
//         avatarLabel.setOpaque(true);
//         avatarLabel.setBackground(SECONDARY_COLOR);
//         avatarLabel.setPreferredSize(new Dimension(60, 60));
//         avatarLabel.setBorder(BorderFactory.createCompoundBorder(
//             BorderFactory.createLineBorder(ACCENT_COLOR, 2),
//             new EmptyBorder(5, 5, 5, 5)
//         ));

//         // Informations utilisateur
//         lblUser = new JLabel("<html><div style='text-align: center;'>" +
//                            "<b>" + utilisateur.getUsername() + "</b><br>" +
//                            "<small style='color: #B0BEC5;'>" + utilisateur.getRole().toUpperCase() + "</small>" +
//                            "</div></html>", SwingConstants.CENTER);
//         lblUser.setForeground(TEXT_WHITE);
//         lblUser.setFont(USER_FONT);

//         userPanel.add(avatarLabel, BorderLayout.NORTH);
//         userPanel.add(Box.createVerticalStrut(15), BorderLayout.CENTER);
//         userPanel.add(lblUser, BorderLayout.SOUTH);

//         return userPanel;
//     }

//     private JPanel createButtonsPanel() {
//         JPanel buttonsPanel = new JPanel();
//         buttonsPanel.setLayout(new BoxLayout(buttonsPanel, BoxLayout.Y_AXIS));
//         buttonsPanel.setBackground(PRIMARY_COLOR);
//         buttonsPanel.setBorder(new EmptyBorder(0, 15, 0, 15));

//         // Ajouter les boutons selon le rôle
//         if (utilisateur.getRole().equalsIgnoreCase("admin")) {
//             addAdminButtons(buttonsPanel);
//         } else if (utilisateur.getRole().equalsIgnoreCase("employe")) {
//             addEmployeButtons(buttonsPanel);
//         }

//         return buttonsPanel;
//     }

//     private void addAdminButtons(JPanel panel) {
//         panel.add(createMenuButton("🏠", "Accueil", ACCENT_COLOR));
//         panel.add(Box.createVerticalStrut(5));
//         panel.add(createMenuButton("🏢", "Agences", PRIMARY_COLOR));
//         panel.add(Box.createVerticalStrut(5));
//         panel.add(createMenuButton("🏬", "Branches", PRIMARY_COLOR));
//         panel.add(Box.createVerticalStrut(5));
//         panel.add(createMenuButton("👷", "Employés", PRIMARY_COLOR));
//         panel.add(Box.createVerticalStrut(5));
//         panel.add(createMenuButton("👥", "Voyageurs", PRIMARY_COLOR));
//         panel.add(Box.createVerticalStrut(5));
//         panel.add(createMenuButton("📝", "Réservations", PRIMARY_COLOR));
//         panel.add(Box.createVerticalStrut(5));
//         panel.add(createMenuButton("🎫", "Tickets", PRIMARY_COLOR));
//         panel.add(Box.createVerticalStrut(5));
//         panel.add(createMenuButton("🚌", "Bus", PRIMARY_COLOR));
//         panel.add(Box.createVerticalStrut(5));
//         panel.add(createMenuButton("🗺️", "Trajets", PRIMARY_COLOR));
//         panel.add(Box.createVerticalStrut(5));
//         panel.add(createMenuButton("💳", "Paiements", PRIMARY_COLOR));
//         panel.add(Box.createVerticalStrut(5));
//         panel.add(createMenuButton("⚠️", "Incidents", PRIMARY_COLOR));
//         panel.add(Box.createVerticalStrut(5));
//         panel.add(createMenuButton("⏰", "Horaires", PRIMARY_COLOR));
//     }

//     private void addEmployeButtons(JPanel panel) {
//         panel.add(createMenuButton("🏠", "Accueil", ACCENT_COLOR));
//         panel.add(Box.createVerticalStrut(5));
//         panel.add(createMenuButton("👥", "Voyageurs", PRIMARY_COLOR));
//         panel.add(Box.createVerticalStrut(5));
//         panel.add(createMenuButton("📝", "Réservations", PRIMARY_COLOR));
//         panel.add(Box.createVerticalStrut(5));
//         panel.add(createMenuButton("🎫", "Tickets", PRIMARY_COLOR));
//         panel.add(Box.createVerticalStrut(5));
//         panel.add(createMenuButton("🗺️", "Trajets", PRIMARY_COLOR));
//         panel.add(Box.createVerticalStrut(5));
//         panel.add(createMenuButton("💳", "Paiements", PRIMARY_COLOR));
//         panel.add(Box.createVerticalStrut(5));
//         panel.add(createMenuButton("⏰", "Horaires", PRIMARY_COLOR));
//         panel.add(Box.createVerticalStrut(5));
//         panel.add(createMenuButton("⚠️", "Incidents", PRIMARY_COLOR));
//     }

//     private JButton createMenuButton(String icon, String text, Color defaultColor) {
//         JButton button = new JButton();
//         button.setLayout(new BorderLayout());
//         button.setBackground(defaultColor);
//         button.setForeground(TEXT_WHITE);
//         button.setFont(BUTTON_FONT);
//         button.setFocusPainted(false);
//         button.setBorder(new EmptyBorder(12, 15, 12, 15));
//         button.setCursor(new Cursor(Cursor.HAND_CURSOR));

//         // Icône
//         JLabel iconLabel = new JLabel(icon, SwingConstants.CENTER);
//         iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 18));
//         iconLabel.setPreferredSize(new Dimension(30, 20));

//         // Texte
//         JLabel textLabel = new JLabel(text);
//         textLabel.setFont(BUTTON_FONT);
//         textLabel.setForeground(TEXT_WHITE);

//         button.add(iconLabel, BorderLayout.WEST);
//         button.add(textLabel, BorderLayout.CENTER);

//         // Effet hover
//         button.addMouseListener(new MouseAdapter() {
//             @Override
//             public void mouseEntered(MouseEvent e) {
//                 button.setBackground(HOVER_COLOR);
//                 button.repaint();
//             }

//             @Override
//             public void mouseExited(MouseEvent e) {
//                 button.setBackground(defaultColor);
//                 button.repaint();
//             }
//         });

//         return button;
//     }

//     private JPanel createActionsPanel() {
//         JPanel actionsPanel = new JPanel(new GridLayout(2, 1, 0, 10));
//         actionsPanel.setBackground(PRIMARY_COLOR);
//         actionsPanel.setBorder(new EmptyBorder(20, 15, 0, 15));

//         // Bouton Quitter
//         btnQuitter = createActionButton("🚪", "Quitter", WARNING_COLOR);
        
//         // Bouton Déconnexion
//         btnDeconnexion = createActionButton("🔓", "Déconnexion", DANGER_COLOR);

//         actionsPanel.add(btnQuitter);
//         actionsPanel.add(btnDeconnexion);

//         return actionsPanel;
//     }

//     private JButton createActionButton(String icon, String text, Color backgroundColor) {
//         JButton button = new JButton();
//         button.setLayout(new BorderLayout());
//         button.setBackground(backgroundColor);
//         button.setForeground(TEXT_WHITE);
//         button.setFont(BUTTON_FONT);
//         button.setFocusPainted(false);
//         button.setBorder(new EmptyBorder(10, 15, 10, 15));
//         button.setCursor(new Cursor(Cursor.HAND_CURSOR));

//         // Icône
//         JLabel iconLabel = new JLabel(icon, SwingConstants.CENTER);
//         iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 16));
//         iconLabel.setPreferredSize(new Dimension(25, 20));

//         // Texte
//         JLabel textLabel = new JLabel(text, SwingConstants.CENTER);
//         textLabel.setFont(BUTTON_FONT);
//         textLabel.setForeground(TEXT_WHITE);

//         button.add(iconLabel, BorderLayout.WEST);
//         button.add(textLabel, BorderLayout.CENTER);

//         // Effet hover
//         Color originalColor = backgroundColor;
//         button.addMouseListener(new MouseAdapter() {
//             @Override
//             public void mouseEntered(MouseEvent e) {
//                 button.setBackground(originalColor.darker());
//                 button.repaint();
//             }

//             @Override
//             public void mouseExited(MouseEvent e) {
//                 button.setBackground(originalColor);
//                 button.repaint();
//             }
//         });

//         return button;
//     }

//     // ========== CRÉATION DU CONTENU ==========
    
//     private void createContentPanel() {
//         contentPanel = new JPanel(new BorderLayout());
//         contentPanel.setBackground(BACKGROUND_LIGHT);
//         contentPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
//         // Panel de bienvenue par défaut
//         showWelcomePanel();
//     }

//     private void createTopPanel() {
//         JPanel topPanel = new JPanel(new BorderLayout());
//         topPanel.setBackground(SECONDARY_COLOR);
//         topPanel.setPreferredSize(new Dimension(getWidth(), 60));
//         topPanel.setBorder(new EmptyBorder(15, 20, 15, 20));

//         // Titre de la section
//         JLabel titleLabel = new JLabel("Tableau de Bord", SwingConstants.LEFT);
//         titleLabel.setFont(TITLE_FONT);
//         titleLabel.setForeground(TEXT_WHITE);

//         // Informations système
//         JLabel infoLabel = new JLabel("Système actif • " + java.time.LocalDateTime.now().format(
//             java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")), SwingConstants.RIGHT);
//         infoLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
//         infoLabel.setForeground(new Color(176, 190, 197));

//         topPanel.add(titleLabel, BorderLayout.WEST);
//         topPanel.add(infoLabel, BorderLayout.EAST);

//         add(topPanel, BorderLayout.NORTH);
//     }

//     private void showWelcomePanel() {
//         JPanel welcomePanel = new JPanel(new BorderLayout());
//         welcomePanel.setBackground(BACKGROUND_LIGHT);

//         // Titre de bienvenue
//         JLabel welcomeTitle = new JLabel("🚌 Bienvenue dans le Système de Gestion", SwingConstants.CENTER);
//         welcomeTitle.setFont(new Font("Segoe UI", Font.BOLD, 24));
//         welcomeTitle.setForeground(PRIMARY_COLOR);
//         welcomeTitle.setBorder(new EmptyBorder(50, 0, 30, 0));

//         // Message personnalisé
//         String message = "<html><div style='text-align: center; font-family: Segoe UI;'>" +
//                         "<h2 style='color: #2D3449;'>Bonjour " + utilisateur.getUsername() + " !</h2>" +
//                         "<p style='color: #607D8B; font-size: 16px;'>Vous êtes connecté en tant que <b>" + 
//                         utilisateur.getRole().toUpperCase() + "</b></p>" +
//                         "<p style='color: #90A4AE; font-size: 14px;'>Utilisez le menu à gauche pour naviguer dans l'application.</p>" +
//                         "</div></html>";

//         JLabel welcomeMessage = new JLabel(message, SwingConstants.CENTER);
//         welcomeMessage.setBorder(new EmptyBorder(0, 50, 100, 50));

//         welcomePanel.add(welcomeTitle, BorderLayout.NORTH);
//         welcomePanel.add(welcomeMessage, BorderLayout.CENTER);

//         setCenter(welcomePanel);
//     }

//     // ========== GESTIONNAIRES D'ÉVÉNEMENTS ==========
    
//     private void setupEventHandlers() {
//         // Récupérer tous les boutons du menu
//         Component[] components = getAllComponents(sidebar);
        
//         for (Component comp : components) {
//             if (comp instanceof JButton) {
//                 JButton btn = (JButton) comp;
//                 String buttonText = getButtonText(btn);
                
//                 switch (buttonText) {
//                     case "Accueil":
//                         btn.addActionListener(e -> handleAccueil());
//                         break;
//                     case "Agences":
//                         btn.addActionListener(e -> handleAgences());
//                         break;
//                     case "Branches":
//                         btn.addActionListener(e -> handleBranches());
//                         break;
//                     case "Employés":
//                         btn.addActionListener(e -> handleEmployes());
//                         break;
//                     case "Voyageurs":
//                         btn.addActionListener(e -> handleVoyageurs());
//                         break;
//                     case "Réservations":
//                         btn.addActionListener(e -> handleReservations());
//                         break;
//                     case "Tickets":
//                         btn.addActionListener(e -> handleTickets());
//                         break;
//                     case "Bus":
//                         btn.addActionListener(e -> handleBus());
//                         break;
//                     case "Trajets":
//                         btn.addActionListener(e -> handleTrajets());
//                         break;
//                     case "Paiements":
//                         btn.addActionListener(e -> handlePaiements());
//                         break;
//                     case "Incidents":
//                         btn.addActionListener(e -> handleIncidents());
//                         break;
//                     case "Horaires":
//                         btn.addActionListener(e -> handleHoraires());
//                         break;
//                 }
//             }
//         }

//         // Événements pour les boutons d'action
//         btnQuitter.addActionListener(e -> handleQuitter());
//         btnDeconnexion.addActionListener(e -> handleDeconnexion());
//     }

//     private Component[] getAllComponents(Container container) {
//         java.util.List<Component> components = new ArrayList<>();
//         for (Component comp : container.getComponents()) {
//             components.add(comp);
//             if (comp instanceof Container) {
//                 for (Component subComp : getAllComponents((Container) comp)) {
//                     components.add(subComp);
//                 }
//             }
//         }
//         return components.toArray(new Component[0]);
//     }

//     private String getButtonText(JButton button) {
//         // Récupérer le texte du bouton en parcourant ses composants
//         for (Component comp : button.getComponents()) {
//             if (comp instanceof JLabel) {
//                 JLabel label = (JLabel) comp;
//                 String text = label.getText();
//                 if (text != null && !text.matches(".*[\\p{So}\\p{Sk}].*")) { // Exclure les emojis
//                     return text;
//                 }
//             }
//         }
//         return "";
//     }

//     // ========== GESTIONNAIRES D'ACTIONS ==========
    
//     private void handleAccueil() {
//         try {
//             showPanel(new AccueilAdminView());
//         } catch (Exception ex) {
//             showErrorMessage("Erreur lors de l'ouverture de l'accueil: " + ex.getMessage());
//         }
//     }

//     private void handleAgences() {
//         try {
//             showPanel(new AgenceAdminView());
//         } catch (Exception ex) {
//             showErrorMessage("Erreur lors de l'ouverture des agences: " + ex.getMessage());
//         }
//     }

//     private void handleBranches() {
//         try {
//             List<Branche> branches = getBranchesList();
//             showPanel(new BrancheAdminView(brancheController, branches));
//         } catch (Exception ex) {
//             showErrorMessage("Erreur lors de l'ouverture des branches: " + ex.getMessage());
//         }
//     }

//     private void handleEmployes() {
//         try {
//             showPanel(new EmployeAdminView());
//         } catch (Exception ex) {
//             showErrorMessage("Erreur lors de l'ouverture des employés: " + ex.getMessage());
//         }
//     }

//     private void handleVoyageurs() {
//         try {
//             showPanel(new VoyageurAdminView());
//         } catch (Exception ex) {
//             showErrorMessage("Erreur lors de l'ouverture des voyageurs: " + ex.getMessage());
//         }
//     }

//     private void handleReservations() {
//         try {
//             if (utilisateur.getRole().equalsIgnoreCase("admin")) {
//                 ReservationAdminListView adminView = new ReservationAdminListView();
//                 showPanel(adminView);
//             } else {
//                 ReservationEmployeController reservationController = new ReservationEmployeController(this);
//                 showPanel(reservationController.getViewPanel());
//             }
//         } catch (Exception ex) {
//             showErrorMessage("Erreur lors de l'ouverture des réservations : " + ex.getMessage());
//             ex.printStackTrace();
//         }
//     }

//     private void handleTickets() {
//         try {
//             if (utilisateur.getRole().equalsIgnoreCase("admin")) {
//                 List<Ticket> tickets = getTicketsList();
//                 showPanel(new TicketAdminView(tickets));
//             } else {
//                 controller.TicketController ticketController = new controller.TicketController(this, false);
//                 showPanel(ticketController.getViewPanel());
//             }
//         } catch (Exception ex) {
//             showErrorMessage("Erreur lors de l'ouverture des tickets: " + ex.getMessage());
//         }
//     }

//     private void handleBus() {
//         try {
//             showPanel(new BusAdminView());
//         } catch (Exception ex) {
//             showErrorMessage("Erreur lors de l'ouverture des bus: " + ex.getMessage());
//         }
//     }

//     private void handleTrajets() {
//         try {
//             if (utilisateur != null && utilisateur.getRole().equalsIgnoreCase("admin")) {
//                 showPanel(new TrajetController().getView());
//             } else if (utilisateur != null && utilisateur.getRole().equalsIgnoreCase("employe")) {
//                 TrajetEmployeView view = new TrajetEmployeView();
//                 TrajetDAO dao = new TrajetDAO();
//                 view.setTrajets(dao.getAll());
//                 showPanel(view);
//             } else {
//                 showErrorMessage("Rôle non autorisé à afficher les trajets.");
//             }
//         } catch (Exception ex) {
//             showErrorMessage("Erreur lors de l'ouverture des trajets: " + ex.getMessage());
//         }
//     }

//     private void handlePaiements() {
//         try {
//             if (utilisateur.isAdmin()) {
//                 showPanel(new PaiementAdminListView());
//             } else if (utilisateur.isEmploye()) {
//                 showPanel(new PaiementEmployeView());
//             } else {
//                 showErrorMessage("Accès refusé : rôle inconnu.");
//             }
//         } catch (Exception ex) {
//             showErrorMessage("Erreur lors de l'ouverture des paiements: " + ex.getMessage());
//         }
//     }

//     private void handleIncidents() {
//         try {
//             List<Incident> incidents = getIncidentsList();
//             String role = getCurrentUserRole();

//             if ("admin".equalsIgnoreCase(role)) {
//                 showPanel(new IncidentAdminListView(incidents));
//             } else if ("employe".equalsIgnoreCase(role)) {
//                 showPanel(new IncidentEmployeView(incidentController));
//             } else {
//                 showErrorMessage("Rôle inconnu : " + role);
//             }
//         } catch (Exception ex) {
//             showErrorMessage("Erreur lors de l'ouverture des incidents : " + ex.getMessage());
//         }
//     }

//     private void handleHoraires() {
//         try {
//             showPanel(new HoraireAdminView());
//         } catch (Exception ex) {
//             showErrorMessage("Erreur lors de l'ouverture des horaires: " + ex.getMessage());
//         }
//     }

//     private void handleQuitter() {
//         int result = JOptionPane.showConfirmDialog(
//             this,
//             "Êtes-vous sûr de vouloir quitter l'application ?",
//             "Confirmation",
//             JOptionPane.YES_NO_OPTION,
//             JOptionPane.QUESTION_MESSAGE
//         );
        
//         if (result == JOptionPane.YES_OPTION) {
//             System.exit(0);
//         }
//     }

//     private void handleDeconnexion() {
//         int result = JOptionPane.showConfirmDialog(
//             this,
//             "Êtes-vous sûr de vouloir vous déconnecter ?",
//             "Confirmation",
//             JOptionPane.YES_NO_OPTION,
//             JOptionPane.QUESTION_MESSAGE
//         );
        
//         if (result == JOptionPane.YES_OPTION) {
//             dispose();
//             new LoginView();
//         }
//     }

//     // ========== MÉTHODES UTILITAIRES ==========
    
//     public void setCenter(JPanel panel) {
//         contentPanel.removeAll();
//         contentPanel.add(panel, BorderLayout.CENTER);
//         contentPanel.revalidate();
//         contentPanel.repaint();
//     }

//     private void showPanel(JPanel panel) {
//         setCenter(panel);
//     }

//     private String getCurrentUserRole() {
//         return (utilisateur != null) ? utilisateur.getRole() : "inconnu";
//     }

//     // Méthodes pour récupérer les listes avec gestion des erreurs
//     private List<Branche> getBranchesList() {
//         try {
//             List<Branche> branches = brancheDAO.getAllBranches();
//             return (branches != null) ? branches : new ArrayList<>();
//         } catch (Exception e) {
//             System.err.println("❌ Erreur lors de la récupération des branches: " + e.getMessage());
//             return new ArrayList<>();
//         }
//     }

//     private List<Ticket> getTicketsList() {
//         try {
//             List<Ticket> tickets = ticketDAO.getAllTickets();
//             return (tickets != null) ? tickets : new ArrayList<>();
//         } catch (Exception e) {
//             System.err.println("❌ Erreur lors de la récupération des tickets: " + e.getMessage());
//             return new ArrayList<>();
//         }
//     }

//     private List<Incident> getIncidentsList() {
//         try {
//             List<Incident> incidents = incidentDAO.getAllIncidents();
//             return (incidents != null) ? incidents : new ArrayList<>();
//         } catch (Exception e) {
//             System.err.println("❌ Erreur lors de la récupération des incidents: " + e.getMessage());
//             return new ArrayList<>();
//         }
//     }

//     private void showErrorMessage(String message) {
//         JOptionPane.showMessageDialog(
//             this, 
//             message, 
//             "⚠️ Erreur", 
//             JOptionPane.ERROR_MESSAGE
//         );
//     }
// }

#############################################################

package views;

import dao.*;
import model.*;
import views.Admin.*;
import views.Employe.IncidentEmployeView;
import views.Employe.PaiementEmployeView;
import views.Employe.TrajetEmployeView;
import controller.TrajetController;
import controller.Admin.*;
import controller.Employe.IncidentEmployeController;
import controller.Employe.ReservationEmployeController;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;
import java.util.ArrayList;

public class DashboardView extends JFrame {

    private final JPanel sidebar;
    private final JPanel contentPanel;
    private final JLabel lblUser;
    private final JButton btnDeconnexion;

    private final Utilisateur utilisateur;

    // Initialisation des DAOs
    private final BrancheDAO brancheDAO;
    private final TicketDAO ticketDAO;
    private final IncidentDAO incidentDAO;

    // Initialisation des Controllers (si vous les utilisez)
    private BrancheAdminController brancheController;
    private TicketAdminController ticketController;
    private IncidentEmployeController incidentController;

    public DashboardView(Utilisateur utilisateur) throws SQLException {
        this.utilisateur = utilisateur;

        // Initialiser les DAOs
        this.brancheDAO = new BrancheDAO();
        this.ticketDAO = new TicketDAO();
        this.incidentDAO = new IncidentDAO();

        // Initialiser les Controllers (ajustez selon votre architecture)
        try {
            this.brancheController = new BrancheAdminController();
            this.ticketController = new TicketAdminController();
            this.incidentController = new IncidentEmployeController();
        } catch (Exception e) {
            // Si les controllers n'existent pas encore, on peut les laisser null
            // et gérer dans les event listeners
            System.out.println("Controllers non disponibles: " + e.getMessage());
        }

        setTitle("🚌 Tableau de Bord - " + utilisateur.getRole().toUpperCase());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 700);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // SIDEBAR
        sidebar = new JPanel();
        sidebar.setLayout(new GridLayout(15, 1, 0, 10));
        sidebar.setBackground(new Color(33, 47, 61));
        sidebar.setPreferredSize(new Dimension(200, getHeight()));

        // LABEL UTILISATEUR
        lblUser = new JLabel("👤 " + utilisateur.getUsername(),
                SwingConstants.CENTER);
        lblUser.setForeground(Color.WHITE);
        lblUser.setFont(new Font("SansSerif", Font.BOLD, 14));
        sidebar.add(lblUser);

        // BOUTONS COMMUNS
        JButton btnAccueil = createSidebarButton("🏠 Accueil");
        JButton btnAgences = createSidebarButton("🏢 Agences");
        JButton btnBranches = createSidebarButton("🏬 Branches");
        JButton btnEmployes = createSidebarButton("👷 Employés");
        JButton btnVoyageurs = createSidebarButton("👤 Voyageurs");
        JButton btnReservations = createSidebarButton("📝 Réservations");
        JButton btnTickets = createSidebarButton("🎫 Tickets");
        JButton btnBus = createSidebarButton("🚌 Bus");
        JButton btnTrajets = createSidebarButton("🗺️ Trajets");
        JButton btnPaiements = createSidebarButton("💳 Paiements");
        JButton btnIncidents = createSidebarButton("⚠️ Incidents");
        JButton btnHoraires = createSidebarButton("⏰ Horaires");

        // Ajouter boutons selon le rôle
        if (utilisateur.getRole().equalsIgnoreCase("admin")) {
            sidebar.add(btnAccueil);
            sidebar.add(btnAgences);
            sidebar.add(btnBranches);
            sidebar.add(btnEmployes);
            sidebar.add(btnVoyageurs);
            sidebar.add(btnReservations);
            sidebar.add(btnTickets);
            sidebar.add(btnBus);
            sidebar.add(btnTrajets);
            sidebar.add(btnPaiements);
            sidebar.add(btnIncidents);
            sidebar.add(btnHoraires);
        } else if (utilisateur.getRole().equalsIgnoreCase("employe")) {
            sidebar.add(btnAccueil);
            sidebar.add(btnVoyageurs);
            sidebar.add(btnReservations);
            sidebar.add(btnTickets);
            sidebar.add(btnTrajets);
            sidebar.add(btnPaiements);
            sidebar.add(btnHoraires);
            sidebar.add(btnIncidents);
        }

        // CONTENT PANEL
        contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(Color.WHITE);

        // TOP PANEL avec bouton déconnexion
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(52, 73, 94));
        btnDeconnexion = new JButton("🚪 Déconnexion");
        btnDeconnexion.setForeground(Color.WHITE);
        btnDeconnexion.setBackground(new Color(192, 57, 43));
        btnDeconnexion.setFocusPainted(false);
        topPanel.add(btnDeconnexion, BorderLayout.EAST);

        // Ajouter panels principaux
        add(sidebar, BorderLayout.WEST);
        add(topPanel, BorderLayout.NORTH);
        add(contentPanel, BorderLayout.CENTER);

        // Événements des boutons avec gestion des null
        btnAccueil.addActionListener(e -> {
            try {
                showPanel(new AccueilAdminView());
            } catch (Exception ex) {
                showErrorMessage("Erreur lors de l'ouverture de l'accueil: " + ex.getMessage());
            }
        });

        btnAgences.addActionListener(e -> {
            try {
                showPanel(new AgenceAdminView());
            } catch (Exception ex) {
                showErrorMessage("Erreur lors de l'ouverture des agences: " + ex.getMessage());
            }
        });

        btnBranches.addActionListener(e -> {
            try {
                List<Branche> branches = getBranchesList();
                showPanel(new BrancheAdminView(brancheController, branches));
            } catch (Exception ex) {
                showErrorMessage("Erreur lors de l'ouverture des branches: " + ex.getMessage());
            }
        });

        btnEmployes.addActionListener(e -> {
            try {
                showPanel(new EmployeAdminView());
            } catch (Exception ex) {
                showErrorMessage("Erreur lors de l'ouverture des employés: " + ex.getMessage());
            }
        });

        btnVoyageurs.addActionListener(e -> {
            try {
                showPanel(new VoyageurAdminView());
            } catch (Exception ex) {
                showErrorMessage("Erreur lors de l'ouverture des voyageurs: " + ex.getMessage());
            }
        });

        btnReservations.addActionListener(e -> {
            try {
                if (utilisateur.getRole().equalsIgnoreCase("admin")) {
                    // Vue admin - affichage liste réservations
                    ReservationAdminListView adminView = new ReservationAdminListView();
                    showPanel(adminView);
                } else {
                    // Vue employé - vue interactive avec contrôleur
                    ReservationEmployeController reservationController = new ReservationEmployeController(this);
                    showPanel(reservationController.getViewPanel());
                }
            } catch (Exception ex) {
                showErrorMessage("Erreur lors de l'ouverture des réservations : " + ex.getMessage());
                ex.printStackTrace(); // utile pour déboguer
            }
        });

        btnTickets.addActionListener(e -> {
            try {
                if (utilisateur.getRole().equalsIgnoreCase("admin")) {
                    // Vue admin - lecture seule
                    List<Ticket> tickets = getTicketsList();
                    showPanel(new TicketAdminView(tickets));
                } else {
                    // Vue employé - avec contrôleur complet
                    controller.TicketController ticketController = new controller.TicketController(this, false);
                    showPanel(ticketController.getViewPanel());
                }
            } catch (Exception ex) {
                showErrorMessage("Erreur lors de l'ouverture des tickets: " + ex.getMessage());
            }
        });

        btnBus.addActionListener(e -> {
            try {
                showPanel(new BusAdminView());
            } catch (Exception ex) {
                showErrorMessage("Erreur lors de l'ouverture des bus: " + ex.getMessage());
            }
        });

        btnTrajets.addActionListener(e -> {
            try {
                if (utilisateur != null && utilisateur.getRole().equalsIgnoreCase("admin")) {
                    // Affichage pour l'admin via le contrôleur (MVC)
                    showPanel(new TrajetController().getView());
                } else if (utilisateur != null && utilisateur.getRole().equalsIgnoreCase("employe")) {
                    // Affichage pour l'employé via TrajetEmployeView direct
                    TrajetEmployeView view = new TrajetEmployeView();
                    TrajetDAO dao = new TrajetDAO();
                    view.setTrajets(dao.getAll());
                    showPanel(view);
                } else {
                    showErrorMessage("Rôle non autorisé à afficher les trajets.");
                }
            } catch (Exception ex) {
                showErrorMessage("Erreur lors de l'ouverture des trajets: " + ex.getMessage());
            }
        });

        btnPaiements.addActionListener(e -> {
            try {
                if (utilisateur.isAdmin()) {
                    showPanel(new PaiementAdminListView()); // Vue lecture seule
                } else if (utilisateur.isEmploye()) {
                    showPanel(new PaiementEmployeView()); // Vue avec édition possible
                } else {
                    showErrorMessage("Accès refusé : rôle inconnu.");
                }
            } catch (Exception ex) {
                showErrorMessage("Erreur lors de l'ouverture des paiements: " + ex.getMessage());
            }
        });

        btnIncidents.addActionListener(e -> {
            try {
                List<Incident> incidents = getIncidentsList(); // Méthode à définir si nécessaire

                String role = getCurrentUserRole(); // Récupère le rôle actuel

                if ("admin".equalsIgnoreCase(role)) {
                    showPanel(new IncidentAdminListView(incidents));
                } else if ("employe".equalsIgnoreCase(role)) {
                    showPanel(new IncidentEmployeView(incidentController)); // Affiche la vue employé
                } else {
                    showErrorMessage("Rôle inconnu : " + role);
                }

            } catch (Exception ex) {
                showErrorMessage("Erreur lors de l'ouverture des incidents : " + ex.getMessage());
            }
        });

        btnHoraires.addActionListener(e -> {
        try {
        showPanel(new HoraireAdminView());
        } catch (Exception ex) {
        showErrorMessage("Erreur lors de l'ouverture des horaires: " +
        ex.getMessage());
        }
        });

        btnDeconnexion.addActionListener(e -> {
            dispose();
            new LoginView();
        });

        setVisible(true);
    }

    private String getCurrentUserRole() {
        if (utilisateur != null) {
            return utilisateur.getRole();
        }
        return "inconnu";
    }

    private JButton createSidebarButton(String text) {
        JButton btn = new JButton(text);
        btn.setFocusPainted(false);
        btn.setBackground(new Color(52, 73, 94));
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("SansSerif", Font.PLAIN, 13));
        return btn;
    }

    public void setCenter(JPanel panel) {
        contentPanel.removeAll();
        contentPanel.add(panel, BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    private void showPanel(JPanel panel) {
        setCenter(panel);
    }

    // Méthodes utilitaires pour récupérer les listes avec gestion des null
    private List<Branche> getBranchesList() {
        try {
            List<Branche> branches = brancheDAO.getAllBranches();
            return (branches != null) ? branches : new ArrayList<>();
        } catch (Exception e) {
            System.err.println("Erreur lors de la récupération des branches: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    private List<Ticket> getTicketsList() {
        try {
            List<Ticket> tickets = ticketDAO.getAllTickets();
            return (tickets != null) ? tickets : new ArrayList<>();
        } catch (Exception e) {
            System.err.println("Erreur lors de la récupération des tickets: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    private List<Incident> getIncidentsList() {
        try {
            List<Incident> incidents = incidentDAO.getAllIncidents();
            return (incidents != null) ? incidents : new ArrayList<>();
        } catch (Exception e) {
            System.err.println("Erreur lors de la récupération des incidents: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    // Méthode pour afficher les erreurs à l'utilisateur
    private void showErrorMessage(String message) {
        JOptionPane.showMessageDialog(this, message, "Erreur", JOptionPane.ERROR_MESSAGE);
    }
}








// package views;

// import dao.*;
// import model.*;
// import views.Admin.*;
// import views.Employe.HorairesEmployeView;
// import views.Employe.IncidentEmployeView;
// import views.Employe.PaiementEmployeView;
// import views.Employe.TrajetEmployeView;
// import controller.TrajetController;
// import controller.Admin.*;
// import controller.Employe.IncidentEmployeController;
// import controller.Employe.ReservationEmployeController;

// import javax.swing.*;
// import javax.swing.border.EmptyBorder;
// import java.awt.*;
// import java.awt.event.MouseAdapter;
// import java.awt.event.MouseEvent;
// import java.sql.SQLException;
// import java.util.List;
// import java.util.ArrayList;

// public class DashboardView extends JFrame {

//     // ========== CONSTANTES DE DESIGN ==========
//     private static final Color PRIMARY_COLOR = new Color(45, 52, 73);
//     private static final Color SECONDARY_COLOR = new Color(34, 40, 49);
//     private static final Color ACCENT_COLOR = new Color(76, 175, 80);
//     private static final Color DANGER_COLOR = new Color(244, 67, 54);
//     private static final Color WARNING_COLOR = new Color(255, 152, 0);
//     private static final Color TEXT_WHITE = Color.WHITE;
//     private static final Color BACKGROUND_LIGHT = new Color(248, 249, 250);
//     private static final Color HOVER_COLOR = new Color(63, 81, 181);
    
//     private static final Font TITLE_FONT = new Font("Segoe UI", Font.BOLD, 16);
//     private static final Font BUTTON_FONT = new Font("Segoe UI", Font.PLAIN, 14);
//     private static final Font USER_FONT = new Font("Segoe UI", Font.BOLD, 15);

//     // ========== COMPOSANTS INTERFACE ==========
//     private JPanel sidebar;
//     private JPanel contentPanel;
//     private JLabel lblUser;
//     private JButton btnDeconnexion;
//     private JButton btnQuitter;

//     // ========== DONNÉES ==========
//     private final Utilisateur utilisateur;

//     // ========== DAOs ==========
//     private BrancheDAO brancheDAO;
//     private TicketDAO ticketDAO;
//     private IncidentDAO incidentDAO;

//     // ========== CONTROLLERS ==========
//     private BrancheAdminController brancheController;
//     private TicketAdminController ticketController;
//     private IncidentEmployeController incidentController;

//     // ========== CONSTRUCTEUR ==========
//     public DashboardView(Utilisateur utilisateur) throws SQLException {
//         this.utilisateur = utilisateur;
        
//         // Initialiser les DAOs
//         initializeDAOs();
        
//         // Initialiser les Controllers
//         initializeControllers();
        
//         // Configuration de la fenêtre principale
//         setupMainFrame();
        
//         // Créer l'interface utilisateur
//         createUserInterface();
        
//         // Configurer les événements
//         setupEventHandlers();
        
//         // Afficher la fenêtre
//         setVisible(true);
//     }

//     // ========== MÉTHODES D'INITIALISATION ==========
    
//     private void initializeDAOs() throws SQLException {
//         this.brancheDAO = new BrancheDAO();
//         this.ticketDAO = new TicketDAO();
//         this.incidentDAO = new IncidentDAO();
//     }

//     private void initializeControllers() {
//         try {
//             this.brancheController = new BrancheAdminController();
//             this.ticketController = new TicketAdminController();  
//             this.incidentController = new IncidentEmployeController();
//         } catch (Exception e) {
//             System.out.println("⚠️ Controllers non disponibles: " + e.getMessage());
//         }
//     }

//     private void setupMainFrame() {
//         setTitle("🚌 Système de Gestion Transport - " + utilisateur.getRole().toUpperCase());
//         setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//         setSize(1200, 800);
//         setLocationRelativeTo(null);
//         setLayout(new BorderLayout());
        
//         // Icône de l'application (optionnel)
//         try {
//             setIconImage(new ImageIcon(getClass().getResource("/icons/bus.png")).getImage());
//         } catch (Exception e) {
//             // Ignorer si l'icône n'existe pas
//         }
//     }

//     private void createUserInterface() {
//         // Créer la sidebar
//         createSidebar();
        
//         // Créer le panel de contenu
//         createContentPanel();
        
//         // Créer le panel supérieur
//         createTopPanel();
        
//         // Assembler l'interface
//         add(sidebar, BorderLayout.WEST);
//         add(contentPanel, BorderLayout.CENTER);
//     }

//     // ========== CRÉATION DE LA SIDEBAR ==========
    
//     private void createSidebar() {
//         sidebar = new JPanel();
//         sidebar.setLayout(new BorderLayout());
//         sidebar.setBackground(PRIMARY_COLOR);
//         sidebar.setPreferredSize(new Dimension(250, getHeight()));
//         sidebar.setBorder(new EmptyBorder(20, 0, 20, 0));

//         // Panel pour l'utilisateur
//         JPanel userPanel = createUserPanel();
        
//         // Panel pour les boutons
//         JPanel buttonsPanel = createButtonsPanel();
        
//         // Panel pour les actions (déconnexion, quitter)
//         JPanel actionsPanel = createActionsPanel();

//         sidebar.add(userPanel, BorderLayout.NORTH);
//         sidebar.add(buttonsPanel, BorderLayout.CENTER);
//         sidebar.add(actionsPanel, BorderLayout.SOUTH);
//     }

//     private JPanel createUserPanel() {
//         JPanel userPanel = new JPanel(new BorderLayout());
//         userPanel.setBackground(PRIMARY_COLOR);
//         userPanel.setBorder(new EmptyBorder(0, 20, 30, 20));

//         // Avatar utilisateur
//         JLabel avatarLabel = new JLabel("👤", SwingConstants.CENTER);
//         avatarLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 40));
//         avatarLabel.setOpaque(true);
//         avatarLabel.setBackground(SECONDARY_COLOR);
//         avatarLabel.setPreferredSize(new Dimension(60, 60));
//         avatarLabel.setBorder(BorderFactory.createCompoundBorder(
//             BorderFactory.createLineBorder(ACCENT_COLOR, 2),
//             new EmptyBorder(5, 5, 5, 5)
//         ));

//         // Informations utilisateur
//         lblUser = new JLabel("<html><div style='text-align: center;'>" +
//                            "<b>" + utilisateur.getUsername() + "</b><br>" +
//                            "<small style='color: #B0BEC5;'>" + utilisateur.getRole().toUpperCase() + "</small>" +
//                            "</div></html>", SwingConstants.CENTER);
//         lblUser.setForeground(TEXT_WHITE);
//         lblUser.setFont(USER_FONT);

//         userPanel.add(avatarLabel, BorderLayout.NORTH);
//         userPanel.add(Box.createVerticalStrut(15), BorderLayout.CENTER);
//         userPanel.add(lblUser, BorderLayout.SOUTH);

//         return userPanel;
//     }

//     private JPanel createButtonsPanel() {
//         JPanel buttonsPanel = new JPanel();
//         buttonsPanel.setLayout(new BoxLayout(buttonsPanel, BoxLayout.Y_AXIS));
//         buttonsPanel.setBackground(PRIMARY_COLOR);
//         buttonsPanel.setBorder(new EmptyBorder(0, 15, 0, 15));

//         // Ajouter les boutons selon le rôle
//         if (utilisateur.getRole().equalsIgnoreCase("admin")) {
//             addAdminButtons(buttonsPanel);
//         } else if (utilisateur.getRole().equalsIgnoreCase("employe")) {
//             addEmployeButtons(buttonsPanel);
//         }

//         return buttonsPanel;
//     }

//     private void addAdminButtons(JPanel panel) {
//         panel.add(createMenuButton("🏠", "Accueil", ACCENT_COLOR));
//         panel.add(Box.createVerticalStrut(5));
//         panel.add(createMenuButton("🏢", "Agences", PRIMARY_COLOR));
//         panel.add(Box.createVerticalStrut(5));
//         panel.add(createMenuButton("🏬", "Branches", PRIMARY_COLOR));
//         panel.add(Box.createVerticalStrut(5));
//         panel.add(createMenuButton("👷", "Employés", PRIMARY_COLOR));
//         panel.add(Box.createVerticalStrut(5));
//         panel.add(createMenuButton("👥", "Voyageurs", PRIMARY_COLOR));
//         panel.add(Box.createVerticalStrut(5));
//         panel.add(createMenuButton("📝", "Réservations", PRIMARY_COLOR));
//         panel.add(Box.createVerticalStrut(5));
//         panel.add(createMenuButton("🎫", "Tickets", PRIMARY_COLOR));
//         panel.add(Box.createVerticalStrut(5));
//         panel.add(createMenuButton("🚌", "Bus", PRIMARY_COLOR));
//         panel.add(Box.createVerticalStrut(5));
//         panel.add(createMenuButton("🗺️", "Trajets", PRIMARY_COLOR));
//         panel.add(Box.createVerticalStrut(5));
//         panel.add(createMenuButton("💳", "Paiements", PRIMARY_COLOR));
//         panel.add(Box.createVerticalStrut(5));
//         panel.add(createMenuButton("⚠️", "Incidents", PRIMARY_COLOR));
//         panel.add(Box.createVerticalStrut(5));
//         panel.add(createMenuButton("⏰", "Horaires", PRIMARY_COLOR));
//     }

//     private void addEmployeButtons(JPanel panel) {
//         panel.add(createMenuButton("🏠", "Accueil", ACCENT_COLOR));
//         panel.add(Box.createVerticalStrut(5));
//         panel.add(createMenuButton("👥", "Voyageurs", PRIMARY_COLOR));
//         panel.add(Box.createVerticalStrut(5));
//         panel.add(createMenuButton("📝", "Réservations", PRIMARY_COLOR));
//         panel.add(Box.createVerticalStrut(5));
//         panel.add(createMenuButton("🎫", "Tickets", PRIMARY_COLOR));
//         panel.add(Box.createVerticalStrut(5));
//         //panel.add(createMenuButton("🗺️", "Trajets", PRIMARY_COLOR));
//         panel.add(Box.createVerticalStrut(5));
//         panel.add(createMenuButton("💳", "Paiements", PRIMARY_COLOR));
//         panel.add(Box.createVerticalStrut(5));
//         panel.add(createMenuButton("⏰", "Horaires", PRIMARY_COLOR));
//         panel.add(Box.createVerticalStrut(5));
//         panel.add(createMenuButton("⚠️", "Incidents", PRIMARY_COLOR));
//     }

//     private JButton createMenuButton(String icon, String text, Color defaultColor) {
//         JButton button = new JButton();
//         button.setLayout(new BorderLayout());
//         button.setBackground(defaultColor);
//         button.setForeground(TEXT_WHITE);
//         button.setFont(BUTTON_FONT);
//         button.setFocusPainted(false);
//         button.setBorder(new EmptyBorder(12, 15, 12, 15));
//         button.setCursor(new Cursor(Cursor.HAND_CURSOR));

//         // Icône
//         JLabel iconLabel = new JLabel(icon, SwingConstants.CENTER);
//         iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 18));
//         iconLabel.setPreferredSize(new Dimension(30, 20));

//         // Texte
//         JLabel textLabel = new JLabel(text);
//         textLabel.setFont(BUTTON_FONT);
//         textLabel.setForeground(TEXT_WHITE);

//         button.add(iconLabel, BorderLayout.WEST);
//         button.add(textLabel, BorderLayout.CENTER);

//         // Effet hover
//         button.addMouseListener(new MouseAdapter() {
//             @Override
//             public void mouseEntered(MouseEvent e) {
//                 button.setBackground(HOVER_COLOR);
//                 button.repaint();
//             }

//             @Override
//             public void mouseExited(MouseEvent e) {
//                 button.setBackground(defaultColor);
//                 button.repaint();
//             }
//         });

//         return button;
//     }

//     private JPanel createActionsPanel() {
//         JPanel actionsPanel = new JPanel();
//         actionsPanel.setBackground(PRIMARY_COLOR);
//         actionsPanel.setBorder(new EmptyBorder(20, 15, 0, 15));
        
//         // Panel vide pour la sidebar (les boutons sont maintenant en haut)
//         JLabel emptyLabel = new JLabel("");
//         actionsPanel.add(emptyLabel);

//         return actionsPanel;
//     }

//     private JButton createHeaderActionButton(String icon, String text, Color backgroundColor) {
//         JButton button = new JButton(icon + " " + text);
//         button.setBackground(backgroundColor);
//         button.setForeground(TEXT_WHITE);
//         button.setFont(new Font("Segoe UI", Font.PLAIN, 12));
//         button.setFocusPainted(false);
//         button.setBorder(new EmptyBorder(8, 12, 8, 12));
//         button.setCursor(new Cursor(Cursor.HAND_CURSOR));
//         button.setPreferredSize(new Dimension(100, 35));

//         // Effet hover
//         Color originalColor = backgroundColor;
//         button.addMouseListener(new MouseAdapter() {
//             @Override
//             public void mouseEntered(MouseEvent e) {
//                 button.setBackground(originalColor.darker());
//                 button.repaint();
//             }

//             @Override
//             public void mouseExited(MouseEvent e) {
//                 button.setBackground(originalColor);
//                 button.repaint();
//             }
//         });

//         return button;
//     }

//     // ========== CRÉATION DU CONTENU ==========
    
//     private void createContentPanel() {
//         contentPanel = new JPanel(new BorderLayout());
//         contentPanel.setBackground(BACKGROUND_LIGHT);
//         contentPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
//         // Panel de bienvenue par défaut
//         showWelcomePanel();
//     }

//     private void createTopPanel() {
//         JPanel topPanel = new JPanel(new BorderLayout());
//         topPanel.setBackground(SECONDARY_COLOR);
//         topPanel.setPreferredSize(new Dimension(getWidth(), 60));
//         topPanel.setBorder(new EmptyBorder(10, 20, 10, 20));

//         // Titre de la section
//         JLabel titleLabel = new JLabel("Tableau de Bord", SwingConstants.LEFT);
//         titleLabel.setFont(TITLE_FONT);
//         titleLabel.setForeground(TEXT_WHITE);

//         // Panel pour les boutons d'action (droite)
//         JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
//         rightPanel.setBackground(SECONDARY_COLOR);

//         // Informations système
//         JLabel infoLabel = new JLabel("Système actif • " + java.time.LocalDateTime.now().format(
//             java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")));
//         infoLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
//         infoLabel.setForeground(new Color(176, 190, 197));
//         infoLabel.setBorder(new EmptyBorder(0, 0, 0, 15));

//         // Créer les boutons d'action pour le header
//         btnQuitter = createHeaderActionButton("", "Quitter", WARNING_COLOR);
//         btnDeconnexion = createHeaderActionButton("", "Déconnexion", DANGER_COLOR);

//         // Ajouter les composants au panel de droite
//         rightPanel.add(infoLabel);
//         rightPanel.add(btnQuitter);
//         rightPanel.add(btnDeconnexion);

//         topPanel.add(titleLabel, BorderLayout.WEST);
//         topPanel.add(rightPanel, BorderLayout.EAST);

//         add(topPanel, BorderLayout.NORTH);
//     }

//     private void showWelcomePanel() {
//         JPanel welcomePanel = new JPanel(new BorderLayout());
//         welcomePanel.setBackground(BACKGROUND_LIGHT);

//         // Titre de bienvenue
//         JLabel welcomeTitle = new JLabel("🚌 Bienvenue dans le Système de Gestion", SwingConstants.CENTER);
//         welcomeTitle.setFont(new Font("Segoe UI", Font.BOLD, 24));
//         welcomeTitle.setForeground(PRIMARY_COLOR);
//         welcomeTitle.setBorder(new EmptyBorder(50, 0, 30, 0));

//         // Message personnalisé
//         String message = "<html><div style='text-align: center; font-family: Segoe UI;'>" +
//                         "<h2 style='color: #2D3449;'>Bonjour " + utilisateur.getUsername() + " !</h2>" +
//                         "<p style='color: #607D8B; font-size: 16px;'>Vous êtes connecté en tant que <b>" + 
//                         utilisateur.getRole().toUpperCase() + "</b></p>" +
//                         "<p style='color: #90A4AE; font-size: 14px;'>Utilisez le menu à gauche pour naviguer dans l'application.</p>" +
//                         "</div></html>";

//         JLabel welcomeMessage = new JLabel(message, SwingConstants.CENTER);
//         welcomeMessage.setBorder(new EmptyBorder(0, 50, 100, 50));

//         welcomePanel.add(welcomeTitle, BorderLayout.NORTH);
//         welcomePanel.add(welcomeMessage, BorderLayout.CENTER);

//         setCenter(welcomePanel);
//     }

//     // ========== GESTIONNAIRES D'ÉVÉNEMENTS ==========
    
//     private void setupEventHandlers() {
//         // Récupérer tous les boutons du menu
//         Component[] components = getAllComponents(sidebar);
        
//         for (Component comp : components) {
//             if (comp instanceof JButton) {
//                 JButton btn = (JButton) comp;
//                 String buttonText = getButtonText(btn);
                
//                 switch (buttonText) {
//                     case "Accueil":
//                         btn.addActionListener(e -> handleAccueil());
//                         break;
//                     case "Agences":
//                         btn.addActionListener(e -> handleAgences());
//                         break;
//                     case "Branches":
//                         btn.addActionListener(e -> handleBranches());
//                         break;
//                     case "Employés":
//                         btn.addActionListener(e -> handleEmployes());
//                         break;
//                     case "Voyageurs":
//                         btn.addActionListener(e -> handleVoyageurs());
//                         break;
//                     case "Réservations":
//                         btn.addActionListener(e -> handleReservations());
//                         break;
//                     case "Tickets":
//                         btn.addActionListener(e -> handleTickets());
//                         break;
//                     case "Bus":
//                         btn.addActionListener(e -> handleBus());
//                         break;
//                     case "Trajets":
//                         btn.addActionListener(e -> handleTrajets());
//                         break;
//                     case "Paiements":
//                         btn.addActionListener(e -> handlePaiements());
//                         break;
//                     case "Incidents":
//                         btn.addActionListener(e -> handleIncidents());
//                         break;
//                     case "Horaires":
//                         btn.addActionListener(e -> handleHoraires());
//                         break;
//                 }
//             }
//         }

//         // Événements pour les boutons d'action
//         btnQuitter.addActionListener(e -> handleQuitter());
//         btnDeconnexion.addActionListener(e -> handleDeconnexion());
//     }

//     private Component[] getAllComponents(Container container) {
//         java.util.List<Component> components = new ArrayList<>();
//         for (Component comp : container.getComponents()) {
//             components.add(comp);
//             if (comp instanceof Container) {
//                 for (Component subComp : getAllComponents((Container) comp)) {
//                     components.add(subComp);
//                 }
//             }
//         }
//         return components.toArray(new Component[0]);
//     }

//     private String getButtonText(JButton button) {
//         // Récupérer le texte du bouton en parcourant ses composants
//         for (Component comp : button.getComponents()) {
//             if (comp instanceof JLabel) {
//                 JLabel label = (JLabel) comp;
//                 String text = label.getText();
//                 if (text != null && !text.matches(".*[\\p{So}\\p{Sk}].*")) { // Exclure les emojis
//                     return text;
//                 }
//             }
//         }
//         return "";
//     }

//     // ========== GESTIONNAIRES D'ACTIONS ==========
    
//     private void handleAccueil() {
//         try {
//             showPanel(new AccueilAdminView());
//         } catch (Exception ex) {
//             showErrorMessage("Erreur lors de l'ouverture de l'accueil: " + ex.getMessage());
//         }
//     }

//     private void handleAgences() {
//         try {
//             showPanel(new AgenceAdminView());
//         } catch (Exception ex) {
//             showErrorMessage("Erreur lors de l'ouverture des agences: " + ex.getMessage());
//         }
//     }

//     private void handleBranches() {
//         try {
//             List<Branche> branches = getBranchesList();
//             showPanel(new BrancheAdminView(brancheController, branches));
//         } catch (Exception ex) {
//             showErrorMessage("Erreur lors de l'ouverture des branches: " + ex.getMessage());
//         }
//     }

//     private void handleEmployes() {
//         try {
//             showPanel(new EmployeAdminView());
//         } catch (Exception ex) {
//             showErrorMessage("Erreur lors de l'ouverture des employés: " + ex.getMessage());
//         }
//     }

//     private void handleVoyageurs() {
//         try {
//             showPanel(new VoyageurAdminView());
//         } catch (Exception ex) {
//             showErrorMessage("Erreur lors de l'ouverture des voyageurs: " + ex.getMessage());
//         }
//     }

//     private void handleReservations() {
//         try {
//             if (utilisateur.getRole().equalsIgnoreCase("admin")) {
//                 ReservationAdminListView adminView = new ReservationAdminListView();
//                 showPanel(adminView);
//             } else {
//                 ReservationEmployeController reservationController = new ReservationEmployeController(this);
//                 showPanel(reservationController.getViewPanel());
//             }
//         } catch (Exception ex) {
//             showErrorMessage("Erreur lors de l'ouverture des réservations : " + ex.getMessage());
//             ex.printStackTrace();
//         }
//     }

//     private void handleTickets() {
//         try {
//             if (utilisateur.getRole().equalsIgnoreCase("admin")) {
//                 List<Ticket> tickets = getTicketsList();
//                 showPanel(new TicketAdminView(tickets));
//             } else {
//                 controller.TicketController ticketController = new controller.TicketController(this, false);
//                 showPanel(ticketController.getViewPanel());
//             }
//         } catch (Exception ex) {
//             showErrorMessage("Erreur lors de l'ouverture des tickets: " + ex.getMessage());
//         }
//     }

//     private void handleBus() {
//         try {
//             showPanel(new BusAdminView());
//         } catch (Exception ex) {
//             showErrorMessage("Erreur lors de l'ouverture des bus: " + ex.getMessage());
//         }
//     }

//     private void handleTrajets() {
//         try {
//             if (utilisateur != null && utilisateur.getRole().equalsIgnoreCase("admin")) {
//                 showPanel(new TrajetController().getView());
//             } else if (utilisateur != null && utilisateur.getRole().equalsIgnoreCase("employe")) {
//                 TrajetEmployeView view = new TrajetEmployeView();
//                 TrajetDAO dao = new TrajetDAO();
//                 view.setTrajets(dao.getAll());
//                 showPanel(view);
//             } else {
//                 showErrorMessage("Rôle non autorisé à afficher les trajets.");
//             }
//         } catch (Exception ex) {
//             showErrorMessage("Erreur lors de l'ouverture des trajets: " + ex.getMessage());
//         }
//     }

//     private void handlePaiements() {
//         try {
//             if (utilisateur.isAdmin()) {
//                 showPanel(new PaiementAdminListView());
//             } else if (utilisateur.isEmploye()) {
//                 showPanel(new PaiementEmployeView());
//             } else {
//                 showErrorMessage("Accès refusé : rôle inconnu.");
//             }
//         } catch (Exception ex) {
//             showErrorMessage("Erreur lors de l'ouverture des paiements: " + ex.getMessage());
//         }
//     }

//     private void handleIncidents() {
//         try {
//             List<Incident> incidents = getIncidentsList();
//             String role = getCurrentUserRole();

//             if ("admin".equalsIgnoreCase(role)) {
//                 showPanel(new IncidentAdminListView(incidents));
//             } else if ("employe".equalsIgnoreCase(role)) {
//                 showPanel(new IncidentEmployeView(incidentController));
//             } else {
//                 showErrorMessage("Rôle inconnu : " + role);
//             }
//         } catch (Exception ex) {
//             showErrorMessage("Erreur lors de l'ouverture des incidents : " + ex.getMessage());
//         }
//     }

//     private void handleHoraires() {
//         try {
//             String userRole = getCurrentUserRole();
            
//             if ("admin".equalsIgnoreCase(userRole)) {
//                 // Vue Admin : Gestion complète des horaires (CRUD)
//                 HoraireAdminView adminView = new HoraireAdminView();
//                 showPanel(adminView);
                
//             } else if ("employe".equalsIgnoreCase(userRole)) {
//                 // Vue Employé : Consultation seule des horaires
//                 HorairesEmployeView employeView = new HorairesEmployeView(null);
//                 showPanel(employeView);
                
//             } else {
//                 showErrorMessage("Rôle non autorisé pour accéder aux horaires : " + userRole);
//             }
            
//         } catch (Exception ex) {
//             showErrorMessage("Erreur lors de l'ouverture des horaires: " + ex.getMessage());
//             ex.printStackTrace(); // Pour le débogage
//         }
//     }


//     // private void handleHoraires() {
//     //     try {
//     //         showPanel(new HoraireAdminView());
//     //     } catch (Exception ex) {
//     //         showErrorMessage("Erreur lors de l'ouverture des horaires: " + ex.getMessage());
//     //     }
//     // }

//     private void handleQuitter() {
//         int result = JOptionPane.showConfirmDialog(
//             this,
//             "Êtes-vous sûr de vouloir quitter l'application ?",
//             "Confirmation",
//             JOptionPane.YES_NO_OPTION,
//             JOptionPane.QUESTION_MESSAGE
//         );
        
//         if (result == JOptionPane.YES_OPTION) {
//             System.exit(0);
//         }
//     }

//     private void handleDeconnexion() {
//         int result = JOptionPane.showConfirmDialog(
//             this,
//             "Êtes-vous sûr de vouloir vous déconnecter ?",
//             "Confirmation",
//             JOptionPane.YES_NO_OPTION,
//             JOptionPane.QUESTION_MESSAGE
//         );
        
//         if (result == JOptionPane.YES_OPTION) {
//             dispose();
//             new LoginView();
//         }
//     }

//     // ========== MÉTHODES UTILITAIRES ==========
    
//     public void setCenter(JPanel panel) {
//         contentPanel.removeAll();
//         contentPanel.add(panel, BorderLayout.CENTER);
//         contentPanel.revalidate();
//         contentPanel.repaint();
//     }

//     private void showPanel(JPanel panel) {
//         setCenter(panel);
//     }

//     private String getCurrentUserRole() {
//         return (utilisateur != null) ? utilisateur.getRole() : "inconnu";
//     }

//     // Méthodes pour récupérer les listes avec gestion des erreurs
//     private List<Branche> getBranchesList() {
//         try {
//             List<Branche> branches = brancheDAO.getAllBranches();
//             return (branches != null) ? branches : new ArrayList<>();
//         } catch (Exception e) {
//             System.err.println("❌ Erreur lors de la récupération des branches: " + e.getMessage());
//             return new ArrayList<>();
//         }
//     }

//     private List<Ticket> getTicketsList() {
//         try {
//             List<Ticket> tickets = ticketDAO.getAllTickets();
//             return (tickets != null) ? tickets : new ArrayList<>();
//         } catch (Exception e) {
//             System.err.println("❌ Erreur lors de la récupération des tickets: " + e.getMessage());
//             return new ArrayList<>();
//         }
//     }

//     private List<Incident> getIncidentsList() {
//         try {
//             List<Incident> incidents = incidentDAO.getAllIncidents();
//             return (incidents != null) ? incidents : new ArrayList<>();
//         } catch (Exception e) {
//             System.err.println("❌ Erreur lors de la récupération des incidents: " + e.getMessage());
//             return new ArrayList<>();
//         }
//     }

//     private void showErrorMessage(String message) {
//         JOptionPane.showMessageDialog(
//             this, 
//             message, 
//             "⚠️ Erreur", 
//             JOptionPane.ERROR_MESSAGE
//         );
//     }
// }