package views.Admin;

import model.Bus;

import javax.swing.*;
import java.awt.*;

public class BusFormDialog extends JDialog {
    private JTextField txtPlaque;
    private JComboBox<String> cbModele;
    private JComboBox<Integer> cbEmploye;
    private JComboBox<Integer> cbAgence;
    private boolean confirmed = false;

    public BusFormDialog(JFrame parent, String title, java.util.List<Integer> employeIds, java.util.List<Integer> agenceIds) {
        super(parent, title, true);
        setLayout(new GridLayout(5, 2, 10, 10));

        txtPlaque = new JTextField();
        cbModele = new JComboBox<>(new String[]{"Coaster", "Minibus", "Hyundai", "Toyota"});
        cbEmploye = new JComboBox<>(employeIds.toArray(new Integer[0]));
        cbAgence = new JComboBox<>(agenceIds.toArray(new Integer[0]));

        add(new JLabel("Numéro Plaque:")); add(txtPlaque);
        add(new JLabel("Modèle:")); add(cbModele);
        add(new JLabel("ID Employé:")); add(cbEmploye);
        add(new JLabel("ID Agence:")); add(cbAgence);

        JButton btnOk = new JButton("Valider");
        btnOk.addActionListener(e -> {
            confirmed = true;
            dispose();
        });
        add(btnOk);

        JButton btnCancel = new JButton("Annuler");
        btnCancel.addActionListener(e -> dispose());
        add(btnCancel);

        setSize(400, 300);
        setLocationRelativeTo(parent);
    }

    public boolean isConfirmed() { return confirmed; }

    public Bus getBus() {
        return new Bus(0, (int) cbEmploye.getSelectedItem(), (int) cbAgence.getSelectedItem(),
                txtPlaque.getText(), (String) cbModele.getSelectedItem());
    }

    public void fillForm(Bus bus) {
        txtPlaque.setText(bus.getNumeroPlaque());
        cbModele.setSelectedItem(bus.getModele());
        cbEmploye.setSelectedItem(bus.getIdEmploye());
        cbAgence.setSelectedItem(bus.getIdAgence());
    }
}
