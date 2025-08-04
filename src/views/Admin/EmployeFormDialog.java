package views.Admin;

import model.Employe;

import javax.swing.*;
import java.awt.*;

public class EmployeFormDialog extends JDialog {
    private JTextField txtNom, txtPrenom, txtTelephone, txtEmail;
    private JComboBox<String> cmbPoste;
    private JTextField txtIdAgence;
    private boolean saved = false;

    public EmployeFormDialog(Frame parent, String title) {
        super(parent, title, true);
        setSize(400, 300);
        setLocationRelativeTo(parent);
        setLayout(new GridLayout(7, 2, 5, 5));

        txtNom = new JTextField();
        txtPrenom = new JTextField();
        cmbPoste = new JComboBox<>(new String[]{"agent", "chauffeur", "controleur", "caissier"});
        txtTelephone = new JTextField();
        txtEmail = new JTextField();
        txtIdAgence = new JTextField();

        add(new JLabel("Nom :"));
        add(txtNom);
        add(new JLabel("Prénom :"));
        add(txtPrenom);
        add(new JLabel("Poste :"));
        add(cmbPoste);
        add(new JLabel("Téléphone :"));
        add(txtTelephone);
        add(new JLabel("Email :"));
        add(txtEmail);
        add(new JLabel("ID Agence :"));
        add(txtIdAgence);

        JButton btnSave = new JButton("Enregistrer");
        btnSave.addActionListener(e -> {
            saved = true;
            setVisible(false);
        });
        add(new JLabel());
        add(btnSave);
    }

    public void setEmploye(Employe e) {
        txtNom.setText(e.getNom());
        txtPrenom.setText(e.getPrenom());
        cmbPoste.setSelectedItem(e.getPoste());
        txtTelephone.setText(e.getTelephone());
        txtEmail.setText(e.getEmail());
        txtIdAgence.setText(String.valueOf(e.getId_agence()));
    }

    public Employe getEmploye() {
        Employe e = new Employe();
        e.setNom(txtNom.getText());
        e.setPrenom(txtPrenom.getText());
        e.setPoste((String) cmbPoste.getSelectedItem());
        e.setTelephone(txtTelephone.getText());
        e.setEmail(txtEmail.getText());
        e.setId_agence(Integer.parseInt(txtIdAgence.getText()));
        return e;
    }

    public boolean isSaved() {
        return saved;
    }
}
