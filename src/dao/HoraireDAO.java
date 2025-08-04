package dao;

import connexion.DbConnection;
import model.Horaire;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class HoraireDAO {

    public void ajouterHoraire(Horaire h) {
        String sql = "INSERT INTO horaires (id_employe, id_trajet, date_depart, heure_depart) VALUES (?, ?, ?, ?)";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, h.getIdEmploye());
            stmt.setLong(2, h.getIdTrajet());
            stmt.setString(3, h.getDateDepart());
            stmt.setString(4, h.getHeureDepart());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Horaire> getAllHoraires() {
        List<Horaire> horaires = new ArrayList<>();
        String sql = """
            SELECT h.id_horaire, h.id_employe, h.id_trajet, h.date_depart, h.heure_depart,
                   e.nom, e.prenom,
                   t.ville_depart, t.ville_arrivee
            FROM horaires h
            LEFT JOIN employes e ON h.id_employe = e.id_employe
            LEFT JOIN trajets t ON h.id_trajet = t.id_trajet
            ORDER BY h.date_depart, h.heure_depart
            """;
        
        try (Connection conn = DbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                horaires.add(new Horaire(
                        rs.getLong("id_horaire"),
                        rs.getLong("id_employe"),
                        rs.getLong("id_trajet"),
                        rs.getString("date_depart"),
                        rs.getString("heure_depart"),
                        rs.getString("nom"),
                        rs.getString("prenom"),
                        rs.getString("ville_depart"),
                        rs.getString("ville_arrivee")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return horaires;
    }

    public void supprimerHoraire(long id) {
        String sql = "DELETE FROM horaires WHERE id_horaire=?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void modifierHoraire(Horaire h) {
        String sql = "UPDATE horaires SET id_employe=?, id_trajet=?, date_depart=?, heure_depart=? WHERE id_horaire=?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, h.getIdEmploye());
            stmt.setLong(2, h.getIdTrajet());
            stmt.setString(3, h.getDateDepart());
            stmt.setString(4, h.getHeureDepart());
            stmt.setLong(5, h.getIdHoraire());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Méthodes utilitaires pour les formulaires
    public List<Object[]> getAllEmployes() {
        List<Object[]> employes = new ArrayList<>();
        String sql = "SELECT id_employe, CONCAT(prenom, ' ', nom) as nom_complet FROM employes ORDER BY nom, prenom";
        
        try (Connection conn = DbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                employes.add(new Object[]{
                    rs.getLong("id_employe"),
                    rs.getString("nom_complet")
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return employes;
    }

    public List<Object[]> getAllTrajets() {
        List<Object[]> trajets = new ArrayList<>();
        String sql = "SELECT id_trajet, CONCAT(ville_depart, ' → ', ville_arrivee) as trajet_complet FROM trajets ORDER BY ville_depart, ville_arrivee";
        
        try (Connection conn = DbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                trajets.add(new Object[]{
                    rs.getLong("id_trajet"),
                    rs.getString("trajet_complet")
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return trajets;
    }

    public Horaire getHoraireById(long id) {
        String sql = """
            SELECT h.id_horaire, h.id_employe, h.id_trajet, h.date_depart, h.heure_depart,
                   e.nom, e.prenom,
                   t.ville_depart, t.ville_arrivee
            FROM horaires h
            LEFT JOIN employes e ON h.id_employe = e.id_employe
            LEFT JOIN trajets t ON h.id_trajet = t.id_trajet
            WHERE h.id_horaire = ?
            """;
        
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return new Horaire(
                        rs.getLong("id_horaire"),
                        rs.getLong("id_employe"),
                        rs.getLong("id_trajet"),
                        rs.getString("date_depart"),
                        rs.getString("heure_depart"),
                        rs.getString("nom"),
                        rs.getString("prenom"),
                        rs.getString("ville_depart"),
                        rs.getString("ville_arrivee")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}