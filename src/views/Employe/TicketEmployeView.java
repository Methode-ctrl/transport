package views.Employe;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import model.Ticket;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.List;

public class TicketEmployeView extends JPanel {
    private JButton btnAjouter, btnModifier, btnSupprimer, btnExport, btnImprimer;
    private JTable table;
    private DefaultTableModel tableModel;
    private List<Ticket> tickets;

    public TicketEmployeView(List<Ticket> tickets) {
        this.tickets = tickets != null ? tickets : new java.util.ArrayList<>();
        setLayout(new BorderLayout());
        initUI();
        populateTable();
    }

    private void initUI() {
        // Titre
        JLabel titleLabel = new JLabel("🎫 Gestion des Tickets - Employé", SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(titleLabel, BorderLayout.NORTH);

        // Panel des boutons
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        
        btnAjouter = createButton("➕ Ajouter", new Color(46, 125, 50));
        btnModifier = createButton("✏️ Modifier", new Color(255, 152, 0));
        btnSupprimer = createButton("🗑️ Supprimer", new Color(244, 67, 54));
        btnExport = createButton("📤 Exporter", new Color(63, 81, 181));
        btnImprimer = createButton("🖨️ Imprimer", new Color(96, 125, 139));

        topPanel.add(btnAjouter);
        topPanel.add(btnModifier);
        topPanel.add(btnSupprimer);
        topPanel.add(Box.createHorizontalStrut(20)); // Espacement
        topPanel.add(btnExport);
        topPanel.add(btnImprimer);
        
        add(topPanel, BorderLayout.SOUTH);

        // Tableau
        String[] columns = {"ID", "Numéro", "Prix (FCFA)", "Date Émission", "ID Réservation"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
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
    }

    private JButton createButton(String text, Color backgroundColor) {
        JButton button = new JButton(text);
        button.setBackground(backgroundColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setFont(new Font("SansSerif", Font.BOLD, 12));
        button.setPreferredSize(new Dimension(120, 35));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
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
        
        table.revalidate();
        table.repaint();
    }

    // Méthodes pour lier des actions
    public void onAjouter(ActionListener listener) { 
        btnAjouter.addActionListener(listener); 
    }
    
    public void onModifier(ActionListener listener) { 
        btnModifier.addActionListener(listener); 
    }
    
    public void onSupprimer(ActionListener listener) { 
        btnSupprimer.addActionListener(listener); 
    }
    
    public void onExporter(ActionListener listener) { 
        btnExport.addActionListener(listener); 
    }
    
    public void onImprimer(ActionListener listener) { 
        btnImprimer.addActionListener(listener); 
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
    }

    public int getSelectedRowIndex() {
        return table.getSelectedRow();
    }

    public void setSelectedRow(int row) {
        if (row >= 0 && row < table.getRowCount()) {
            table.setRowSelectionInterval(row, row);
        }
    }
}