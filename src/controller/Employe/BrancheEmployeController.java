package controller.Employe;

import dao.BrancheDAO;
import model.Branche;
import views.Employe.BrancheEmployeView;

import javax.swing.*;
import java.util.List;

public class BrancheEmployeController {
    private final BrancheDAO dao;
    private final BrancheEmployeView view;

    public BrancheEmployeController() {
        this.dao = new BrancheDAO();
        List<Branche> branches = dao.getAllBranches();
        this.view = new BrancheEmployeView(branches);
    }

    public JPanel getView() {
        return view;
    }
}
