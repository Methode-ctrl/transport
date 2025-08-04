package dao;

import connexion.DbConnection;
import model.Employe;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeDAO {
    private Connection conn;

    public EmployeDAO() throws SQLException {
        conn = DbConnection.getConnection();
    }

    public List<Employe> getAllEmployes() throws SQLException {
        List<Employe> list = new ArrayList<>();
        String sql = "SELECT * FROM employes";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);
        while (rs.next()) {
            Employe e = new Employe();
            e.setId_employe(rs.getInt("id_employe"));
            e.setNom(rs.getString("nom"));
            e.setPrenom(rs.getString("prenom"));
            e.setPoste(rs.getString("poste"));
            e.setTelephone(rs.getString("telephone"));
            e.setEmail(rs.getString("email"));
            e.setId_agence(rs.getInt("id_agence"));
            list.add(e);
        }
        return list;
    }

    public void addEmploye(Employe e) throws SQLException {
        String sql = "INSERT INTO employes(nom, prenom, poste, telephone, email, id_agence) VALUES(?,?,?,?,?,?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, e.getNom());
        ps.setString(2, e.getPrenom());
        ps.setString(3, e.getPoste());
        ps.setString(4, e.getTelephone());
        ps.setString(5, e.getEmail());
        ps.setInt(6, e.getId_agence());
        ps.executeUpdate();
    }

    public void updateEmploye(Employe e) throws SQLException {
        String sql = "UPDATE employes SET nom=?, prenom=?, poste=?, telephone=?, email=?, id_agence=? WHERE id_employe=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, e.getNom());
        ps.setString(2, e.getPrenom());
        ps.setString(3, e.getPoste());
        ps.setString(4, e.getTelephone());
        ps.setString(5, e.getEmail());
        ps.setInt(6, e.getId_agence());
        ps.setInt(7, e.getId_employe());
        ps.executeUpdate();
    }

    public void deleteEmploye(int id) throws SQLException {
        String sql = "DELETE FROM employes WHERE id_employe=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
    }

    public List<Integer> getAllEmployeIds() {
        List<Integer> ids = new ArrayList<>();
        String sql = "SELECT id_employe FROM employes";
        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                ids.add(rs.getInt("id_employe"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ids;
    }
}
