package views.Admin;

import model.Trajet;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class TrajetAdminView extends JPanel {
    JTable table;
    DefaultTableModel model;
    JButton btnAjouter, btnModifier, btnSupprimer;

    public TrajetAdminView() {
        setLayout(new BorderLayout());

        // CORRECTION: Ajouter les colonnes Date et Heure
        model = new DefaultTableModel(new Object[]{"ID", "Départ", "Arrivée", "Date", "Heure", "Agence"}, 0);
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel panel = new JPanel();
        btnAjouter = new JButton("Ajouter");
        btnModifier = new JButton("Modifier");
        btnSupprimer = new JButton("Supprimer");

        panel.add(btnAjouter);
        panel.add(btnModifier);
        panel.add(btnSupprimer);
        add(panel, BorderLayout.SOUTH);
    }

    public void setTrajets(List<Trajet> trajets) {
        model.setRowCount(0);
        for (Trajet t : trajets) {
            // CORRECTION: Ajouter toutes les données dans le tableau
            model.addRow(new Object[]{
                t.getIdTrajet(), 
                t.getVilleDepart(), 
                t.getVilleArrivee(),
                t.getDateDepart() != null ? t.getDateDepart().toString() : "",
                t.getHeureDepart() != null ? t.getHeureDepart().toString() : ""
            });
        }
    }

    public JTable getTable() {
        return table;
    }

    public JButton getBtnAjouter() {
        return btnAjouter;
    }

    public JButton getBtnModifier() {
        return btnModifier;
    }

    public JButton getBtnSupprimer() {
        return btnSupprimer;
    }
}