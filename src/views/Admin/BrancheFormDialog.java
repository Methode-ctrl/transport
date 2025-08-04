package views.Admin;

import model.Branche;

import javax.swing.*;
import java.awt.*;

public class BrancheFormDialog extends JDialog {
    private JTextField txtNom = new JTextField(20);
    private JTextField txtAdresse = new JTextField(20);
    private JTextField txtIdAgence = new JTextField(20);
    private boolean confirmed = false;

    public BrancheFormDialog(Frame parent, String title, Branche branche) {
        super(parent, title, true);
        setLayout(new GridLayout(0, 2, 10, 10));
        setSize(350, 200);
        setLocationRelativeTo(parent);

        add(new JLabel("Nom :"));
        add(txtNom);

        add(new JLabel("Adresse :"));
        add(txtAdresse);

        add(new JLabel("ID Agence :"));
        add(txtIdAgence);

        if (branche != null) {
            txtNom.setText(branche.getNom());
            txtAdresse.setText(branche.getAdresse());
            txtIdAgence.setText(String.valueOf(branche.getIdAgence()));
        }

        JButton btnValider = new JButton("Valider");
        JButton btnAnnuler = new JButton("Annuler");

        btnValider.addActionListener(e -> {
            confirmed = true;
            dispose();
        });

        btnAnnuler.addActionListener(e -> dispose());

        add(btnValider);
        add(btnAnnuler);
    }

    public boolean isConfirmed() {
        return confirmed;
    }

    public Branche getBranche() {
        String nom = txtNom.getText();
        String adresse = txtAdresse.getText();
        long idAgence = Long.parseLong(txtIdAgence.getText());
        return new Branche(nom, adresse, idAgence);
    }
}

