package controller.Admin;

import dao.TicketDAO;
import model.Ticket;
import views.Admin.TicketAdminView;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class TicketAdminController {
    private TicketDAO dao;
    private TicketAdminView view;
    private JFrame parent;

    public TicketAdminController() {
        this.dao = new TicketDAO();
    }

    public TicketAdminController(JFrame parent) {
        this.dao = new TicketDAO();
        this.parent = parent;
    }

    public JPanel createView() {
        try {
            List<Ticket> tickets = dao.getAllTickets();
            if (tickets == null) {
                tickets = new ArrayList<>();
            }
            view = new TicketAdminView(tickets);
            return view;
        } catch (Exception e) {
            if (parent != null) {
                JOptionPane.showMessageDialog(parent, 
                    "Erreur lors du chargement des tickets: " + e.getMessage(),
                    "Erreur", 
                    JOptionPane.ERROR_MESSAGE);
            }
            // Retourner une vue vide en cas d'erreur
            view = new TicketAdminView(new ArrayList<>());
            return view;
        }
    }

    public List<Ticket> getAllTickets() {
        try {
            List<Ticket> tickets = dao.getAllTickets();
            return tickets != null ? tickets : new ArrayList<>();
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

    public void refreshView() {
        if (view != null) {
            try {
                List<Ticket> tickets = dao.getAllTickets();
                view.refreshData(tickets != null ? tickets : new ArrayList<>());
            } catch (Exception e) {
                System.err.println("Erreur lors du rafraîchissement: " + e.getMessage());
                view.refreshData(new ArrayList<>());
            }
        }
    }

    public TicketAdminView getAdminView() {
        return view;
    }

    public int getTotalTickets() {
        try {
            List<Ticket> tickets = dao.getAllTickets();
            return tickets != null ? tickets.size() : 0;
        } catch (Exception e) {
            return 0;
        }
    }

    public double getTotalRevenue() {
        try {
            List<Ticket> tickets = dao.getAllTickets();
            if (tickets == null) return 0.0;
            
            return tickets.stream()
                         .mapToDouble(Ticket::getPrix)
                         .sum();
        } catch (Exception e) {
            return 0.0;
        }
    }
}