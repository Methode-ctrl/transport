package dao;

import model.Incident;
import connexion.DbConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class IncidentDAO {
    private Connection connection;

    public IncidentDAO() throws SQLException {
        connection = DbConnection.getConnection();
    }

    // ✅ CREATE
    public boolean add(Incident incident) {
        String sql = "INSERT INTO incidents (type_incid, date_incid, localisation, id_employe) VALUES (?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, incident.getTypeIncid());
            stmt.setDate(2, Date.valueOf(incident.getDateIncid())); // <-- LocalDate
            stmt.setString(3, incident.getLocalisation());
            stmt.setInt(4, incident.getIdEmploye());

            int rowsInserted = stmt.executeUpdate();
            return rowsInserted > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ✅ READ (ALL)
    public List<Incident> getAllIncidents() {
        List<Incident> incidents = new ArrayList<>();
        String sql = "SELECT * FROM incidents";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                incidents.add(new Incident(
                    rs.getInt("id"),
                    rs.getString("type_incid"),
                    rs.getDate("date_incid").toLocalDate(),
                    rs.getString("localisation"),
                    rs.getInt("id_employe")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return incidents;
    }

    // ✅ READ (BY ID)
    public Incident getById(int id) {
        String sql = "SELECT * FROM incidents WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Incident(
                    rs.getInt("id"),
                    rs.getString("type_incid"),
                    rs.getDate("date_incid").toLocalDate(),
                    rs.getString("localisation"),
                    rs.getInt("id_employe")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // ✅ UPDATE
    public boolean update(Incident incident) {
        String sql = "UPDATE incidents SET type_incid = ?, date_incid = ?, localisation = ?, id_employe = ? WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, incident.getTypeIncid());
            stmt.setDate(2, Date.valueOf(incident.getDateIncid()));
            stmt.setString(3, incident.getLocalisation());
            stmt.setInt(4, incident.getIdEmploye());
            stmt.setInt(5, incident.getId());

            int rowsUpdated = stmt.executeUpdate();
            return rowsUpdated > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ✅ DELETE
    public boolean delete(int id) {
        String sql = "DELETE FROM incidents WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            int rowsDeleted = stmt.executeUpdate();
            return rowsDeleted > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
