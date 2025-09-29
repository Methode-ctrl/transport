package views.Admin;

import model.Paiement;
import dao.PaiementDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class PaiementAdminListView extends JPanel {

    private JTable table;
    private DefaultTableModel model;

    public PaiementAdminListView() {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        model = new DefaultTableModel(new Object[]{"ID", "Montant", "Date de Reservation", "Réservation"}, 0);
        table = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        loadPaiements();
    }

    private void loadPaiements() {
        List<Paiement> paiements = PaiementDAO.getAll();  // Assure-toi que cette méthode existe et fonctionne
        if (paiements != null) {
            for (Paiement p : paiements) {
                model.addRow(new Object[]{
                        p.getId_paiement(),
                        p.getMontant(),
                        p.getDate_paiement(),
                        p.getId_reservation()
                });
            }
        } else {
            JOptionPane.showMessageDialog(this, "Aucun paiement trouvé.", "Info", JOptionPane.INFORMATION_MESSAGE);
        }
    }
}
