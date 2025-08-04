package controller;

import dao.VoyageurDAO;
import model.Voyageur;
import views.Admin.VoyageurAdminView;
import views.Admin.VoyageurFormDialog;
import views.Employe.VoyageurEmployeView;

import javax.swing.*;
import java.util.List;

public class VoyageurController {

    private final VoyageurDAO dao = new VoyageurDAO();
    private VoyageurAdminView adminView;
    private VoyageurEmployeView employeView;

    // Constructeur générique selon le type de vue
    public VoyageurController(JPanel view) {
        if (view instanceof VoyageurAdminView) {
            this.adminView = (VoyageurAdminView) view;
        } else if (view instanceof VoyageurEmployeView) {
            this.employeView = (VoyageurEmployeView) view;
        }
    }

    public JPanel getViewPanel() {
        return adminView != null ? adminView : employeView;
    }

    public void chargerVoyageurs() {
        try {
            List<Voyageur> list = dao.getAll();
            if (adminView != null) {
                adminView.afficherVoyageurs(list);
            }
            if (employeView != null) {
                employeView.afficherVoyageurs(list);
            }
        } catch (Exception e) {
            showError("Erreur lors du chargement des voyageurs : " + e.getMessage());
        }
    }

    public void ajouterVoyageur() {
        VoyageurFormDialog dialog = new VoyageurFormDialog(null);
        dialog.setVisible(true);
        if (dialog.isSaved()) {
            try {
                dao.ajouterVoyageur(dialog.getVoyageur());
                chargerVoyageurs();
            } catch (Exception e) {
                showError("Erreur lors de l'ajout : " + e.getMessage());
            }
        }
    }

    public void modifierVoyageur(Voyageur v) {
        VoyageurFormDialog dialog = new VoyageurFormDialog(v);
        dialog.setVisible(true);
        if (dialog.isSaved()) {
            try {
                dao.modifierVoyageur(dialog.getVoyageur());
                chargerVoyageurs();
            } catch (Exception e) {
                showError("Erreur lors de la modification : " + e.getMessage());
            }
        }
    }

    public void supprimerVoyageur(long id) {
        int confirm = JOptionPane.showConfirmDialog(null, "Confirmer la suppression ?", "Suppression", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                dao.supprimerVoyageur(id);
                chargerVoyageurs();
            } catch (Exception e) {
                showError("Erreur lors de la suppression : " + e.getMessage());
            }
        }
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(null, message, "Erreur", JOptionPane.ERROR_MESSAGE);
    }
}
