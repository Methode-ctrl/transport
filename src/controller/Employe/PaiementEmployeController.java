package controller.Employe;

import dao.PaiementDAO;
import dao.ReservationDAO;
import model.Paiement;
import model.Reservation;
import views.Employe.PaiementEmployeView;
import views.Employe.PaiementFormDialog;

import javax.swing.*;
import java.sql.SQLException;
import java.util.List;

public class PaiementEmployeController {
    private PaiementEmployeView view;
    private PaiementDAO dao;
    private ReservationDAO reservationDAO;

    public PaiementEmployeController(PaiementEmployeView view) {
        this.view = view;

        try {
            dao = new PaiementDAO();
            reservationDAO = new ReservationDAO();  // DAO pour récupérer les réservations
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erreur de connexion à la base de données : " + e.getMessage());
            return;
        }

        initController();
        loadPaiements();
    }

    private void initController() {
        view.getBtnAjouter().addActionListener(e -> ajouterPaiement());
        view.getBtnModifier().addActionListener(e -> modifierPaiement());
        view.getBtnSupprimer().addActionListener(e -> supprimerPaiement());
    }

    public void loadPaiements() {
        try {
            List<Paiement> paiements = dao.getAllPaiements();
            view.setPaiements(paiements);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur chargement paiements : " + e.getMessage());
        }
    }

    public void ajouterPaiement() {
    try {
        List<Reservation> reservations = reservationDAO.getAllReservations();

        PaiementFormDialog dialog = new PaiementFormDialog(null, "Ajouter Paiement", reservations, null);
        dialog.setVisible(true);

        if (dialog.isConfirmed()) {
            Paiement p = dialog.getPaiement(0);
            if (p != null) {
                dao.addPaiement(p);
                loadPaiements();
                JOptionPane.showMessageDialog(null, "Paiement ajouté avec succès !");
            }
        }
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Erreur ajout paiement : " + e.getMessage());
    }
}


    public void modifierPaiement() {
        Paiement paiementToEdit = view.getSelectedPaiement();
        if (paiementToEdit == null) {
            JOptionPane.showMessageDialog(null, "Veuillez sélectionner un paiement à modifier.");
            return;
        }

        try {
            List<Reservation> reservationsIds = reservationDAO.getAllReservations();
            PaiementFormDialog dialog = new PaiementFormDialog(null, "Modifier Paiement", reservationsIds, paiementToEdit);
            dialog.setVisible(true);

            if (dialog.isConfirmed()) {
                Paiement updated = dialog.getPaiement(paiementToEdit.getId_paiement());
                dao.updatePaiement(updated);
                loadPaiements();
                JOptionPane.showMessageDialog(null, "Paiement modifié avec succès !");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erreur modification paiement : " + e.getMessage());
        }
    }

    public void supprimerPaiement() {
        int selectedId = view.getSelectedPaiementId();
        if (selectedId == -1) {
            JOptionPane.showMessageDialog(null, "Veuillez sélectionner un paiement à supprimer.");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(null, "Confirmer la suppression ?", "Confirmation", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                dao.deletePaiement(selectedId);
                loadPaiements();
                JOptionPane.showMessageDialog(null, "Paiement supprimé avec succès !");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Erreur suppression paiement : " + e.getMessage());
            }
        }
    }
}
