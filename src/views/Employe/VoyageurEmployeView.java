package views.Employe;

import controller.VoyageurController;
import model.Voyageur;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class VoyageurEmployeView extends JPanel {
    private JTable table;
    private DefaultTableModel model;
    private VoyageurController controller;

    public VoyageurEmployeView() {
        setLayout(new BorderLayout());

        model = new DefaultTableModel(new Object[]{"ID", "Nom", "Prénom", "Email", "Téléphone"}, 0);
        table = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        JPanel panelButtons = new JPanel();
        JButton btnAjouter = new JButton("➕ Ajouter");
        JButton btnModifier = new JButton("✏️ Modifier");

        panelButtons.add(btnAjouter);
        panelButtons.add(btnModifier);

        add(panelButtons, BorderLayout.SOUTH);

        controller = new VoyageurController(this);
        controller.chargerVoyageurs();

        btnAjouter.addActionListener(e -> controller.ajouterVoyageur());

        btnModifier.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row != -1) {
                Voyageur v = getVoyageurFromRow(row);
                controller.modifierVoyageur(v);
            } else {
                JOptionPane.showMessageDialog(this, "Sélectionnez un voyageur à modifier.");
            }
        });
    }

    public void afficherVoyageurs(List<Voyageur> voyageurs) {
        model.setRowCount(0);
        for (Voyageur v : voyageurs) {
            model.addRow(new Object[]{v.getIdVoyageur(), v.getNom(), v.getPrenom(), v.getEmail(), v.getTelephone()});
        }
    }

    private Voyageur getVoyageurFromRow(int row) {
        Voyageur v = new Voyageur();
        v.setIdVoyageur(Long.parseLong(table.getValueAt(row, 0).toString()));
        v.setNom(table.getValueAt(row, 1).toString());
        v.setPrenom(table.getValueAt(row, 2).toString());
        v.setEmail(table.getValueAt(row, 3).toString());
        v.setTelephone(table.getValueAt(row, 4).toString());
        return v;
    }
}
