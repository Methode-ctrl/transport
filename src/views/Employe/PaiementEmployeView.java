package views.Employe;

import controller.Employe.PaiementEmployeController;
import model.Paiement;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class PaiementEmployeView extends JPanel {
    private JTable table;
    private DefaultTableModel model;
    private JButton btnAdd, btnEdit, btnDelete;
    private PaiementEmployeController controller;
    private JTextField searchField; // Champ de recherche
    private JButton searchButton;   // Bouton de recherche

    public PaiementEmployeView() {
        setLayout(new BorderLayout());
        setBackground(new Color(245, 250, 255));

        // Panneau de recherche
        JPanel searchPanel = new JPanel(new FlowLayout());
        searchField = new JTextField(15);
        searchButton = new JButton("🔍 Rechercher Client");
        searchPanel.add(new JLabel("Rechercher par Nom/ID :"));
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        add(searchPanel, BorderLayout.NORTH);

        // Table avec colonnes
        model = new DefaultTableModel(new String[]{"ID", "Montant", "Date de Paiement", "ID Réservation"}, 0);
        table = new JTable(model);
        table.setRowHeight(25);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Boutons
        JPanel panelBtns = new JPanel();
        panelBtns.setBackground(new Color(220, 230, 240));

        btnAdd = new JButton("Ajouter");
        btnEdit = new JButton("Modifier");
        btnDelete = new JButton("Supprimer");

        panelBtns.add(btnAdd);
        panelBtns.add(btnEdit);
        panelBtns.add(btnDelete);
        add(panelBtns, BorderLayout.SOUTH);

        // Contrôleur
        controller = new PaiementEmployeController(this);

        // Ajouter les écouteurs
        searchButton.addActionListener(e -> controller.rechercherClient());
    }

    // Mettre à jour le tableau
    public void setPaiements(List<Paiement> paiements) {
        model.setRowCount(0);
        for (Paiement p : paiements) {
            model.addRow(new Object[]{
                p.getId_paiement(),
                p.getMontant(),
                new java.text.SimpleDateFormat("yyyy-MM-dd").format(p.getDate_paiement()),
                p.getId_reservation()
            });
        }
    }

    // Récupérer le paiement sélectionné
    public Paiement getSelectedPaiement() {
        int row = table.getSelectedRow();
        if (row == -1) return null;
        return new Paiement(
            (int) model.getValueAt(row, 0),
            Double.parseDouble(model.getValueAt(row, 1).toString()),
            java.sql.Date.valueOf(model.getValueAt(row, 2).toString()),
            (int) model.getValueAt(row, 3)
        );
    }

    // Récupérer l'ID du paiement sélectionné
    public int getSelectedPaiementId() {
        int row = table.getSelectedRow();
        if (row == -1) return -1;
        return (int) model.getValueAt(row, 0);
    }

    // Accesseurs pour les boutons
    public JButton getBtnAjouter() { return btnAdd; }
    public JButton getBtnModifier() { return btnEdit; }
    public JButton getBtnSupprimer() { return btnDelete; }

    // Getter pour le champ de recherche
    public String getSearchText() {
        return searchField.getText().trim();
    }
}
