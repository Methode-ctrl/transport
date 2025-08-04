package controller.Admin;

import dao.EmployeDAO;
import model.Employe;
import views.Admin.EmployeAdminView;
import views.Admin.EmployeFormDialog;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import java.sql.SQLException;
import java.util.List;

public class EmployeAdminController {
    private EmployeDAO dao;
    private EmployeAdminView view;

    public EmployeAdminController(EmployeAdminView view) {
        this.view = view;
        try {
            dao = new EmployeDAO();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(view, "Erreur DAO : " + e.getMessage());
        }
    }

    public void loadEmployes() {
        try {
            List<Employe> list = dao.getAllEmployes();
            DefaultTableModel model = view.getTableModel();
            model.setRowCount(0);
            for (Employe e : list) {
                model.addRow(new Object[]{e.getId_employe(), e.getNom(), e.getPrenom(), e.getPoste(), e.getTelephone(), e.getEmail(), e.getId_agence()});
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(view, "Erreur chargement employés : " + e.getMessage());
        }
    }

    public void ajouterEmploye() {
        EmployeFormDialog dialog = new EmployeFormDialog(null, "Ajouter Employé");
        dialog.setVisible(true);
        if (dialog.isSaved()) {
            try {
                dao.addEmploye(dialog.getEmploye());
                loadEmployes();
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(view, "Erreur ajout : " + e.getMessage());
            }
        }
    }

    public void modifierEmploye() {
        int row = view.getTable().getSelectedRow();
        if (row >= 0) {
            Employe e = new Employe();
            e.setId_employe((int) view.getTableModel().getValueAt(row, 0));
            e.setNom((String) view.getTableModel().getValueAt(row, 1));
            e.setPrenom((String) view.getTableModel().getValueAt(row, 2));
            e.setPoste((String) view.getTableModel().getValueAt(row, 3));
            e.setTelephone((String) view.getTableModel().getValueAt(row, 4));
            e.setEmail((String) view.getTableModel().getValueAt(row, 5));
            e.setId_agence((int) view.getTableModel().getValueAt(row, 6));

            EmployeFormDialog dialog = new EmployeFormDialog(null, "Modifier Employé");
            dialog.setEmploye(e);
            dialog.setVisible(true);
            if (dialog.isSaved()) {
                Employe updated = dialog.getEmploye();
                updated.setId_employe(e.getId_employe());
                try {
                    dao.updateEmploye(updated);
                    loadEmployes();
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(view, "Erreur modification : " + ex.getMessage());
                }
            }
        } else {
            JOptionPane.showMessageDialog(view, "Sélectionnez un employé à modifier.");
        }
    }

    public void supprimerEmploye() {
        int row = view.getTable().getSelectedRow();
        if (row >= 0) {
            int id = (int) view.getTableModel().getValueAt(row, 0);
            int confirm = JOptionPane.showConfirmDialog(view, "Confirmer la suppression ?", "Supprimer", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                try {
                    dao.deleteEmploye(id);
                    loadEmployes();
                } catch (SQLException e) {
                    JOptionPane.showMessageDialog(view, "Erreur suppression : " + e.getMessage());
                }
            }
        } else {
            JOptionPane.showMessageDialog(view, "Sélectionnez un employé à supprimer.");
        }
    }
}
