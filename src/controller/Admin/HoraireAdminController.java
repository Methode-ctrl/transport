package controller.Admin;

import dao.HoraireDAO;
import model.Horaire;
import views.Admin.HoraireAdminView;
import views.Admin.HoraireFormDialog;

import javax.swing.*;
import java.util.List;

public class HoraireAdminController {

    private final HoraireDAO horaireDAO;
    private final HoraireAdminView view;

    public HoraireAdminController() {
        this.horaireDAO = new HoraireDAO();
        this.view = new HoraireAdminView();

        initController();
        rafraichirTableau();
    }

    private void initController() {
        view.getBtnAjouter().addActionListener(e -> ouvrirFormulaireAjout());
        view.getBtnModifier().addActionListener(e -> ouvrirFormulaireModification());
        view.getBtnSupprimer().addActionListener(e -> supprimerHoraire());
    }

    private void ouvrirFormulaireAjout() {
        HoraireFormDialog dialog = new HoraireFormDialog(null);
        dialog.setVisible(true);
        if (dialog.isSucceeded()) {
            horaireDAO.ajouterHoraire(dialog.getHoraire());
            rafraichirTableau();
            showSuccessMessage("Horaire ajouté avec succès !");
        }
    }

    private void ouvrirFormulaireModification() {
        Horaire selected = view.getHoraireSelectionne();
        if (selected != null) {
            // Récupérer l'horaire complet avec toutes les informations
            Horaire horaireComplet = horaireDAO.getHoraireById(selected.getIdHoraire());
            if (horaireComplet != null) {
                HoraireFormDialog dialog = new HoraireFormDialog(horaireComplet);
                dialog.setVisible(true);
                if (dialog.isSucceeded()) {
                    horaireDAO.modifierHoraire(dialog.getHoraire());
                    rafraichirTableau();
                    showSuccessMessage("Horaire modifié avec succès !");
                }
            } else {
                showErrorMessage("Impossible de récupérer les détails de l'horaire sélectionné.");
            }
        } else {
            showWarningMessage("Veuillez sélectionner un horaire à modifier.");
        }
    }

    private void supprimerHoraire() {
        Horaire selected = view.getHoraireSelectionne();
        if (selected != null) {
            int confirmation = JOptionPane.showConfirmDialog(
                view, 
                "Êtes-vous sûr de vouloir supprimer cet horaire ?\n\n" +
                "Cette action est irréversible.", 
                "Confirmation de suppression", 
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
            );
            
            if (confirmation == JOptionPane.YES_OPTION) {
                horaireDAO.supprimerHoraire(selected.getIdHoraire());
                rafraichirTableau();
                showSuccessMessage("Horaire supprimé avec succès !");
            }
        } else {
            showWarningMessage("Veuillez sélectionner un horaire à supprimer.");
        }
    }

    public void rafraichirTableau() {
        try {
            List<Horaire> horaires = horaireDAO.getAllHoraires();
            view.updateTable(horaires);
        } catch (Exception e) {
            showErrorMessage("Erreur lors du chargement des horaires: " + e.getMessage());
        }
    }

    private void showSuccessMessage(String message) {
        JOptionPane.showMessageDialog(view, message, "Succès", JOptionPane.INFORMATION_MESSAGE);
    }

    private void showWarningMessage(String message) {
        JOptionPane.showMessageDialog(view, message, "Attention", JOptionPane.WARNING_MESSAGE);
    }

    private void showErrorMessage(String message) {
        JOptionPane.showMessageDialog(view, message, "Erreur", JOptionPane.ERROR_MESSAGE);
    }

    public JPanel getView() {
        return view;
    }
}