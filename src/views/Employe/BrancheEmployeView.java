
package views.Employe;

import model.Branche;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class BrancheEmployeView extends JPanel {
    private JTable table;
    private DefaultTableModel model;

    public BrancheEmployeView(List<Branche> branches) {
        setLayout(new BorderLayout());
        model = new DefaultTableModel(new String[]{"ID", "Nom", "Adresse", "ID Agence"}, 0);
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        for (Branche b : branches) {
            model.addRow(new Object[]{b.getIdBranche(), b.getNom(), b.getAdresse(), b.getIdAgence()});
        }
    }
}
