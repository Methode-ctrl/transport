package controller.Employe;

import dao.HoraireDAO;
import model.Horaire;
import views.Employe.HorairesEmployeView;

import javax.swing.*;
import java.util.List;

public class HoraireEmployeController {

    private final HoraireDAO horaireDAO;
    private HorairesEmployeView view;
    private Long employeId; // ID de l'employé connecté

    public HoraireEmployeController() {
        this.horaireDAO = new HoraireDAO();
        initController();
    }

    public HoraireEmployeController(Long employeId) {
        this.horaireDAO = new HoraireDAO();
        this.employeId = employeId;
        initController();
    }

    private void initController() {
        List<Horaire> horaires = loadHoraires();
        this.view = new HorairesEmployeView(horaires);
        
        // Ajouter les listeners
        view.getBtnRafraichir().addActionListener(e -> refreshHoraireList());
        
        // Double-clic pour voir les détails
        setupTableDoubleClick();
    }

    private void setupTableDoubleClick() {
        // Cette méthode peut être étendue pour ajouter des fonctionnalités
        // comme l'affichage de détails supplémentaires lors du double-clic
    }

    private List<Horaire> loadHoraires() {
        try {
            List<Horaire> allHoraires = horaireDAO.getAllHoraires();
            
            // Si un employé spécifique est connecté, filtrer ses horaires
            if (employeId != null) {
                return allHoraires.stream()
                    .filter(h -> h.getIdEmploye() == employeId)
                    .collect(java.util.stream.Collectors.toList());
            }
            
            return allHoraires;
        } catch (Exception e) {
            showErrorMessage("Erreur lors du chargement des horaires: " + e.getMessage());
            return new java.util.ArrayList<>();
        }
    }

    public JPanel getView() {
        return view;
    }

    public void refreshHoraireList() {
        try {
            List<Horaire> horaires = loadHoraires();
            view.majHoraires(horaires);
            showInfoMessage("Liste des horaires mise à jour !");
        } catch (Exception e) {
            showErrorMessage("Erreur lors de la mise à jour: " + e.getMessage());
        }
    }

    public void setEmployeId(Long employeId) {
        this.employeId = employeId;
        refreshHoraireList();
    }

    private void showInfoMessage(String message) {
        JOptionPane.showMessageDialog(view, message, "Information", JOptionPane.INFORMATION_MESSAGE);
    }

    private void showErrorMessage(String message) {
        JOptionPane.showMessageDialog(view, message, "Erreur", JOptionPane.ERROR_MESSAGE);
    }

    // Méthodes utilitaires pour d'éventuelles extensions
    public void exportHoraires() {
        // Fonctionnalité d'export (CSV, PDF, etc.)
        showInfoMessage("Fonctionnalité d'export à implémenter");
    }

    public void printHoraires() {
        // Fonctionnalité d'impression
        showInfoMessage("Fonctionnalité d'impression à implémenter");
    }
}