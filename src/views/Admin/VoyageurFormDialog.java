package views.Admin;

import model.Voyageur;

import javax.swing.*;
import java.awt.*;

public class VoyageurFormDialog extends JDialog {
    private JTextField tfNom, tfPrenom, tfEmail, tfTelephone;
    private boolean saved = false;
    private Voyageur voyageur;

    public VoyageurFormDialog(Voyageur v) {
        this.voyageur = v;
        setTitle(v == null ? "Ajouter Voyageur" : "Modifier Voyageur");
        setModal(true);
        setSize(400, 300);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(5, 2, 10, 10));

        add(new JLabel("Nom:"));
        tfNom = new JTextField();
        add(tfNom);

        add(new JLabel("Prénom:"));
        tfPrenom = new JTextField();
        add(tfPrenom);

        add(new JLabel("Email:"));
        tfEmail = new JTextField();
        add(tfEmail);

        add(new JLabel("Téléphone:"));
        tfTelephone = new JTextField();
        add(tfTelephone);

        JButton btnSave = new JButton("💾 Enregistrer");
        JButton btnCancel = new JButton("❌ Annuler");

        add(btnSave);
        add(btnCancel);

        if (v != null) {
            tfNom.setText(v.getNom());
            tfPrenom.setText(v.getPrenom());
            tfEmail.setText(v.getEmail());
            tfTelephone.setText(v.getTelephone());
        }

        btnSave.addActionListener(e -> {
            if (tfNom.getText().isEmpty() || tfPrenom.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Tous les champs sont requis.");
                return;
            }
            saved = true;
            if (voyageur == null) {
                voyageur = new Voyageur();
            }
            voyageur.setNom(tfNom.getText());
            voyageur.setPrenom(tfPrenom.getText());
            voyageur.setEmail(tfEmail.getText());
            voyageur.setTelephone(tfTelephone.getText());
            dispose();
        });

        btnCancel.addActionListener(e -> dispose());
    }

    public boolean isSaved() {
        return saved;
    }

    public Voyageur getVoyageur() {
        return voyageur;
    }
}
