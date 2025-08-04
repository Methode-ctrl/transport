package dao;

import connexion.DbConnection;
import model.Agence;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AgenceDAO {

    public List<Agence> getAll() {
        List<Agence> agences = new ArrayList<>();
        String sql = "SELECT * FROM agences";

        try (Connection conn = DbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                agences.add(new Agence(
                    rs.getInt("id_agence"),  // ✅ Correction ici
                    rs.getString("nom"),
                    rs.getString("adresse"),
                    rs.getString("telephone")
                ));
            }

        } catch (SQLException e) {
            System.err.println("Erreur lors de la récupération des agences : " + e.getMessage());
        }

        return agences;
    }

    public void ajouter(Agence agence) {
        String sql = "INSERT INTO agences (nom, adresse, telephone) VALUES (?, ?, ?)";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, agence.getNom());
            stmt.setString(2, agence.getAdresse());
            stmt.setString(3, agence.getTelephone());
            stmt.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Erreur lors de l'ajout d'une agence : " + e.getMessage());
        }
    }

    public void supprimer(int id) {
        String sql = "DELETE FROM agences WHERE id_agence = ?";  // ✅ Correction ici

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Erreur lors de la suppression de l'agence : " + e.getMessage());
        }
    }

    public void modifier(Agence agence) {
        String sql = "UPDATE agences SET nom = ?, adresse = ?, telephone = ? WHERE id_agence = ?";  // ✅ Correction ici

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, agence.getNom());
            stmt.setString(2, agence.getAdresse());
            stmt.setString(3, agence.getTelephone());
            stmt.setInt(4, agence.getId());
            stmt.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Erreur lors de la modification de l'agence : " + e.getMessage());
        }
    }

    public List<Agence> getAllAgences() {
     // TODO Auto-generated method stub
     throw new UnsupportedOperationException("Unimplemented method 'getAllAgences'");
    }
}
