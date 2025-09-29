package app;

import com.formdev.flatlaf.FlatLightLaf; 
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import views.LoginView;
import controller.LoginController;

public class Main {
    public static void main(String[] args) {
        try { 
            UIManager.setLookAndFeel(new FlatLightLaf());
        } catch (UnsupportedLookAndFeelException e) {
            System.err.println("💡 FlatLaf non trouvé. Apparence par défaut utilisée.");
        }

        // Lancement de l'application
        javax.swing.SwingUtilities.invokeLater(() -> {
            LoginView loginView = new LoginView();
            new LoginController(loginView);
        });
    }
}
