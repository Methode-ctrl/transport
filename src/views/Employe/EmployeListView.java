package views.Employe;

import dao.EmployeDAO;
import model.Employe;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class EmployeListView extends JPanel {
    private JTable table;
    private DefaultTableModel tableModel;

    public EmployeListView() {
        setLayout(new BorderLayout());
        tableModel = new DefaultTableModel(new Object[]{"ID", "Nom", "Prénom", "Poste", "Téléphone", "Email"}, 0);
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        try {
            EmployeDAO dao = new EmployeDAO();
            List<Employe> list = dao.getAllEmployes();
            for (Employe e : list) {
                tableModel.addRow(new Object[]{
                    e.getId_agence(), e.getNom(), e.getPrenom(), e.getPoste(), e.getTelephone(), e.getEmail()
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erreur chargement employés : " + e.getMessage());
        }
    }
}
