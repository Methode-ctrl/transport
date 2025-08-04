package controller.Employe;

import dao.EmployeDAO;
import dao.IncidentDAO;
import model.Incident;
import views.Employe.IncidentEmployeFormDialog;
import views.Employe.IncidentEmployeView;

import javax.swing.*;
import java.sql.SQLException;
import java.util.List;

public class IncidentEmployeController {
    private IncidentEmployeView view;
    private IncidentDAO incidentDAO;
    private EmployeDAO employeDAO;

    public IncidentEmployeController() {
        try {
            incidentDAO = new IncidentDAO();
            employeDAO = new EmployeDAO();
            view = new IncidentEmployeView(this); // ✅ corriger ici
            afficherIncidents();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erreur DAO : " + e.getMessage());
        }
    }

    public IncidentEmployeView getView() {
        return view;
    }

    public void afficherIncidents() {
        try {
            List<Incident> incidents = incidentDAO.getAllIncidents();
            view.setIncidentData(incidents);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur chargement incidents : " + e.getMessage());
        }
    }

    public void ajouterIncident() {
        try {
            List<Integer> employes = employeDAO.getAllEmployeIds();
            IncidentEmployeFormDialog dialog = new IncidentEmployeFormDialog();
            dialog.setVisible(true);

            if (dialog.isConfirmed()) {
                boolean success = incidentDAO.add(dialog.getIncident());
                if (success) {
                    JOptionPane.showMessageDialog(null, "Incident ajouté avec succès.");
                    afficherIncidents();
                } else {
                    JOptionPane.showMessageDialog(null, "Échec de l'ajout de l'incident.");
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur ajout : " + e.getMessage());
        }
    }

    public void modifierIncident() {
        int id = view.getSelectedIncidentId();
        if (id == -1) {
            JOptionPane.showMessageDialog(null, "Sélectionnez un incident à modifier.");
            return;
        }

        try {
            Incident existing = incidentDAO.getById(id);
            if (existing == null) {
                JOptionPane.showMessageDialog(null, "Incident introuvable.");
                return;
            }

            IncidentEmployeFormDialog dialog = new IncidentEmployeFormDialog();
            dialog.setVisible(true);

            if (dialog.isConfirmed()) {
                Incident updated = dialog.getIncident();
                updated.setId(id);
                boolean success = incidentDAO.update(updated);

                if (success) {
                    JOptionPane.showMessageDialog(null, "Incident modifié avec succès.");
                    afficherIncidents();
                } else {
                    JOptionPane.showMessageDialog(null, "Échec de la modification.");
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur modification : " + e.getMessage());
        }
    }

    public void supprimerIncident() {
        int id = view.getSelectedIncidentId();
        if (id == -1) {
            JOptionPane.showMessageDialog(null, "Sélectionnez un incident à supprimer.");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(null, "Confirmer la suppression ?", "Confirmation", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) return;

        try {
            boolean success = incidentDAO.delete(id);
            if (success) {
                JOptionPane.showMessageDialog(null, "Incident supprimé.");
                afficherIncidents();
            } else {
                JOptionPane.showMessageDialog(null, "Échec de la suppression.");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur suppression : " + e.getMessage());
        }
    }
}
