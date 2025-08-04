// package views;

// import model.Voyageur;

// import javax.swing.*;
// import javax.swing.table.DefaultTableModel;
// import java.awt.*;
// import java.util.List;

// public class VoyageurView extends JPanel {
//     public JTable table;
//     private DefaultTableModel tableModel;
//     public JTextField nomField, prenomField, emailField, telephoneField;
//     public JButton ajouterButton, modifierButton, supprimerButton;

//     public VoyageurView() {
//         setLayout(new BorderLayout());

//         // === Formulaire ===
//         JPanel formPanel = new JPanel(new GridLayout(6, 2, 10, 10));
//         formPanel.setBorder(BorderFactory.createTitledBorder("Informations Voyageur"));

//         formPanel.add(new JLabel("Nom :"));
//         nomField = new JTextField();
//         formPanel.add(nomField);

//         formPanel.add(new JLabel("Prénom :"));
//         prenomField = new JTextField();
//         formPanel.add(prenomField);

//         formPanel.add(new JLabel("Email :"));
//         emailField = new JTextField();
//         formPanel.add(emailField);

//         formPanel.add(new JLabel("Téléphone :"));
//         telephoneField = new JTextField();
//         formPanel.add(telephoneField);

//         ajouterButton = new JButton("Ajouter");
//         modifierButton = new JButton("Modifier");
//         supprimerButton = new JButton("Supprimer");

//         formPanel.add(ajouterButton);
//         formPanel.add(modifierButton);
//         //formPanel.add(supprimerButton);
        
//         // === Tableau ===
//         tableModel = new DefaultTableModel(new Object[]{"ID", "Nom", "Prénom", "Email", "Téléphone"}, 0);
//         table = new JTable(tableModel);
//         JScrollPane scrollPane = new JScrollPane(table);
        
//         //Bas de page
//         JPanel south = new JPanel(new FlowLayout(FlowLayout.RIGHT));
//         south.add(supprimerButton);

//         add(formPanel, BorderLayout.NORTH);
//         add(scrollPane, BorderLayout.CENTER);
//         add(south, BorderLayout.SOUTH);
//     }

//     // === Rafraîchir les données du tableau ===
//     public void setVoyageurs(List<Voyageur> voyageurs) {
//         tableModel.setRowCount(0); // Clear
//         for (Voyageur v : voyageurs) {
//             tableModel.addRow(new Object[]{
//                 v.getId(),
//                 v.getNom(),
//                 v.getPrenom(),
//                 v.getEmail(),
//                 v.getTelephone()
//             });
//         }
//     }

//     // === Obtenir l'ID du voyageur sélectionné ===
//     public int getSelectedVoyageurId() {
//         int row = table.getSelectedRow();
//         if (row == -1) return -1;
//         return (int) tableModel.getValueAt(row, 0);
//     }

//     // === Effacer le formulaire ===
//     public void clearForm() {
//         nomField.setText("");
//         prenomField.setText("");
//         emailField.setText("");
//         telephoneField.setText("");
//         table.clearSelection();
//     }

//     // === Remplir le formulaire à partir du tableau ===
//     public void remplirFormDepuisTable() {
//         int row = table.getSelectedRow();
//         if (row != -1) {
//             nomField.setText(tableModel.getValueAt(row, 1).toString());
//             prenomField.setText(tableModel.getValueAt(row, 2).toString());
//             emailField.setText(tableModel.getValueAt(row, 3).toString());
//             telephoneField.setText(tableModel.getValueAt(row, 4).toString());
//         }
//     }
// }
