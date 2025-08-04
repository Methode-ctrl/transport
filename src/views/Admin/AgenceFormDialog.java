package views.Admin;

import model.Agence;

import javax.swing.*;
import java.awt.*;

/**
 * Boîte de dialogue pour ajouter / modifier une agence.
 * Utilisation :
 *   AgenceFormDialog dlg = new AgenceFormDialog(parent, agenceExistanteOuNull);
 *   if (dlg.showDialog()) {
 *       Agence a = dlg.getAgence(); // objet prêt à être persisté
 *   }
 */
public class AgenceFormDialog extends JDialog {

    /* Champs de saisie */
    private final JTextField txtNom       = new JTextField(20);
    private final JTextField txtAdresse   = new JTextField(20);
    private final JTextField txtTelephone = new JTextField(20);

    /* Résultat */
    private boolean confirmed = false;
    private Agence agence;

    /* ========================================================== */
    /*                   Constructeur                              */
    /* ========================================================== */
    public AgenceFormDialog(Window parent, Agence agenceExistante) {
        super(parent, "Formulaire Agence", ModalityType.APPLICATION_MODAL);
        this.agence = agenceExistante;   // peut être null (ajout)

        buildForm();
        fillIfEdit();
        pack();
        setLocationRelativeTo(parent);
    }

    /* ========================================================== */
    /*                    Contenu form                             */
    /* ========================================================== */
    private void buildForm() {
        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints gc = new GridBagConstraints();
        gc.insets = new Insets(5,5,5,5);
        gc.fill = GridBagConstraints.HORIZONTAL;

        String[] labels = {"Nom :", "Adresse :", "Téléphone :"};
        JTextField[] fields = {txtNom, txtAdresse, txtTelephone};

        for (int i = 0; i < labels.length; i++) {
            gc.gridx = 0; gc.gridy = i;
            form.add(new JLabel(labels[i]), gc);
            gc.gridx = 1; gc.gridy = i;
            form.add(fields[i], gc);
        }

        /* Boutons */
        JButton btnOK  = new JButton("Valider");
        JButton btnAnn = new JButton("Annuler");

        btnOK .addActionListener(e -> onValidate());
        btnAnn.addActionListener(e -> onCancel());

        JPanel btns = new JPanel();
        btns.add(btnOK); btns.add(btnAnn);

        /* Layout général */
        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(form, BorderLayout.CENTER);
        getContentPane().add(btns, BorderLayout.SOUTH);
    }

    /** Pré‑remplit les champs si on édite une agence existante */
    private void fillIfEdit() {
        if (agence != null) {
            txtNom.setText(agence.getNom());
            txtAdresse.setText(agence.getAdresse());
            txtTelephone.setText(agence.getTelephone());
        }
    }

    /* ========================================================== */
    /*                    Gestion des boutons                      */
    /* ========================================================== */
    private void onValidate() {
        if (txtNom.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Le nom est obligatoire.");
            return;
        }

        if (agence == null) { // création
            agence = new Agence();
        }
        agence.setNom(txtNom.getText().trim());
        agence.setAdresse(txtAdresse.getText().trim());
        agence.setTelephone(txtTelephone.getText().trim());

        confirmed = true;
        dispose();
    }

    private void onCancel() {
        confirmed = false;
        dispose();
    }

    /* ========================================================== */
    /*           Méthodes appelées depuis AccueilAdminView        */
    /* ========================================================== */

    /** Ouvre la boîte et retourne true si l’utilisateur a validé */
    public boolean showDialog() {
        setVisible(true);      // modal : bloque jusqu’à dispose()
        return confirmed;
    }

    /** Récupère l’agence créée ou modifiée (null si annulé) */
    public Agence getAgence() {
        return agence;
    }
}
