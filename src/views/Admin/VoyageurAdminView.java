package views.Admin;

import controller.VoyageurController;
import model.Voyageur;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.List;

public class VoyageurAdminView extends JPanel {
    private JTable table;
    private DefaultTableModel model;
    private VoyageurController controller;

    public VoyageurAdminView() {
        setLayout(new BorderLayout());

        // Titre
        JLabel titleLabel = new JLabel("Liste des Voyageurs");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 22));
        titleLabel.setHorizontalAlignment(JLabel.CENTER);
        add(titleLabel, BorderLayout.NORTH);

        // Table
        model = new DefaultTableModel(new Object[]{"ID", "Nom", "Prénom", "Email", "Téléphone"}, 0);
        table = new JTable(model);
        table.setRowHeight(25);
        table.setFont(new Font("SansSerif", Font.PLAIN, 14));

        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("SansSerif", Font.BOLD, 14));
        header.setBackground(new Color(93, 173, 226));
        header.setForeground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Liste des voyageurs"));
        add(scrollPane, BorderLayout.CENTER);

        // Boutons
        JPanel panelButtons = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        JButton btnAjouter = new JButton("➕ Ajouter");
        JButton btnModifier = new JButton("✏️ Modifier");
        JButton btnSupprimer = new JButton("🗑️ Supprimer");

        panelButtons.add(btnAjouter);
        panelButtons.add(btnModifier);
        panelButtons.add(btnSupprimer);
        add(panelButtons, BorderLayout.SOUTH);

        // Contrôleur
        controller = new VoyageurController(this);
        controller.chargerVoyageurs();

        // Événements
        btnAjouter.addActionListener(e -> controller.ajouterVoyageur());

        btnModifier.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row != -1) {
                Voyageur v = getVoyageurFromRow(row);
                controller.modifierVoyageur(v);
            } else {
                JOptionPane.showMessageDialog(this, "Sélectionnez un voyageur à modifier.", "Attention", JOptionPane.WARNING_MESSAGE);
            }
        });

        btnSupprimer.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row != -1) {
                int confirm = JOptionPane.showConfirmDialog(this,
                        "Voulez-vous vraiment supprimer ce voyageur ?",
                        "Confirmation",
                        JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    Long id = Long.parseLong(table.getValueAt(row, 0).toString());
                    controller.supprimerVoyageur(id);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Sélectionnez un voyageur à supprimer.", "Attention", JOptionPane.WARNING_MESSAGE);
            }
        });
    }

    public void afficherVoyageurs(List<Voyageur> voyageurs) {
        model.setRowCount(0); // vider
        for (Voyageur v : voyageurs) {
            model.addRow(new Object[]{
                v.getIdVoyageur(),
                v.getNom(),
                v.getPrenom(),
                v.getEmail(),
                v.getTelephone()
            });
        }
    }

   private Voyageur getVoyageurFromRow(int row) {
    Voyageur v = new Voyageur();

    Object idObj = table.getValueAt(row, 0);
    if (idObj != null) {
        v.setIdVoyageur(Long.parseLong(idObj.toString()));
    } else {
        System.err.println("Erreur : ID voyageur null à la ligne " + row);
    }

    Object nomObj = table.getValueAt(row, 1);
    v.setNom(nomObj != null ? nomObj.toString() : "");

    Object prenomObj = table.getValueAt(row, 2);
    v.setPrenom(prenomObj != null ? prenomObj.toString() : "");

    Object emailObj = table.getValueAt(row, 3);
    v.setEmail(emailObj != null ? emailObj.toString() : "");

    Object telObj = table.getValueAt(row, 4);
    v.setTelephone(telObj != null ? telObj.toString() : "");

    return v;
}

}
