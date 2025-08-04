package dao;

import model.Ticket;
import model.Trajet;
import connexion.DbConnection;

import java.sql.*;
import java.util.*;

public class TicketDAO {
    private Connection conn;

    public TicketDAO() {
        try {
            this.conn = DbConnection.getConnection();
        } catch (Exception e) {
            System.err.println("Erreur de connexion à la base de données: " + e.getMessage());
            this.conn = null;
        }
    }

    public List<Ticket> getAllTickets() throws SQLException {
        List<Ticket> list = new ArrayList<>();
        String sql = "SELECT * FROM tickets";

        try (Connection conn = DbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Ticket t = new Ticket(
                        rs.getInt("id_ticket"),
                        rs.getString("numero"),
                        rs.getDouble("prix"),
                        rs.getDate("date_emission"),
                        rs.getInt("id_reservation")
                );
                list.add(t);
            }
        } catch (SQLException e) {
            System.err.println("Erreur lors de la récupération des tickets: " + e.getMessage());
            throw e;
        }

        return list;
    }

    public void addTicket(Ticket t) throws SQLException {
        if (conn == null) {
            throw new SQLException("Connexion à la base de données non disponible");
        }

        String sql = "INSERT INTO tickets (numero, prix, date_emission, id_reservation) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, t.getNumero());
            ps.setDouble(2, t.getPrix());
            ps.setDate(3, new java.sql.Date(t.getDate_emission().getTime()));
            ps.setInt(4, t.getId_reservation());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Erreur lors de l'ajout du ticket: " + e.getMessage());
            throw e;
        }
    }

    public void updateTicket(Ticket t) throws SQLException {
        if (conn == null) {
            throw new SQLException("Connexion à la base de données non disponible");
        }

        String sql = "UPDATE tickets SET numero = ?, prix = ?, date_emission = ?, id_reservation = ? WHERE id_ticket = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, t.getNumero());
            ps.setDouble(2, t.getPrix());
            ps.setDate(3, new java.sql.Date(t.getDate_emission().getTime()));
            ps.setInt(4, t.getId_reservation());
            ps.setInt(5, t.getId_ticket());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Erreur lors de la mise à jour du ticket: " + e.getMessage());
            throw e;
        }
    }

    public void deleteTicket(int id) throws SQLException {
        if (conn == null) {
            throw new SQLException("Connexion à la base de données non disponible");
        }

        String sql = "DELETE FROM tickets WHERE id_ticket = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Erreur lors de la suppression du ticket: " + e.getMessage());
            throw e;
        }
    }

    public Ticket getTicketById(int id) throws SQLException {
        if (conn == null) {
            throw new SQLException("Connexion à la base de données non disponible");
        }

        String sql = "SELECT * FROM tickets WHERE id_ticket = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Ticket(
                            rs.getInt("id_ticket"),
                            rs.getString("numero"),
                            rs.getDouble("prix"),
                            rs.getDate("date_emission"),
                            rs.getInt("id_reservation")
                    );
                }
            }
        } catch (SQLException e) {
            System.err.println("Erreur lors de la récupération du ticket: " + e.getMessage());
            throw e;
        }

        return null;
    }

    public static void insert(Trajet trajet) {
     // TODO Auto-generated method stub
     throw new UnsupportedOperationException("Unimplemented method 'insert'");
    }
}
