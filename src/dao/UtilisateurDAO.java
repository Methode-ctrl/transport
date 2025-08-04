package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Utilisateur;
import connexion.DbConnection;

public class UtilisateurDAO {

    // Vérifie les identifiants de connexion
    public Utilisateur verifierLogin(String username, String password, String role) {
        String sql = "SELECT * FROM utilisateurs WHERE username = ? AND password = ? AND role = ?";
        
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, username);
            stmt.setString(2, password);
            stmt.setString(3, role);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Utilisateur(
                        rs.getInt("id"),  // <- corrigé ici
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("role")
                    );
                }
            }

        } catch (SQLException e) {
            System.err.println("❌ Erreur lors de la vérification du login : " + e.getMessage());
        }

        return null;
    }

    // Récupère tous les utilisateurs (partie admin)
    public List<Utilisateur> getTousUtilisateurs() {
        List<Utilisateur> utilisateurs = new ArrayList<>();
        String sql = "SELECT * FROM utilisateurs";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Utilisateur utilisateur = new Utilisateur(
                    rs.getInt("id"),  // <- corrigé ici aussi
                    rs.getString("username"),
                    rs.getString("password"),
                    rs.getString("role")
                );
                utilisateurs.add(utilisateur);
            }

        } catch (SQLException e) {
            System.err.println("❌ Erreur lors de la récupération des utilisateurs : " + e.getMessage());
        }

        return utilisateurs;
    }

    public Utilisateur login(String username, String password) {
     // TODO Auto-generated method stub
     throw new UnsupportedOperationException("Unimplemented method 'login'");
    }

    public void supprimer(long id) {
     // TODO Auto-generated method stub
     throw new UnsupportedOperationException("Unimplemented method 'supprimer'");
    }

    public List<Utilisateur> getAll() {
     // TODO Auto-generated method stub
     throw new UnsupportedOperationException("Unimplemented method 'getAll'");
    }
}
