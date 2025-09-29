package dao;

import connexion.DbConnection;
import model.Trajet;

import java.sql.*;
// import java.time.LocalDate;
// import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class TrajetDAO {

    public boolean insert(Trajet t) {
        String sql = "INSERT INTO trajets (ville_depart, ville_arrivee, date_depart, heure_depart, id_agence) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, t.getVilleDepart());
            pstmt.setString(2, t.getVilleArrivee());
            pstmt.setDate(3, t.getDateDepart() != null ? Date.valueOf(t.getDateDepart()) : null);
            pstmt.setTime(4, t.getHeureDepart() != null ? Time.valueOf(t.getHeureDepart()) : null);
            pstmt.setLong(5, t.getId_agence());

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace(); // Remplacez par un logger si possible
        }
        return false;
    }

    public boolean update(Trajet t) {
        String sql = "UPDATE trajets SET ville_depart = ?, ville_arrivee = ?, date_depart = ?, heure_depart = ?, id_agence = ? WHERE id_trajet = ?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, t.getVilleDepart());
            pstmt.setString(2, t.getVilleArrivee());
            pstmt.setDate(3, t.getDateDepart() != null ? Date.valueOf(t.getDateDepart()) : null);
            pstmt.setTime(4, t.getHeureDepart() != null ? Time.valueOf(t.getHeureDepart()) : null);
            pstmt.setLong(5, t.getId_agence());
            pstmt.setInt(6, t.getIdTrajet());

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace(); // Remplacez par un logger si possible
        }
        return false;
    }

    public boolean delete(int idTrajet) {
        String sql = "DELETE FROM trajets WHERE id_trajet = ?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, idTrajet);
            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace(); // Remplacez par un logger si possible
        }
        return false;
    }

    public Trajet getById(int id) {
        Trajet trajet = null;
        String sql = "SELECT * FROM trajets WHERE id_trajet = ?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    trajet = new Trajet(
                        rs.getInt("id_trajet"),
                        rs.getString("ville_depart"),
                        rs.getString("ville_arrivee"),
                        rs.getDate("date_depart") != null ? rs.getDate("date_depart").toLocalDate() : null,
                        rs.getTime("heure_depart") != null ? rs.getTime("heure_depart").toLocalTime() : null,
                        rs.getLong("id_agence")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace(); // Remplacez par un logger si possible
        }
        return trajet;
    }

    public List<Trajet> getAll() {
        List<Trajet> list = new ArrayList<>();
        String sql = "SELECT * FROM trajets";
        try (Connection conn = DbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Trajet t = new Trajet(
                    rs.getInt("id_trajet"),
                    rs.getString("ville_depart"),
                    rs.getString("ville_arrivee"),
                    rs.getDate("date_depart") != null ? rs.getDate("date_depart").toLocalDate() : null,
                    rs.getTime("heure_depart") != null ? rs.getTime("heure_depart").toLocalTime() : null,
                    rs.getLong("id_agence")
                );
                list.add(t);
            }
        } catch (SQLException e) {
            e.printStackTrace(); // Remplacez par un logger si possible
        }
        return list;
    }

    public boolean exists(int idTrajet) {
        String sql = "SELECT COUNT(*) FROM trajets WHERE id_trajet = ?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, idTrajet);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }

        } catch (SQLException e) {
            e.printStackTrace(); // Remplacez par un logger si possible
        }
        return false;
    }
}