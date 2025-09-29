package dao;

import model.Reservation;
import model.Voyageur;
import model.Trajet;
import connexion.DbConnection;

import java.sql.*;
// import java.time.LocalDate;
// import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;
import java.util.logging.Level;

/**
 * DAO pour gérer les réservations dans la base de données.
 */
public class ReservationDAO {
    private static final Logger LOGGER = Logger.getLogger(ReservationDAO.class.getName());
    private Connection connection;

    // 🔹 CONSTANTES POUR LES STATUTS (correspond exactement à l'ENUM de la DB)
    public static final class StatutReservation {
        public static final String EN_ATTENTE = "En_attente";
        public static final String CONFIRME = "Confirmé";
        public static final String ANNULE = "Annulé";

        // Méthode pour valider si un statut est valide
        public static boolean isValid(String statut) {
            return EN_ATTENTE.equals(statut) || CONFIRME.equals(statut) || ANNULE.equals(statut);
        }

        // Méthode pour obtenir le statut par défaut
        public static String getDefault() {
            return EN_ATTENTE;
        }
    }

    /**
     * Constructeur du DAO.
     * @throws SQLException si la connexion échoue.
     */
    public ReservationDAO() throws SQLException {
        connection = DbConnection.getConnection();
    }

    /**
     * Récupère toutes les réservations avec les données complètes.
     * @return Liste des réservations.
     * @throws SQLException si erreur SQL.
     */
    public List<Reservation> getAllReservations() throws SQLException {
        List<Reservation> reservations = new ArrayList<>();

        String sql = """
            SELECT r.id_reservation, r.id_voyageur, r.id_trajet, r.statut, r.date_reservation,
                   v.nom, v.prenom, v.email, v.telephone,
                   t.id_trajet AS trajet_id, t.ville_depart, t.ville_arrivee, t.date_depart, t.heure_depart, t.id_agence
            FROM reservations r
            LEFT JOIN voyageurs v ON r.id_voyageur = v.id_voyageur
            LEFT JOIN trajets t ON r.id_trajet = t.id_trajet
            ORDER BY r.date_reservation DESC
            """;

        try (PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                // Créer objet Voyageur complet avec gestion des valeurs nulles
                Voyageur voyageur = new Voyageur(
                    rs.getLong("id_voyageur"),
                    rs.getString("nom") != null ? rs.getString("nom") : "Inconnu",
                    rs.getString("prenom") != null ? rs.getString("prenom") : "",
                    rs.getString("email") != null ? rs.getString("email") : "",
                    rs.getString("telephone") != null ? rs.getString("telephone") : ""
                );

                // Créer objet Trajet complet avec gestion des valeurs nulles
                Trajet trajet = new Trajet(
                    rs.getInt("trajet_id"),
                    rs.getString("ville_depart") != null ? rs.getString("ville_depart") : "Inconnue",
                    rs.getString("ville_arrivee") != null ? rs.getString("ville_arrivee") : "Inconnue",
                    rs.getDate("date_depart") != null ? rs.getDate("date_depart").toLocalDate() : null,
                    rs.getTime("heure_depart") != null ? rs.getTime("heure_depart").toLocalTime() : null,
                    rs.getLong("id_agence")
                );

                Reservation reservation = new Reservation(
                    rs.getInt("id_reservation"),
                    voyageur,
                    trajet,
                    rs.getString("statut"),
                    rs.getDate("date_reservation") != null ? rs.getDate("date_reservation").toLocalDate() : null
                );
                reservations.add(reservation);
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Erreur lors de la récupération de toutes les réservations: " + e.getMessage(), e);
            throw e;
        }

        LOGGER.info("Récupération terminée: " + reservations.size() + " réservations trouvées");
        return reservations;
    }

    /**
     * Récupère tous les IDs de réservations avec objets complets.
     * @return Liste des réservations.
     */
    public List<Reservation> getAllReservationsIds() {
        // Réutilise getAllReservations pour éviter la duplication
        try {
            return getAllReservations();
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Erreur lors de la récupération des IDs de réservations", e);
            return new ArrayList<>(); // Retourne liste vide en cas d'erreur
        }
    }

