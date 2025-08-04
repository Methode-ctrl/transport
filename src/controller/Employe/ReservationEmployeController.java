package controller.Employe;

import dao.ReservationDAO;
import dao.VoyageurDAO;
import dao.TrajetDAO;
import model.Reservation;
import model.Voyageur;
import model.Trajet;
import views.DashboardView;
import views.Employe.ReservationEmployeView;
import views.Employe.ReservationFormDialog;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;
import java.util.logging.Logger;
import java.util.logging.Level;

public class ReservationEmployeController implements controller.Controller {
    private static final Logger LOGGER = Logger.getLogger(ReservationEmployeController.class.getName());

    private ReservationEmployeView view;
    private ReservationDAO reservationDAO;
    private VoyageurDAO voyageurDAO;
    private TrajetDAO trajetDAO;
    private DashboardView dashboardView;

    public ReservationEmployeController(DashboardView dashboardView) {
        this.dashboardView = dashboardView;
        
        try {
            // Initialisation des DAOs
            reservationDAO = new ReservationDAO();
            voyageurDAO = new VoyageurDAO();
            trajetDAO = new TrajetDAO();

            // Initialisation de la vue
            view = new ReservationEmployeView();

            // Configuration des événements
            setupEventHandlers();

            // Chargement initial des données
            loadReservations();

            LOGGER.info("ReservationEmployeController initialisé avec succès");

        } catch (SQLException e) {
            String errorMsg = "Erreur d'initialisation des DAOs : " + e.getMessage();
            showError(errorMsg);
            LOGGER.log(Level.SEVERE, errorMsg, e);
        }
    }

