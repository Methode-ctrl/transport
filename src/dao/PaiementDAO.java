package dao;

import model.Paiement;
import connexion.DbConnection;

import java.sql.*;
import java.util.*;

public class PaiementDAO {
    private static Connection conn;

    static {
        try {
            conn = DbConnection.getConnection();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Récupère tous les paiements de la base de données
    public static List<Paiement> getAll() {
        List<Paiement> list = new ArrayList<>();
        String sql = "SELECT * FROM paiements";

        try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Paiement paiement = new Paiement(
                    rs.getInt("id_paiement"),
                    rs.getDouble("montant"),
                    rs.getDate("date_paiement"),
                    rs.getInt("id_reservation")
                );
                list.add(paiement);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    // Ajouter un paiement
    public void addPaiement(Paiement p) {
        String sql = "INSERT INTO paiements (montant, date_paiement, id_reservation) VALUES (?, ?, ?)";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDouble(1, p.getMontant());
            ps.setDate(2, new java.sql.Date(p.getDate_paiement().getTime()));
            ps.setInt(4, p.getId_reservation());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Mettre à jour un paiement
    public void updatePaiement(Paiement p) {
        String sql = "UPDATE paiements SET montant = ?, date_paiement = ?, id_reservation = ? WHERE id_paiement = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDouble(1, p.getMontant());
            ps.setDate(2, new java.sql.Date(p.getDate_paiement().getTime()));
            ps.setInt(4, p.getId_reservation());
            ps.setInt(5, p.getId_paiement());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Supprimer un paiement
    public void deletePaiement(int id) {
        String sql = "DELETE FROM paiements WHERE id_paiement = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Paiement> getAllPaiements() {
     // TODO Auto-generated method stub
     throw new UnsupportedOperationException("Unimplemented method 'getAllPaiements'");
    }
}