    /**
     * Vérifie si un voyageur existe.
     * @param idVoyageur ID du voyageur.
     * @return true si existe, false sinon.
     * @throws SQLException si erreur SQL.
     */
    private boolean voyageurExists(long idVoyageur) throws SQLException {
        String sql = "SELECT COUNT(*) FROM voyageurs WHERE id_voyageur = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setLong(1, idVoyageur);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Erreur lors de la vérification de l'existence du voyageur", e);
            throw e;
        }
        return false;
    }

    /**
     * Vérifie si un trajet existe.
     * @param idTrajet ID du trajet.
     * @return true si existe, false sinon.
     * @throws SQLException si erreur SQL.
     */
    private boolean trajetExists(int idTrajet) throws SQLException {
        String sql = "SELECT COUNT(*) FROM trajets WHERE id_trajet = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, idTrajet);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Erreur lors de la vérification de l'existence du trajet", e);
            throw e;
        }
        return false;
    }

    /**
     * Valide et corrige le statut de la réservation.
     * @param statut Statut à valider.
     * @return Statut corrigé.
     */
    private String validateAndFixStatut(String statut) {
        if (statut == null || statut.trim().isEmpty()) {
            LOGGER.warning("Statut null ou vide, utilisation du statut par défaut: " + StatutReservation.getDefault());
            return StatutReservation.getDefault();
        }

        statut = statut.trim();

        if (StatutReservation.isValid(statut)) {
            return statut;
        }

        switch (statut.toLowerCase()) {
            case "en attente":
            case "en_attente":
            case "attente":
            case "pending":
                LOGGER.info("Statut '" + statut + "' corrigé vers '" + StatutReservation.EN_ATTENTE + "'");
                return StatutReservation.EN_ATTENTE;

            case "confirmé":
            case "confirme":
            case "confirmed":
            case "ok":
                LOGGER.info("Statut '" + statut + "' corrigé vers '" + StatutReservation.CONFIRME + "'");
                return StatutReservation.CONFIRME;

            case "annulé":
            case "annule":
            case "cancelled":
            case "cancel":
                LOGGER.info("Statut '" + statut + "' corrigé vers '" + StatutReservation.ANNULE + "'");
                return StatutReservation.ANNULE;

            default:
                LOGGER.warning("Statut invalide '" + statut + "', utilisation du statut par défaut: " + StatutReservation.getDefault());
                return StatutReservation.getDefault();
        }
    }

    /**
     * Ajoute une nouvelle réservation.
     * @param reservation Réservation à ajouter.
     * @throws SQLException si erreur SQL.
     */
    public void addReservation(Reservation reservation) throws SQLException {
        if (reservation == null) {
            LOGGER.severe("Reservation is null");
            throw new SQLException("Reservation cannot be null");
        }

        if (reservation.getVoyageur() == null) {
            LOGGER.severe("Voyageur is null in reservation");
            throw new SQLException("Voyageur cannot be null");
        }

        if (reservation.getTrajet() == null) {
            LOGGER.severe("Trajet is null in reservation");
            throw new SQLException("Trajet cannot be null");
        }

        String statutOriginal = reservation.getStatut();
        String statutCorrige = validateAndFixStatut(statutOriginal);

        LOGGER.info("=== DEBUG STATUT ===");
        LOGGER.info("Statut reçu: '" + statutOriginal + "'");
        LOGGER.info("Statut corrigé: '" + statutCorrige + "'");
        LOGGER.info("Statuts valides: " + StatutReservation.EN_ATTENTE + ", " + StatutReservation.CONFIRME + ", " + StatutReservation.ANNULE);
        LOGGER.info("====================");

        reservation.setStatut(statutCorrige);

        long idVoyageur = reservation.getVoyageur().getIdVoyageur();
        int idTrajet = reservation.getTrajet().getIdTrajet();

        if (!voyageurExists(idVoyageur)) {
            throw new SQLException("Voyageur with ID " + idVoyageur + " does not exist");
        }
        if (!trajetExists(idTrajet)) {
            throw new SQLException("Trajet with ID " + idTrajet + " does not exist");
        }

        String sql = "INSERT INTO reservations (id_voyageur, id_trajet, statut, date_reservation) VALUES (?, ?, ?, ?)";

        try (PreparedStatement stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setLong(1, idVoyageur);
            stmt.setInt(2, idTrajet);
            stmt.setString(3, statutCorrige);
            stmt.setDate(4, java.sql.Date.valueOf(reservation.getDateReservation()));

            LOGGER.info("Exécution SQL avec statut: '" + statutCorrige + "'");

            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected == 0) {
                throw new SQLException("Creating reservation failed, no rows affected.");
            }

            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    reservation.setId_reservation(generatedKeys.getInt(1));
                    LOGGER.info("Successfully created reservation with ID: " + reservation.getId_reservation());
                } else {
                    throw new SQLException("Creating reservation failed, no ID obtained.");
                }
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error adding reservation: " + e.getMessage(), e);
            throw e;
        }
    }

    /**
     * Met à jour une réservation.
     * @param reservation Réservation à mettre à jour.
     * @throws SQLException si erreur SQL.
     */
    public void updateReservation(Reservation reservation) throws SQLException {
        if (reservation == null) {
            throw new SQLException("Reservation ne peut pas être null");
        }

        String statutOriginal = reservation.getStatut();
        String statutCorrige = validateAndFixStatut(statutOriginal);
        reservation.setStatut(statutCorrige);

        String sql = "UPDATE reservations SET id_voyageur = ?, id_trajet = ?, statut = ?, date_reservation = ? WHERE id_reservation = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setLong(1, reservation.getVoyageur().getIdVoyageur());
            stmt.setInt(2, reservation.getTrajet().getIdTrajet());
            stmt.setString(3, statutCorrige);
            stmt.setDate(4, java.sql.Date.valueOf(reservation.getDateReservation()));
            stmt.setInt(5, reservation.getId_reservation());

            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected == 0) {
                throw new SQLException("Aucune réservation trouvée avec l'ID: " + reservation.getId_reservation());
            }

            LOGGER.info("Réservation mise à jour avec succès: " + reservation.getId_reservation());
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Erreur lors de la mise à jour de la réservation: " + e.getMessage(), e);
            throw e;
        }
    }

    /**
     * Supprime une réservation.
     * @param id_reservation ID de la réservation à supprimer.
     * @throws SQLException si erreur SQL.
     */
    public void deleteReservation(int id_reservation) throws SQLException {
        String sql = "DELETE FROM reservations WHERE id_reservation = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id_reservation);

            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected == 0) {
                throw new SQLException("Aucune réservation trouvée avec l'ID: " + id_reservation);
            }

            LOGGER.info("Réservation supprimée avec succès: " + id_reservation);
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Erreur lors de la suppression de la réservation: " + e.getMessage(), e);
            throw e;
        }
    }

    /**
     * Récupère une réservation par ID.
     * @param id_reservation ID de la réservation.
     * @return La réservation ou null si non trouvée.
     * @throws SQLException si erreur SQL.
     */
    public Reservation getReservationById(int id_reservation) throws SQLException {
        String sql = """
            SELECT r.id_reservation, r.id_voyageur, r.id_trajet, r.statut, r.date_reservation,
                   v.nom, v.prenom, v.email, v.telephone,
                   t.id_trajet AS trajet_id, t.ville_depart, t.ville_arrivee, t.date_depart, t.heure_depart, t.id_agence
            FROM reservations r
            LEFT JOIN voyageurs v ON r.id_voyageur = v.id_voyageur
            LEFT JOIN trajets t ON r.id_trajet = t.id_trajet
            WHERE r.id_reservation = ?
            """;

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id_reservation);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Voyageur voyageur = new Voyageur(
                        rs.getLong("id_voyageur"),
                        rs.getString("nom") != null ? rs.getString("nom") : "Inconnu",
                        rs.getString("prenom") != null ? rs.getString("prenom") : "",
                        rs.getString("email") != null ? rs.getString("email") : "",
                        rs.getString("telephone") != null ? rs.getString("telephone") : ""
                    );

                    Trajet trajet = new Trajet(
                        rs.getInt("trajet_id"),
                        rs.getString("ville_depart") != null ? rs.getString("ville_depart") : "Inconnue",
                        rs.getString("ville_arrivee") != null ? rs.getString("ville_arrivee") : "Inconnue",
                        rs.getDate("date_depart") != null ? rs.getDate("date_depart").toLocalDate() : null,
                        rs.getTime("heure_depart") != null ? rs.getTime("heure_depart").toLocalTime() : null,
                        rs.getLong("id_agence")
                    );

                    return new Reservation(
                        rs.getInt("id_reservation"),
                        voyageur,
                        trajet,
                        rs.getString("statut"),
                        rs.getDate("date_reservation") != null ? rs.getDate("date_reservation").toLocalDate() : null
                    );
                }
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Erreur lors de la récupération de la réservation ID " + id_reservation + ": " + e.getMessage(), e);
            throw e;
        }

        return null; // Retourne null si aucune réservation n'est trouvée
    }

    /**
     * Vérifie si une réservation existe.
     * @param id_reservation ID de la réservation.
     * @return true si existe, false sinon.
     * @throws SQLException si erreur SQL.
     */
    public boolean reservationExists(int id_reservation) throws SQLException {
        String sql = "SELECT COUNT(*) FROM reservations WHERE id_reservation = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id_reservation);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Erreur lors de la vérification de l'existence de la réservation", e);
            throw e;
        }
        return false;
    }

    /**
     * Effectue un diagnostic des réservations (voyageurs/trajets orphelins).
     * @throws SQLException si erreur SQL.
     */
    public void diagnosticReservations() throws SQLException {
        LOGGER.info("=== DIAGNOSTIC DES RÉSERVATIONS ===");
        
        String sqlCount = "SELECT COUNT(*) as total FROM reservations";
        try (PreparedStatement stmt = connection.prepareStatement(sqlCount);
             ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) {
                LOGGER.info("Nombre total de réservations: " + rs.getInt("total"));
            }
        }
        
        String sqlVoyageurs = """
            SELECT r.id_reservation, r.id_voyageur, v.nom, v.prenom 
            FROM reservations r 
            LEFT JOIN voyageurs v ON r.id_voyageur = v.id_voyageur 
            WHERE v.nom IS NULL
            """;
        
        try (PreparedStatement stmt = connection.prepareStatement(sqlVoyageurs);
             ResultSet rs = stmt.executeQuery()) {
            int count = 0;
            while (rs.next()) {
                count++;
                LOGGER.warning("Réservation ID " + rs.getInt("id_reservation") + 
                              " : Voyageur ID " + rs.getLong("id_voyageur") + " introuvable");
            }
            if (count > 0) {
                LOGGER.warning("Total voyageurs manquants: " + count);
            } else {
                LOGGER.info("Tous les voyageurs sont liés correctement");
            }
        }
        
        String sqlTrajets = """
            SELECT r.id_reservation, r.id_trajet, t.ville_depart, t.ville_arrivee 
            FROM reservations r 
            LEFT JOIN trajets t ON r.id_trajet = t.id_trajet 
            WHERE t.ville_depart IS NULL
            """;
        
        try (PreparedStatement stmt = connection.prepareStatement(sqlTrajets);
             ResultSet rs = stmt.executeQuery()) {
            int count = 0;
            while (rs.next()) {
                count++;
                LOGGER.warning("Réservation ID " + rs.getInt("id_reservation") + 
                              " : Trajet ID " + rs.getInt("id_trajet") + " introuvable");
            }
            if (count > 0) {
                LOGGER.warning("Total trajets manquants: " + count);
            } else {
                LOGGER.info("Tous les trajets sont liés correctement");
            }
        }
        
        LOGGER.info("=== FIN DIAGNOSTIC ===");
    }

    /**
     * Corrige les données orphelines (supprime les réservations sans voyageur ou trajet).
     * @throws SQLException si erreur SQL.
     */
    public void corrigerDonneesOrphelines() throws SQLException {
        LOGGER.info("=== CORRECTION DES DONNÉES ORPHELINES ===");
        
        String sqlDeleteOrphanVoyageurs = """
            DELETE FROM reservations 
            WHERE id_voyageur NOT IN (SELECT id_voyageur FROM voyageurs)
            """;
        
        try (PreparedStatement stmt = connection.prepareStatement(sqlDeleteOrphanVoyageurs)) {
            int deleted = stmt.executeUpdate();
            if (deleted > 0) {
                LOGGER.warning("Supprimé " + deleted + " réservations avec voyageurs inexistants");
            }
        }
        
        String sqlDeleteOrphanTrajets = """
            DELETE FROM reservations 
            WHERE id_trajet NOT IN (SELECT id_trajet FROM trajets)
            """;
        
        try (PreparedStatement stmt = connection.prepareStatement(sqlDeleteOrphanTrajets)) {
            int deleted = stmt.executeUpdate();
            if (deleted > 0) {
                LOGGER.warning("Supprimé " + deleted + " réservations avec trajets inexistants");
            }
        }
        
        LOGGER.info("=== CORRECTION TERMINÉE ===");
    }

    /**
     * Récupère le nombre de réservations par statut.
     * @param statut Statut à compter.
     * @return Nombre de réservations.
     * @throws SQLException si erreur SQL.
     */
    public int getNombreReservationsParStatut(String statut) throws SQLException {
        if (!StatutReservation.isValid(statut)) {
            throw new IllegalArgumentException("Statut invalide : " + statut);
        }

        String sql = "SELECT COUNT(*) FROM reservations WHERE statut = ?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, statut);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Erreur lors du comptage des réservations par statut", e);
            throw e;
        }
        return 0;
    }

    /**
     * Récupère les statuts valides.
     * @return Tableau des statuts valides.
     */
    public static String[] getValidStatuts() {
        return new String[] {
            StatutReservation.EN_ATTENTE,
            StatutReservation.CONFIRME,
            StatutReservation.ANNULE
        };
    }

    /**
     * Récupère le statut par défaut.
     * @return Statut par défaut.
     */
    public static String getDefaultStatut() {
        return StatutReservation.getDefault();
    }

    /**
     * Ferme la connexion à la base de données.
     */
    public void close() {
        if (connection != null) {
            try {
                if (!connection.isClosed()) {
                    connection.close();
                    LOGGER.info("Connexion fermée");
                } else {
                    LOGGER.info("Connexion déjà fermée");
                }
            } catch (SQLException e) {
                LOGGER.log(Level.WARNING, "Erreur lors de la fermeture de la connexion", e);
            }
        }
    }
}