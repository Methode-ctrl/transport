package views.Admin;

import model.Incident;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class IncidentAdminListView extends JPanel {

    private JTable table;
    private DefaultTableModel tableModel;

    public IncidentAdminListView(List<Incident> incidents) {
        setLayout(new BorderLayout(10, 10));
        setBorder(new EmptyBorder(20, 20, 20, 20));
        setBackground(Color.WHITE);

        JLabel titleLabel = new JLabel("Liste des Incidents");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        titleLabel.setBorder(new EmptyBorder(10, 10, 20, 10));
        add(titleLabel, BorderLayout.NORTH);

        // Table non modifiable
        tableModel = new DefaultTableModel(new Object[]{"ID", "Type", "Date", "Localisation", "Employé"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);
        table.setRowHeight(28);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        table.setFont(new Font("Arial", Font.PLAIN, 13));

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220)));
        add(scrollPane, BorderLayout.CENTER);

        // Charger les incidents dès la création
        setIncidents(incidents);
    }

    // Permet de charger ou recharger les incidents
   public void setIncidents(List<Incident> incidents) {
    tableModel.setRowCount(0); // Clear
    for (Incident incident : incidents) {
        tableModel.addRow(new Object[]{
            incident.getIdIncident(),
            incident.getTypeIncid(),
            incident.getDateIncid(),
            incident.getLocalisation(),
            incident.getEmploye()
        });
    }
}

}
