package dao;

import connexion.DbConnection;
import model.Branche;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BrancheDAO {

    public void ajouterBranche(Branche branche) {
        String sql = "INSERT INTO branches (nom, adresse, id_agence) VALUES (?, ?, ?)";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, branche.getNom());
            stmt.setString(2, branche.getAdresse());
            stmt.setLong(3, branche.getIdAgence());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Branche> getAllBranches() {
        List<Branche> branches = new ArrayList<>();
        String sql = "SELECT * FROM branches";
        try (Connection conn = DbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                branches.add(new Branche(
                    rs.getLong("id_branche"),
                    rs.getString("nom"),
                    rs.getString("adresse"),
                    rs.getLong("id_agence")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return branches;
    }

    public void supprimerBranche(long id) {
        String sql = "DELETE FROM branches WHERE id_branche=?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void modifierBranche(Branche branche) {
        String sql = "UPDATE branches SET nom=?, adresse=?, id_agence=? WHERE id_branche=?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, branche.getNom());
            stmt.setString(2, branche.getAdresse());
            stmt.setLong(3, branche.getIdAgence());
            stmt.setLong(4, branche.getIdBranche());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Branche> getAll() {

        List<Branche> branches = new ArrayList<>();
        String sql = "SELECT * FROM branches";
        try (Connection conn = DbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                branches.add(new Branche(
                    rs.getLong("id_branche"),
                    rs.getString("nom"),
                    rs.getString("adresse"),
                    rs.getLong("id_agence")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return branches;
    }
}
