package controller.Admin;

import dao.BrancheDAO;
import model.Branche;
import views.Admin.BrancheAdminView;
import views.Admin.BrancheFormDialog;

import javax.swing.*;


public class BrancheAdminController {
    private final BrancheDAO dao;
    private final BrancheAdminView view;

    public BrancheAdminController() {
        this.dao = new BrancheDAO();
        this.view = new BrancheAdminView(this, dao.getAllBranches());
    }

    public JPanel getView() {
        return view;
    }

    public void ajouterBranche() {
        BrancheFormDialog dialog = new BrancheFormDialog(null, "Ajouter une Branche", null);
        dialog.setVisible(true);
        if (dialog.isConfirmed()) {
            dao.ajouterBranche(dialog.getBranche());
            view.setData(dao.getAllBranches());
        }
    }

    public void modifierBranche(Branche branche) {
        if (branche == null) {
            JOptionPane.showMessageDialog(null, "Veuillez sélectionner une branche.");
            return;
        }

        BrancheFormDialog dialog = new BrancheFormDialog(null, "Modifier la Branche", branche);
        dialog.setVisible(true);
        if (dialog.isConfirmed()) {
            Branche updated = dialog.getBranche();
            updated.setIdBranche(branche.getIdBranche());
            dao.modifierBranche(updated);
            view.setData(dao.getAllBranches());
        }
    }

    public void supprimerBranche(Branche branche) {
        if (branche == null) {
            JOptionPane.showMessageDialog(null, "Veuillez sélectionner une branche.");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(null, "Confirmer la suppression ?", "Confirmation", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            dao.supprimerBranche(branche.getIdBranche());
            view.setData(dao.getAllBranches());
        }
    }
}

