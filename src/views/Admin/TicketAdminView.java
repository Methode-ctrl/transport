package views.Admin;

import model.Ticket;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class TicketAdminView extends JPanel {
    private JTable table;
    private DefaultTableModel tableModel;
    private List<Ticket> tickets;

    public TicketAdminView(List<Ticket> tickets) {
        this.tickets = tickets != null ? tickets : new java.util.ArrayList<>();
        setLayout(new BorderLayout());
        initComponents();
        populateTable();
    }

    private void initComponents() {
        // Titre
        JLabel titleLabel = new JLabel("📊 Gestion des Tickets - Vue Admin", SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(titleLabel, BorderLayout.NORTH);

        // Tableau
        String[] columns = {"ID", "Numéro", "Prix (FCFA)", "Date Émission", "ID Réservation"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Lecture seule pour l'admin
            }
        };
        
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setRowHeight(25);
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));
        
        // Configuration des colonnes
        table.getColumnModel().getColumn(0).setPreferredWidth(50);  // ID
        table.getColumnModel().getColumn(1).setPreferredWidth(100); // Numéro
        table.getColumnModel().getColumn(2).setPreferredWidth(120); // Prix
        table.getColumnModel().getColumn(3).setPreferredWidth(150); // Date
        table.getColumnModel().getColumn(4).setPreferredWidth(120); // ID Réservation

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Liste des Tickets"));
        add(scrollPane, BorderLayout.CENTER);

        // Panel d'informations
        JPanel infoPanel = new JPanel(new FlowLayout());
        JLabel infoLabel = new JLabel("👁️ Mode consultation - " + tickets.size() + " ticket(s)");
        infoLabel.setFont(new Font("SansSerif", Font.ITALIC, 12));
        infoPanel.add(infoLabel);
        add(infoPanel, BorderLayout.SOUTH);
    }

    private void populateTable() {
        tableModel.setRowCount(0); // Vider le tableau
        
        for (Ticket ticket : tickets) {
            Object[] row = {
                ticket.getId_ticket(),
                ticket.getNumero(),
                String.format("%.2f", ticket.getPrix()),
                ticket.getDate_emission() != null ? ticket.getDate_emission().toString() : "N/A",
                ticket.getId_reservation()
            };
            tableModel.addRow(row);
        }
        
        // Actualiser l'affichage
        table.revalidate();
        table.repaint();
    }

    public Ticket getSelectedTicket() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0 && selectedRow < tickets.size()) {
            return tickets.get(selectedRow);
        }
        return null;
    }

    public void refreshData(List<Ticket> newTickets) {
        this.tickets = newTickets != null ? newTickets : new java.util.ArrayList<>();
        populateTable();
        
        // Mettre à jour le compteur
        Component[] components = ((JPanel)getComponent(2)).getComponents();
        if (components.length > 0 && components[0] instanceof JLabel) {
            ((JLabel)components[0]).setText("👁️ Mode consultation - " + tickets.size() + " ticket(s)");
        }
    }
}