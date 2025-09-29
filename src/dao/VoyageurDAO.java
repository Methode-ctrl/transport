package dao;

import connexion.DbConnection;
import model.Voyageur;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VoyageurDAO {

    // Récupérer tous les voyageurs
    public List<Voyageur> getAll() {
        List<Voyageur> list = new ArrayList<>();
        String sql = "SELECT * FROM voyageurs";
        try (Connection conn = DbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Voyageur v = new Voyageur();
                v.setIdVoyageur(rs.getLong("id_voyageur"));
                v.setNom(rs.getString("nom"));
                v.setPrenom(rs.getString("prenom"));
                v.setEmail(rs.getString("email"));
                v.setTelephone(rs.getString("telephone"));
                list.add(v);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // Ajouter un voyageur
    public void insert(Voyageur v) {
        String sql = "INSERT INTO voyageurs (nom, prenom, email, telephone) VALUES (?, ?, ?, ?)";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, v.getNom());
            ps.setString(2, v.getPrenom());
            ps.setString(3, v.getEmail());
            ps.setString(4, v.getTelephone());
            ps.executeUpdate();

            try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    v.setIdVoyageur(generatedKeys.getLong(1)); // Récupérer l'ID généré
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Modifier un voyageur
    public void update(Voyageur v) {
        String sql = "UPDATE voyageurs SET nom = ?, prenom = ?, email = ?, telephone = ? WHERE id_voyageur = ?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, v.getNom());
            ps.setString(2, v.getPrenom());
            ps.setString(3, v.getEmail());
            ps.setString(4, v.getTelephone());
            ps.setLong(5, v.getIdVoyageur());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Supprimer un voyageur
    public void delete(Long id) {
        String sql = "DELETE FROM voyageurs WHERE id_voyageur = ?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Récupération par ID
    public Voyageur getById(long id) {
        Voyageur voyageur = null;
        String sql = "SELECT * FROM voyageurs WHERE id_voyageur = ?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    voyageur = new Voyageur();
                    voyageur.setIdVoyageur(rs.getLong("id_voyageur"));
                    voyageur.setNom(rs.getString("nom"));
                    voyageur.setPrenom(rs.getString("prenom"));
                    voyageur.setEmail(rs.getString("email"));
                    voyageur.setTelephone(rs.getString("telephone"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return voyageur;
    }

    // Recherche de voyageur par nom, prénom ou ID
    public List<Voyageur> rechercherVoyageur(String searchText) {
        List<Voyageur> list = new ArrayList<>();
        String sql = "SELECT * FROM voyageurs WHERE nom LIKE ? OR prenom LIKE ? OR id_voyageur = ?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, "%" + searchText + "%");
            stmt.setString(2, "%" + searchText + "%");
            stmt.setLong(3, parseId(searchText)); // Tente de convertir en ID
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Voyageur v = new Voyageur();
                    v.setIdVoyageur(rs.getLong("id_voyageur"));
                    v.setNom(rs.getString("nom"));
                    v.setPrenom(rs.getString("prenom"));
                    v.setEmail(rs.getString("email"));
                    v.setTelephone(rs.getString("telephone"));
                    list.add(v);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    private long parseId(String text) {
        try {
            return Long.parseLong(text);
        } catch (NumberFormatException e) {
            return -1; // Retourne une valeur invalide si ce n'est pas un nombre
        }
    }

    // Méthodes alias pour controller (cohérence)
    public List<Voyageur> getAllVoyageurs() {
        return getAll();
    }

    public void ajouterVoyageur(Voyageur v) {
        insert(v);
    }

    public void modifierVoyageur(Voyageur v) {
        update(v);
    }

    public void supprimerVoyageur(Long id) {
        delete(id);
    }
}