package dao;

import model.Bus;
import connexion.DbConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BusDAO {
    private Connection conn;

    public BusDAO() throws SQLException {
        conn = DbConnection.getConnection();
    }

    public List<Bus> getAll() throws SQLException {
        List<Bus> list = new ArrayList<>();
        String sql = "SELECT * FROM bus";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);
        while (rs.next()) {
            Bus b = new Bus(
                rs.getInt("ID_BUS"),
                rs.getInt("ID_EMPLOYE"),
                rs.getInt("ID_AGENCE"),
                rs.getString("NUMERO_PLAQUE"),
                rs.getString("MODELE")
            );
            list.add(b);
        }
        return list;
    }

    public void add(Bus bus) throws SQLException {
        String sql = "INSERT INTO bus (ID_EMPLOYE, ID_AGENCE, NUMERO_PLAQUE, MODELE) VALUES (?, ?, ?, ?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, bus.getIdEmploye());
        ps.setInt(2, bus.getIdAgence());
        ps.setString(3, bus.getNumeroPlaque());
        ps.setString(4, bus.getModele());
        ps.executeUpdate();
    }

    public void update(Bus bus) throws SQLException {
        String sql = "UPDATE bus SET ID_EMPLOYE=?, ID_AGENCE=?, NUMERO_PLAQUE=?, MODELE=? WHERE ID_BUS=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, bus.getIdEmploye());
        ps.setInt(2, bus.getIdAgence());
        ps.setString(3, bus.getNumeroPlaque());
        ps.setString(4, bus.getModele());
        ps.setInt(5, bus.getId());
        ps.executeUpdate();
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM bus WHERE ID_BUS=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
    }
}
