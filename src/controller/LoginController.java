// package controller;

// import dao.AgenceDAO;
// import dao.UtilisateurDAO;
// import model.Agence;
// import model.Utilisateur;
// import views.DashboardView;
// import views.LoginView;
// import views.Admin.AccueilAdminView;
// import views.Employe.AccueilEmployeView;

// import javax.swing.*;

// import java.sql.SQLException;
// import java.util.List;

// public class LoginController {

//     private final LoginView view;
//     private final UtilisateurDAO utilisateurDAO = new UtilisateurDAO();
//     private final AgenceDAO agenceDAO = new AgenceDAO();

//     public LoginController(LoginView view) {
//         this.view = view;
//         initEvents();
//         view.setVisible(true);
//     }

//     /* -------------------------------------------------- */
//     /*                     Événements                     */
//     /* -------------------------------------------------- */
//     private void initEvents() {
//         view.btnLogin.addActionListener(e -> handleLogin());
//     }

//     private void handleLogin() {
//         String username = view.txtUsername.getText().trim();
//         String password = new String(view.txtPassword.getPassword()).trim();
//         String role     = (String) view.comboRole.getSelectedItem();

//         if (!validate(username, password, role)) return;

//         try {
//             Utilisateur user = utilisateurDAO.verifierLogin(username, password, role.toLowerCase());

//             if (user == null) {
//                 showError("Identifiants incorrects !");
//                 return;
//             }

//             JOptionPane.showMessageDialog(view, "✅ Bienvenue " + user.getUsername());
//             view.dispose();
//             openDashboard(user);

//         } catch (Exception ex) {
//             showError("Erreur : " + ex.getMessage());
//             ex.printStackTrace();
//         }
//     }

//     /* -------------------------------------------------- */
//     /*                      Helpers                       */
//     /* -------------------------------------------------- */
//     private boolean validate(String u, String p, String r) {
//         if (u.isEmpty() || p.isEmpty() || r == null || r.isEmpty()) {
//             showError("Veuillez remplir tous les champs.");
//             return false;
//         }
//         return true;
//     }

//     private void openDashboard(Utilisateur user) throws SQLException {
//         DashboardView dash = new DashboardView(user);   // fenêtre principale
//         List<Agence> agences = agenceDAO.getAll();

//         switch (user.getRole().toLowerCase()) {
//             case "admin"   -> dash.setCenter(new AccueilAdminView(agences));
//             case "employe" -> dash.setCenter(new AccueilEmployeView(agences));
//             default        -> showError("Rôle inconnu : " + user.getRole());
//         }
//     }

//     private void showError(String msg) {
//         JOptionPane.showMessageDialog(view, "❌ " + msg,
//                 "Erreur", JOptionPane.ERROR_MESSAGE);
//     }
// }


package controller;

import dao.AgenceDAO;
import dao.UtilisateurDAO;
import model.Agence;
import model.Utilisateur;
import views.LoginView;
import views.Admin.AccueilAdminView;
import views.Employe.AccueilEmployeView;
import views.DashboardView; // ✅ Assure que cette ligne existe !

import javax.swing.*;
import java.sql.SQLException;
import java.util.List;

public class LoginController {

    private final LoginView view;
    private final UtilisateurDAO utilisateurDAO;
    private final AgenceDAO agenceDAO;

    public LoginController(LoginView view) {
        this.view = view;
        this.utilisateurDAO = new UtilisateurDAO();
        this.agenceDAO = new AgenceDAO();

        initEvents();
        this.view.setVisible(true);
    }

    private void initEvents() {
        view.btnLogin.addActionListener(e -> handleLogin());
    }

    private void handleLogin() {
        String username = view.txtUsername.getText().trim();
        String password = new String(view.txtPassword.getPassword()).trim();
        String role = (String) view.comboRole.getSelectedItem();

        if (!validateInputs(username, password, role)) return;

        try {
            Utilisateur user = utilisateurDAO.verifierLogin(username, password, role.toLowerCase());

            if (user == null) {
                showError("Identifiants incorrects !");
                return;
            }

            JOptionPane.showMessageDialog(view, "✅ Bienvenue " + user.getUsername(), "Connexion réussie", JOptionPane.INFORMATION_MESSAGE);
            view.dispose(); // Ferme la fenêtre login

            openDashboard(user);

        } catch (Exception ex) {
            showError("Erreur lors de la connexion : " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    private boolean validateInputs(String username, String password, String role) {
        if (username.isEmpty() || password.isEmpty() || role == null || role.isEmpty()) {
            showError("Veuillez remplir tous les champs.");
            return false;
        }
        return true;
    }

    private void openDashboard(Utilisateur user) throws SQLException {
        DashboardView dash = new DashboardView(user); // ✅ Vérifie que ce constructeur existe bien
        List<Agence> agences = agenceDAO.getAll();

        switch (user.getRole().toLowerCase()) {
            case "admin" -> dash.setCenter(new AccueilAdminView());
            case "employe" -> dash.setCenter(new AccueilEmployeView());
            default -> showError("Rôle non reconnu : " + user.getRole());
        }
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(view, "❌ " + message, "Erreur", JOptionPane.ERROR_MESSAGE);
    }
}
