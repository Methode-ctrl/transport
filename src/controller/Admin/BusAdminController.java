package controller.Admin;

import dao.BusDAO;
import dao.AgenceDAO;
import dao.EmployeDAO;
import model.Bus;
import views.Admin.BusAdminView;
import views.Admin.BusFormDialog;

import javax.swing.*;
import java.sql.SQLException;
import java.util.List;
import java.util.stream.Collectors;

public class BusAdminController {
    private BusAdminView view;
    private BusDAO busDAO;
    private AgenceDAO agenceDAO;
    private EmployeDAO employeDAO;

    public BusAdminController(BusAdminView view) {
        this.view = view;
        try {
            busDAO = new BusDAO();
            agenceDAO = new AgenceDAO();
            employeDAO = new EmployeDAO();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(view, "Erreur DB: " + e.getMessage());
        }
    }

    public void loadBuses() {
        try {
            List<Bus> list = busDAO.getAll();
            view.setBusList(list);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(view, "Erreur chargement: " + e.getMessage());
        }
    }

    public void ajouterBus() {
        BusFormDialog form = new BusFormDialog(null, "Ajouter Bus",
            getEmployeIds(), getAgenceIds());
        form.setVisible(true);
        if (form.isConfirmed()) {
            try {
                busDAO.add(form.getBus());
                loadBuses();
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(view, "Erreur ajout: " + e.getMessage());
            }
        }
    }

    public void modifierBus() {
        Bus selected = view.getSelectedBus();
        if (selected == null) {
            JOptionPane.showMessageDialog(view, "Sélectionnez un bus !");
            return;
        }
        BusFormDialog form = new BusFormDialog(null, "Modifier Bus",
            getEmployeIds(), getAgenceIds());
        form.fillForm(selected);
        form.setVisible(true);
        if (form.isConfirmed()) {
            Bus updated = form.getBus();
            updated.setId(selected.getId());
            try {
                busDAO.update(updated);
                loadBuses();
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(view, "Erreur modification: " + e.getMessage());
            }
        }
    }

    public void supprimerBus() {
        int id = view.getSelectedBusId();
        if (id == -1) {
            JOptionPane.showMessageDialog(view, "Sélectionnez un bus !");
            return;
        }
        try {
            busDAO.delete(id);
            loadBuses();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(view, "Erreur suppression: " + e.getMessage());
        }
    }

    private List<Integer> getAgenceIds() {
        try {
            return agenceDAO.getAll().stream().map(a -> a.getId()).collect(Collectors.toList());
        } catch (Exception e) {
            return List.of();
        }
    }

    private List<Integer> getEmployeIds() {
        try {
            return employeDAO.getAllEmployes().stream().map(e -> e.getId_employe()).collect(Collectors.toList());
        } catch (SQLException e) {
            return List.of();
        }
    }
}
