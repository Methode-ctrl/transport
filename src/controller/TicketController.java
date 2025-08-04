package controller;

import dao.TicketDAO;
import model.Ticket;
import views.Employe.TicketEmployeView;
import views.Admin.TicketAdminView;
import views.Employe.TicketFormDialog;

import javax.swing.*;
import java.sql.Connection;
import java.util.List;
import java.util.ArrayList;

public class TicketController {
    private TicketDAO dao;
    private JFrame parent;
    private boolean isAdmin;
    private JPanel viewPanel;
    private TicketEmployeView employeView;
    private TicketAdminView adminView;

    public TicketController(Connection conn, JFrame parent, boolean isAdmin) {
        this.dao = new TicketDAO();  // DAO gère sa propre connexion maintenant
        this.parent = parent;
        this.isAdmin = isAdmin;
        loadView();
    }

    public TicketController(JFrame parent, boolean isAdmin) {
        this.dao = new TicketDAO();
        this.parent = parent;
        this.isAdmin = isAdmin;
        loadView();
    }

    private void loadView() {
        try {
            List<Ticket> tickets = dao.getAllTickets();
            if (tickets == null) {
                tickets = new ArrayList<>();
            }

            if (isAdmin) {
                adminView = new TicketAdminView(tickets);
                this.viewPanel = adminView;
            } else {
                employeView = new TicketEmployeView(tickets);

                // Associer les événements
                employeView.onAjouter(e -> ajouterTicket());
                employeView.onModifier(e -> modifierTicket(employeView.getSelectedTicket()));
                employeView.onSupprimer(e -> supprimerTicket(employeView.getSelectedTicket()));
                employeView.onExporter(e -> exporterTickets());
                employeView.onImprimer(e -> imprimerTickets());

                this.viewPanel = employeView;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(parent, 
                "Erreur lors du chargement des tickets: " + e.getMessage(),
                "Erreur", 
                JOptionPane.ERROR_MESSAGE);
            
            // Créer une vue vide en cas d'erreur
            List<Ticket> emptyList = new ArrayList<>();
            if (isAdmin) {
                adminView = new TicketAdminView(emptyList);
                this.viewPanel = adminView;
            } else {
                employeView = new TicketEmployeView(emptyList);
                setupEmployeViewEvents();
                this.viewPanel = employeView;
            }
        }
    }

    private void setupEmployeViewEvents() {
        if (employeView != null) {
            employeView.onAjouter(e -> ajouterTicket());
            employeView.onModifier(e -> modifierTicket(employeView.getSelectedTicket()));
            employeView.onSupprimer(e -> supprimerTicket(employeView.getSelectedTicket()));
            employeView.onExporter(e -> exporterTickets());
            employeView.onImprimer(e -> imprimerTickets());
        }
    }

    public JPanel getViewPanel() {
        return viewPanel;
    }

    public void ajouterTicket() {
        TicketFormDialog dialog = new TicketFormDialog(parent, false);
        dialog.setVisible(true);
        
        if (dialog.isConfirmed()) {
            Ticket newTicket = dialog.getTicket();
            if (newTicket != null) {
                try {
                    dao.addTicket(newTicket);
                    JOptionPane.showMessageDialog(parent, 
                        "✅ Ticket ajouté avec succès!",
                        "Succès", 
                        JOptionPane.INFORMATION_MESSAGE);
                    refreshView();
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(parent, 
                        "❌ Erreur lors de l'ajout du ticket:\n" + e.getMessage(),
                        "Erreur", 
                        JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }

    public void modifierTicket(Ticket ticket) {
        if (ticket == null) {
            JOptionPane.showMessageDialog(parent, 
                "⚠️ Veuillez sélectionner un ticket à modifier!",
                "Aucune sélection", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        TicketFormDialog dialog = new TicketFormDialog(parent, true);
        dialog.setTicket(ticket); // Pré-remplir les champs
        dialog.setVisible(true);

        if (dialog.isConfirmed()) {
            Ticket modifiedTicket = dialog.getTicket();
            if (modifiedTicket != null) {
                try {
                    modifiedTicket.setId_ticket(ticket.getId_ticket()); // Conserver l'ID original
                    dao.updateTicket(modifiedTicket);
                    JOptionPane.showMessageDialog(parent, 
                        "✅ Ticket modifié avec succès!",
                        "Succès", 
                        JOptionPane.INFORMATION_MESSAGE);
                    refreshView();
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(parent, 
                        "❌ Erreur lors de la modification du ticket:\n" + e.getMessage(),
                        "Erreur", 
                        JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }

    public void supprimerTicket(Ticket ticket) {
        if (ticket == null) {
            JOptionPane.showMessageDialog(parent, 
                "⚠️ Veuillez sélectionner un ticket à supprimer!",
                "Aucune sélection", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(parent, 
            "🗑️ Êtes-vous sûr de vouloir supprimer ce ticket?\n\n" +
            "Numéro: " + ticket.getNumero() + "\n" +
            "Prix: " + ticket.getPrix() + " FCFA\n" +
            "Date: " + ticket.getDate_emission() + "\n\n" +
            "Cette action est irréversible!",
            "Confirmation de suppression", 
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE);

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                dao.deleteTicket(ticket.getId_ticket());
                JOptionPane.showMessageDialog(parent, 
                    "✅ Ticket supprimé avec succès!",
                    "Succès", 
                    JOptionPane.INFORMATION_MESSAGE);
                refreshView();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(parent, 
                    "❌ Erreur lors de la suppression du ticket:\n" + e.getMessage(),
                    "Erreur", 
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public void exporterTickets() {
        try {
            List<Ticket> tickets = dao.getAllTickets();
            if (tickets == null || tickets.isEmpty()) {
                JOptionPane.showMessageDialog(parent, 
                    "⚠️ Aucun ticket à exporter!",
                    "Export impossible", 
                    JOptionPane.WARNING_MESSAGE);
                return;
            }

            // Pour l'instant, simulation de l'export
            StringBuilder csvContent = new StringBuilder();
            csvContent.append("ID,Numéro,Prix,Date Émission,ID Réservation\n");
            
            for (Ticket ticket : tickets) {
                csvContent.append(ticket.getId_ticket()).append(",")
                          .append(ticket.getNumero()).append(",")
                          .append(ticket.getPrix()).append(",")
                          .append(ticket.getDate_emission()).append(",")
                          .append(ticket.getId_reservation()).append("\n");
            }

            // Afficher un aperçu de l'export
            JTextArea textArea = new JTextArea(csvContent.toString());
            textArea.setEditable(false);
            textArea.setFont(new java.awt.Font("Monospaced", java.awt.Font.PLAIN, 12));
            
            JScrollPane scrollPane = new JScrollPane(textArea);
            scrollPane.setPreferredSize(new java.awt.Dimension(500, 300));
            
            JOptionPane.showMessageDialog(parent, scrollPane, 
                "📤 Aperçu Export CSV - " + tickets.size() + " tickets", 
                JOptionPane.INFORMATION_MESSAGE);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(parent, 
                "❌ Erreur lors de l'export:\n" + e.getMessage(),
                "Erreur d'export", 
                JOptionPane.ERROR_MESSAGE);
        }
    }

    public void imprimerTickets() {
        try {
            List<Ticket> tickets = dao.getAllTickets();
            if (tickets == null || tickets.isEmpty()) {
                JOptionPane.showMessageDialog(parent, 
                    "⚠️ Aucun ticket à imprimer!",
                    "Impression impossible", 
                    JOptionPane.WARNING_MESSAGE);
                return;
            }

            // Simulation d'un rapport d'impression
            StringBuilder printContent = new StringBuilder();
            printContent.append("=".repeat(60)).append("\n");
            printContent.append("           RAPPORT DES TICKETS\n");
            printContent.append("=".repeat(60)).append("\n");
            printContent.append("Date d'impression: ").append(java.time.LocalDateTime.now()).append("\n");
            printContent.append("Nombre total de tickets: ").append(tickets.size()).append("\n\n");

            double totalMontant = 0;
            for (Ticket ticket : tickets) {
                printContent.append("Ticket #").append(ticket.getNumero()).append("\n");
                printContent.append("  Prix: ").append(ticket.getPrix()).append(" FCFA\n");
                printContent.append("  Date: ").append(ticket.getDate_emission()).append("\n");
                printContent.append("  Réservation: ").append(ticket.getId_reservation()).append("\n");
                printContent.append("-".repeat(40)).append("\n");
                totalMontant += ticket.getPrix();
            }

            printContent.append("\nMONTANT TOTAL: ").append(String.format("%.2f", totalMontant)).append(" FCFA\n");
            printContent.append("=".repeat(60));

            JTextArea textArea = new JTextArea(printContent.toString());
            textArea.setEditable(false);
            textArea.setFont(new java.awt.Font("Monospaced", java.awt.Font.PLAIN, 11));
            
            JScrollPane scrollPane = new JScrollPane(textArea);
            scrollPane.setPreferredSize(new java.awt.Dimension(600, 400));
            
            JOptionPane.showMessageDialog(parent, scrollPane, 
                "🖨️ Aperçu Impression - Rapport des Tickets", 
                JOptionPane.INFORMATION_MESSAGE);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(parent, 
                "❌ Erreur lors de l'impression:\n" + e.getMessage(),
                "Erreur d'impression", 
                JOptionPane.ERROR_MESSAGE);
        }
    }

    private void refreshView() {
        try {
            List<Ticket> tickets = dao.getAllTickets();
            if (tickets == null) {
                tickets = new ArrayList<>();
            }

            if (isAdmin && adminView != null) {
                adminView.refreshData(tickets);
            } else if (!isAdmin && employeView != null) {
                employeView.refreshData(tickets);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(parent, 
                "❌ Erreur lors de la mise à jour de la vue:\n" + e.getMessage(),
                "Erreur de rafraîchissement", 
                JOptionPane.ERROR_MESSAGE);
        }
    }

    // Méthodes utilitaires
    public List<Ticket> getAllTickets() {
        try {
            return dao.getAllTickets();
        } catch (Exception e) {
            System.err.println("Erreur lors de la récupération des tickets: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public Ticket getTicketById(int id) {
        try {
            return dao.getTicketById(id);
        } catch (Exception e) {
            System.err.println("Erreur lors de la récupération du ticket: " + e.getMessage());
            return null;
        }
    }
}