    private void setupEventHandlers() {
        // Bouton Ajouter
        view.getBtnAjouter().addActionListener(e -> {
            LOGGER.info("Action: Ajouter réservation");
            ajouterReservation();
        });

        // Bouton Modifier
        view.getBtnModifier().addActionListener(e -> {
            LOGGER.info("Action: Modifier réservation");
            modifierReservation();
        });

        // Bouton Supprimer
        view.getBtnSupprimer().addActionListener(e -> {
            LOGGER.info("Action: Supprimer réservation");
            supprimerReservation();
        });

        // Bouton Actualiser
        view.getBtnActualiser().addActionListener(e -> {
            LOGGER.info("Action: Actualiser liste");
            loadReservations();
        });

        // Double-clic sur le tableau pour modifier
        view.getTable().addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                if (e.getClickCount() == 2) {
                    modifierReservation();
                }
            }
        });
    }

    private void loadReservations() {
        SwingUtilities.invokeLater(() -> {
            try {
                LOGGER.info("Chargement des réservations...");
                List<Reservation> reservations = reservationDAO.getAllReservations();
                view.setReservationList(reservations);
                LOGGER.info("Réservations chargées avec succès : " + reservations.size() + " éléments");
                
                // Afficher un message de succès temporaire
                showTemporaryMessage("✅ Liste actualisée (" + reservations.size() + " réservations)", false);
                
            } catch (Exception e) {
                String errorMsg = "Impossible de charger les réservations : " + e.getMessage();
                showError(errorMsg);
                LOGGER.log(Level.SEVERE, errorMsg, e);
            }
        });
    }

    private void ajouterReservation() {
        try {
            LOGGER.info("Ouverture du formulaire d'ajout de réservation");
            
            // Récupération des données nécessaires
            List<Voyageur> voyageurs = voyageurDAO.getAllVoyageurs();
            List<Trajet> trajets = trajetDAO.getAll();

            if (voyageurs.isEmpty()) {
                showWarning("⚠️ Aucun voyageur disponible. Veuillez d'abord créer des voyageurs.");
                return;
            }

            if (trajets.isEmpty()) {
                showWarning("⚠️ Aucun trajet disponible. Veuillez d'abord créer des trajets.");
                return;
            }

            // Ouverture du dialogue
            Frame parentFrame = (Frame) SwingUtilities.getWindowAncestor(view);
            ReservationFormDialog dialog = new ReservationFormDialog(parentFrame, voyageurs, trajets, null);
            dialog.setVisible(true);

            // Traitement du résultat
            if (dialog.isConfirmed()) {
                Reservation newReservation = dialog.getReservation();
                if (newReservation != null) {
                    reservationDAO.addReservation(newReservation);
                    loadReservations();
                    showSuccess("✅ Réservation ajoutée avec succès (ID: " + newReservation.getId_reservation() + ")");
                    LOGGER.info("Réservation ajoutée avec succès : " + newReservation.getId_reservation());
                }
            }

        } catch (SQLException e) {
            String errorMsg = "Erreur lors de l'ajout de la réservation : " + e.getMessage();
            showError(errorMsg);
            LOGGER.log(Level.SEVERE, errorMsg, e);
        } catch (Exception e) {
            String errorMsg = "Erreur inattendue lors de l'ajout : " + e.getMessage();
            showError(errorMsg);
            LOGGER.log(Level.SEVERE, errorMsg, e);
        }
    }

    private void modifierReservation() {
        Reservation selected = view.getReservationSelectionnee();
        if (selected == null) {
            showWarning("⚠️ Veuillez sélectionner une réservation à modifier.");
            return;
        }

        try {
            LOGGER.info("Modification de la réservation ID: " + selected.getId_reservation());

            // Récupérer la réservation complète avec tous les détails
            Reservation fullReservation = reservationDAO.getReservationById(selected.getId_reservation());
            if (fullReservation == null) {
                showError("❌ Réservation introuvable dans la base de données.");
                return;
            }

            // Récupération des données de référence
            List<Voyageur> voyageurs = voyageurDAO.getAllVoyageurs();
            List<Trajet> trajets = trajetDAO.getAll();

            // Ouverture du dialogue de modification
            Frame parentFrame = (Frame) SwingUtilities.getWindowAncestor(view);
            ReservationFormDialog dialog = new ReservationFormDialog(parentFrame, voyageurs, trajets, fullReservation);
            dialog.setVisible(true);

            // Traitement du résultat
            if (dialog.isConfirmed()) {
                Reservation modifiedReservation = dialog.getReservation();
                if (modifiedReservation != null) {
                    reservationDAO.updateReservation(modifiedReservation);
                    loadReservations();
                    showSuccess("✅ Réservation modifiée avec succès (ID: " + modifiedReservation.getId_reservation() + ")");
                    LOGGER.info("Réservation modifiée avec succès : " + modifiedReservation.getId_reservation());
                }
            }

        } catch (SQLException e) {
            String errorMsg = "Erreur lors de la modification de la réservation : " + e.getMessage();
            showError(errorMsg);
            LOGGER.log(Level.SEVERE, errorMsg, e);
        } catch (Exception e) {
            String errorMsg = "Erreur inattendue lors de la modification : " + e.getMessage();
            showError(errorMsg);
            LOGGER.log(Level.SEVERE, errorMsg, e);
        }
    }

    private void supprimerReservation() {
        Reservation selected = view.getReservationSelectionnee();
        if (selected == null) {
            showWarning("⚠️ Veuillez sélectionner une réservation à supprimer.");
            return;
        }

        // Confirmation de suppression avec détails
        try {
            Reservation fullReservation = reservationDAO.getReservationById(selected.getId_reservation());
            String confirmMessage = String.format(
                "⚠️ Confirmer la suppression de la réservation ?\n\n" +
                "🆔 ID: %d\n" +
                "👤 Voyageur: %s\n" +
                "🚌 Trajet: %s\n" +
                "📊 Statut: %s\n" +
                "📅 Date: %s\n\n" +
                "⚠️ Cette action est irréversible !",
                fullReservation.getId_reservation(),
                fullReservation.getVoyageurNomComplet(),
                fullReservation.getTrajetDescription(),
                fullReservation.getStatut(),
                fullReservation.getDateReservationFormatted()
            );

            int confirm = JOptionPane.showConfirmDialog(
                view, 
                confirmMessage,
                "🗑️ Confirmation de Suppression", 
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
            );

            if (confirm == JOptionPane.YES_OPTION) {
                LOGGER.info("Suppression confirmée pour la réservation ID: " + selected.getId_reservation());
                
                reservationDAO.deleteReservation(selected.getId_reservation());
                loadReservations();
                showSuccess("✅ Réservation supprimée avec succès (ID: " + selected.getId_reservation() + ")");
                LOGGER.info("Réservation supprimée avec succès : " + selected.getId_reservation());
            } else {
                LOGGER.info("Suppression annulée par l'utilisateur");
            }

        } catch (SQLException e) {
            String errorMsg = "Erreur lors de la suppression de la réservation : " + e.getMessage();
            showError(errorMsg);
            LOGGER.log(Level.SEVERE, errorMsg, e);
        } catch (Exception e) {
            String errorMsg = "Erreur inattendue lors de la suppression : " + e.getMessage();
            showError(errorMsg);
            LOGGER.log(Level.SEVERE, errorMsg, e);
        }
    }

    // Méthodes utilitaires pour l'affichage des messages
    private void showError(String message) {
        SwingUtilities.invokeLater(() -> {
            JOptionPane.showMessageDialog(
                view, 
                message, 
                "❌ Erreur", 
                JOptionPane.ERROR_MESSAGE
            );
        });
    }

    private void showWarning(String message) {
        SwingUtilities.invokeLater(() -> {
            JOptionPane.showMessageDialog(
                view, 
                message, 
                "⚠️ Attention", 
                JOptionPane.WARNING_MESSAGE
            );
        });
    }

    private void showSuccess(String message) {
        SwingUtilities.invokeLater(() -> {
            JOptionPane.showMessageDialog(
                view, 
                message, 
                "✅ Succès", 
                JOptionPane.INFORMATION_MESSAGE
            );
        });
    }

    private void showTemporaryMessage(String message, boolean isError) {
        // Affichage temporaire dans la barre de statut ou console
        LOGGER.info("Message temporaire: " + message);
        
        // Optionnel: Vous pouvez ajouter une barre de statut dans votre vue
        // et l'utiliser ici pour afficher des messages temporaires
    }

    // Méthodes pour la gestion des statistiques (optionnel)
    public void showReservationStats() {
        try {
            List<Reservation> reservations = reservationDAO.getAllReservations();
            
            int total = reservations.size();
            long confirmed = reservations.stream()
                .filter(r -> r.getStatut().toLowerCase().contains("confirmé") || r.getStatut().toLowerCase().contains("confirme"))
                .count();
            long pending = reservations.stream()
                .filter(r -> r.getStatut().toLowerCase().contains("attente"))
                .count();
            long cancelled = reservations.stream()
                .filter(r -> r.getStatut().toLowerCase().contains("annulé") || r.getStatut().toLowerCase().contains("annule"))
                .count();

            String statsMessage = String.format(
                "📊 Statistiques des Réservations\n\n" +
                "📋 Total: %d réservations\n" +
                "✅ Confirmées: %d (%.1f%%)\n" +
                "⏳ En attente: %d (%.1f%%)\n" +
                "❌ Annulées: %d (%.1f%%)",
                total,
                confirmed, total > 0 ? (confirmed * 100.0 / total) : 0,
                pending, total > 0 ? (pending * 100.0 / total) : 0,
                cancelled, total > 0 ? (cancelled * 100.0 / total) : 0
            );

            JOptionPane.showMessageDialog(
                view,
                statsMessage,
                "📊 Statistiques",
                JOptionPane.INFORMATION_MESSAGE
            );

        } catch (Exception e) {
            showError("Erreur lors du calcul des statistiques : " + e.getMessage());
            LOGGER.log(Level.SEVERE, "Erreur calcul statistiques", e);
        }
    }

    // Méthode de nettoyage des ressources
    public void cleanup() {
        try {
            if (reservationDAO != null) {
                // Fermer les connexions si nécessaire
                LOGGER.info("Nettoyage des ressources du contrôleur");
            }
        } catch (Exception e) {
            LOGGER.log(Level.WARNING, "Erreur lors du nettoyage", e);
        }
    }

    // Getters
    @Override
    public JPanel getViewPanel() {
        return view;
    }

    public ReservationEmployeView getView() {
        return view;
    }

    public ReservationDAO getReservationDAO() {
        return reservationDAO;
    }

    // Méthode pour rafraîchir la vue depuis l'extérieur
    public void refreshView() {
        loadReservations();
    }

    // Méthode pour sélectionner une réservation par ID
    public void selectReservationById(int reservationId) {
        SwingUtilities.invokeLater(() -> {
            JTable table = view.getTable();
            for (int i = 0; i < table.getRowCount(); i++) {
                if ((Integer) table.getValueAt(i, 0) == reservationId) {
                    table.setRowSelectionInterval(i, i);
                    table.scrollRectToVisible(table.getCellRect(i, 0, true));
                    break;
                }
            }
        });
    }
}