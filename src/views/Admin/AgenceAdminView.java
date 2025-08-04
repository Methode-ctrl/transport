package views.Admin;

import dao.AgenceDAO;
import model.Agence;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class AgenceAdminView extends JPanel {

    private final JTable table;
    private final DefaultTableModel model;
    private final AgenceDAO dao = new AgenceDAO();

    public AgenceAdminView() {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        String[] cols = { "ID", "Nom", "Adresse", "Téléphone" };
        model = new DefaultTableModel(cols, 0);
        table = new JTable(model);
        charger(dao.getAll());

        JButton btnAdd = new JButton("➕ Ajouter");
        JButton btnEdit = new JButton("✏️ Modifier");
        JButton btnDel = new JButton("🗑️ Supprimer");

        JPanel actions = new JPanel(new FlowLayout());
        actions.setOpaque(false);
        actions.add(btnAdd);
        actions.add(btnEdit);
        actions.add(btnDel);

        JLabel title = new JLabel("🛠️ Gestion des Agences", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setBorder(BorderFactory.createEmptyBorder(15, 0, 10, 0));
        title.setForeground(new Color(0, 102, 204));

        add(title, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(actions, BorderLayout.SOUTH);

        btnAdd.addActionListener(e -> ajouter());
        btnEdit.addActionListener(e -> modifier());
        btnDel.addActionListener(e -> supprimer());
    }

    private void charger(List<Agence> list) {
        model.setRowCount(0);
        list.forEach(a -> model.addRow(
                new Object[]{a.getId(), a.getNom(), a.getAdresse(), a.getTelephone()}));
    }

    private void ajouter() {
        AgenceFormDialog dialog = new AgenceFormDialog(null, null);
        if (dialog.showDialog()) {
            dao.ajouter(dialog.getAgence());
            charger(dao.getAll());
        }
    }

    private void modifier() {
        int row = table.getSelectedRow();
        if (row == -1) {
            warn("Sélectionnez une ligne.");
            return;
        }
        Agence a = new Agence(
                (int) model.getValueAt(row, 0),
                (String) model.getValueAt(row, 1),
                (String) model.getValueAt(row, 2),
                (String) model.getValueAt(row, 3));
        AgenceFormDialog d = new AgenceFormDialog(null, a);
        if (d.showDialog()) {
            dao.modifier(d.getAgence());
            charger(dao.getAll());
        }
    }

    private void supprimer() {
        int row = table.getSelectedRow();
        if (row == -1) {
            warn("Sélectionnez une ligne.");
            return;
        }
        if (JOptionPane.showConfirmDialog(this, "Confirmer la suppression ?", "Confirmation",
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            dao.supprimer((int) model.getValueAt(row, 0));
            charger(dao.getAll());
        }
    }

    private void warn(String message) {
        JOptionPane.showMessageDialog(this, message);
    }
}
