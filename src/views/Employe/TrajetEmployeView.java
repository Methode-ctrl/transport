package views.Employe;

import model.Trajet;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class TrajetEmployeView extends JPanel {
    private JTable table;
    private DefaultTableModel model;

    public TrajetEmployeView() {
        setLayout(new BorderLayout());

        model = new DefaultTableModel(new Object[]{"ID", "Départ", "Arrivée", "Date", "Heure", "Agence"}, 0) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);
    }

    public void setTrajets(List<Trajet> trajets) {
        model.setRowCount(0);
        for (Trajet t : trajets) {
            model.addRow(new Object[]{
                t.getIdTrajet(),
                t.getVilleDepart(),
                t.getVilleArrivee(),
                t.getDateDepart(),
                t.getHeureDepart()
            });
        }
    }
}
