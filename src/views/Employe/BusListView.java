package views.Employe;

import dao.BusDAO;
import model.Bus;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class BusListView extends JPanel {
    public BusListView() {
        setLayout(new BorderLayout());

        DefaultTableModel model = new DefaultTableModel(new Object[]{"ID", "Plaque", "Modèle", "ID Employé", "ID Agence"}, 0);
        JTable table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        try {
            BusDAO dao = new BusDAO();
            List<Bus> list = dao.getAll();
            for (Bus b : list) {
                model.addRow(new Object[]{
                    b.getId(), b.getNumeroPlaque(), b.getModele(), b.getIdEmploye(), b.getIdAgence()
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erreur chargement: " + e.getMessage());
        }
    }
}
