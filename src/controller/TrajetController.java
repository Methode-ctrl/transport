package controller;

import dao.TrajetDAO;
import model.Trajet;
import views.Admin.TrajetAdminView;
import views.Admin.TrajetFormDialog;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class TrajetController {
    private final TrajetAdminView view;
    private final TrajetDAO dao;
    private List<Trajet> trajetsCache;
    private int id_agence;

    public TrajetController() {
        view = new TrajetAdminView();
        dao = new TrajetDAO();

        loadTrajets();

        view.getBtnAjouter().addActionListener(e -> ajouterTrajet());
        view.getBtnModifier().addActionListener(e -> modifierTrajet());
        view.getBtnSupprimer().addActionListener(e -> supprimerTrajet());
    }

    public JPanel getView() {
        return view;
    }

    private void loadTrajets() {
        try {
            trajetsCache = dao.getAll();
            view.setTrajets(trajetsCache);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(view,
                "Erreur lors du chargement des trajets : " + e.getMessage(),
                "Erreur",
                JOptionPane.ERROR_MESSAGE);
            trajetsCache = List.of();
        }
    }

    private void ajouterTrajet() {
        Frame parentFrame = (Frame) SwingUtilities.getWindowAncestor(view);
        TrajetFormDialog dialog = new TrajetFormDialog(parentFrame, null);
        dialog.setVisible(true);

        if (dialog.isSaved()) {
            if (!validateDialogData(dialog)) return;

            Trajet trajet = new Trajet(
                0,
                dialog.getDepart().trim(),
                dialog.getArrivee().trim(),
                dialog.getDateDepart(),
                dialog.getHeureDepart(),
                dialog.getSelectedAgence()
            );

            try {
                dao.insert(trajet);
                loadTrajets();
                JOptionPane.showMessageDialog(view,
                    "Trajet ajouté avec succès!",
                    "Succès",
                    JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(view,
                    "Erreur lors de l'ajout du trajet : " + e.getMessage(),
                    "Erreur",
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void modifierTrajet() {
        int row = view.getTable().getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(view,
                "Veuillez sélectionner un trajet à modifier.",
                "Aucune sélection",
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (row >= trajetsCache.size()) {
            JOptionPane.showMessageDialog(view,
                "Index de sélection invalide.",
                "Erreur",
                JOptionPane.ERROR_MESSAGE);
            return;
        }

        Trajet t = trajetsCache.get(row);
        Frame parentFrame = (Frame) SwingUtilities.getWindowAncestor(view);
        TrajetFormDialog dialog = new TrajetFormDialog(parentFrame, t);
        dialog.setVisible(true);

        if (dialog.isSaved()) {
            if (!validateDialogData(dialog)) return;

            t.setVilleDepart(dialog.getDepart().trim());
            t.setVilleArrivee(dialog.getArrivee().trim());
            t.setDateDepart(dialog.getDateDepart());
            t.setHeureDepart(dialog.getHeureDepart());
            t.setId_agence(dialog.getSelectedAgence());

            try {
                dao.update(t);
                loadTrajets();
                JOptionPane.showMessageDialog(view,
                    "Trajet modifié avec succès!",
                    "Succès",
                    JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(view,
                    "Erreur lors de la modification du trajet : " + e.getMessage(),
                    "Erreur",
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void supprimerTrajet() {
        int row = view.getTable().getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(view,
                "Veuillez sélectionner un trajet à supprimer.",
                "Aucune sélection",
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (row >= trajetsCache.size()) {
            JOptionPane.showMessageDialog(view,
                "Index de sélection invalide.",
                "Erreur",
                JOptionPane.ERROR_MESSAGE);
            return;
        }

        Trajet t = trajetsCache.get(row);
        int confirm = JOptionPane.showConfirmDialog(view,
            "Êtes-vous sûr de vouloir supprimer ce trajet ?\n" +
            t.getVilleDepart() + " → " + t.getVilleArrivee() + "\n" +
            "Date: " + t.getDateDepart() + " à " + t.getHeureDepart(),
            "Confirmation",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE);

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                dao.delete(t.getIdTrajet());
                loadTrajets();
                JOptionPane.showMessageDialog(view,
                    "Trajet supprimé avec succès!",
                    "Succès",
                    JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(view,
                    "Erreur lors de la suppression du trajet : " + e.getMessage(),
                    "Erreur",
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private boolean validateDialogData(TrajetFormDialog dialog) {
        if (dialog.getDepart() == null || dialog.getDepart().trim().isEmpty()) {
            JOptionPane.showMessageDialog(view,
                "La ville de départ est obligatoire.",
                "Données incomplètes",
                JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (dialog.getArrivee() == null || dialog.getArrivee().trim().isEmpty()) {
            JOptionPane.showMessageDialog(view,
                "La ville d'arrivée est obligatoire.",
                "Données incomplètes",
                JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (dialog.getDepart().trim().equalsIgnoreCase(dialog.getArrivee().trim())) {
            JOptionPane.showMessageDialog(view,
                "La ville de départ et d'arrivée ne peuvent pas être identiques.",
                "Données invalides",
                JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (dialog.getDateDepart() == null) {
            JOptionPane.showMessageDialog(view,
                "La date de départ est obligatoire.",
                "Données incomplètes",
                JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (dialog.getHeureDepart() == null) {
            JOptionPane.showMessageDialog(view,
                "L'heure de départ est obligatoire.",
                "Données incomplètes",
                JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (dialog.getSelectedAgence() == id_agence) {
            JOptionPane.showMessageDialog(view,
                "L'agence doit être sélectionnée.",
                "Données incomplètes",
                JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }
}
