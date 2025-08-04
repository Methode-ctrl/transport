// package dao;

// import model.Reservation;
// import model.Voyageur;
// import model.Trajet;
// import connexion.DbConnection;

// import java.sql.*;
// import java.util.ArrayList;
// import java.util.List;
// import java.util.logging.Logger;
// import java.util.logging.Level;

// public class ReservationDAO {
//     private static final Logger LOGGER = Logger.getLogger(ReservationDAO.class.getName());
//     private Connection connection;

//     public ReservationDAO() throws SQLException {
//         connection = DbConnection.getConnection();
//     }

//     // 🔹 Récupérer toutes les réservations avec données complètes
//     public List<Reservation> getAllReservations() throws SQLException {
//         List<Reservation> reservations = new ArrayList<>();

//         String sql = """
//             SELECT r.id_reservation, r.id_voyageur, r.id_trajet, r.statut, r.date_reservation,
//                    v.nom, v.prenom, v.email, v.telephone,
//                    t.ville_depart, t.ville_arrivee, t.date_depart, t.heure_depart
//             FROM reservations r
//             LEFT JOIN voyageurs v ON r.id_voyageur = v.id_voyageur
//             LEFT JOIN trajets t ON r.id_trajet = t.id_trajet
//             ORDER BY r.date_reservation DESC
//             """;

//         try (PreparedStatement stmt = connection.prepareStatement(sql);
//                 ResultSet rs = stmt.executeQuery()) {
//             while (rs.next()) {
//                 // Créer objet Voyageur complet
//                 Voyageur voyageur = new Voyageur(
//                     rs.getLong("id_voyageur"),
//                     rs.getString("nom") != null ? rs.getString("nom") : "Inconnu",
//                     rs.getString("prenom") != null ? rs.getString("prenom") : "",
//                     rs.getString("email") != null ? rs.getString("email") : "",
//                     rs.getString("telephone") != null ? rs.getString("telephone") : ""
//                 );

//                 // Créer objet Trajet complet
//                 Trajet trajet = new Trajet(
//                     rs.getInt("id_trajet"),
//                     rs.getString("ville_depart") != null ? rs.getString("ville_depart") : "Inconnue",
//                     rs.getString("ville_arrivee") != null ? rs.getString("ville_arrivee") : "Inconnue",
//                     rs.getTimestamp("date_depart") != null ? rs.getTimestamp("date_depart").toLocalDateTime() : null,
//                     rs.getTimestamp("heure_depart") != null ? rs.getTimestamp("heure_depart").toLocalDateTime() : null
//                 );

//                 Reservation reservation = new Reservation(
//                         rs.getInt("id_reservation"),
//                         voyageur,
//                         trajet,
//                         rs.getString("statut"),
//                         rs.getDate("date_reservation") != null ? rs.getDate("date_reservation").toLocalDate() : null
//                 );
//                 reservations.add(reservation);
//             }
//         }

//         return reservations;
//     }

//     // Retourne une liste d'IDs de réservation (pour JComboBox ou sélection simple)
//     public List<Integer> getAllReservationIds() throws SQLException {
//         List<Integer> reservationIds = new ArrayList<>();
//         String sql = "SELECT id_reservation FROM reservations ORDER BY id_reservation";

//         try (PreparedStatement stmt = connection.prepareStatement(sql);
//                 ResultSet rs = stmt.executeQuery()) {
//             while (rs.next()) {
//                 reservationIds.add(rs.getInt("id_reservation"));
//             }
//         }

//         return reservationIds;
//     }

//     // 🔹 Récupérer une réservation par ID
//     public Reservation getReservationById(int idReservation) throws SQLException {
//         String sql = """
//             SELECT r.id_reservation, r.id_voyageur, r.id_trajet, r.statut, r.date_reservation,
//                    v.nom, v.prenom, v.email, v.telephone,
//                    t.ville_depart, t.ville_arrivee, t.date_depart, t.date_depart
//             FROM reservations r
//             LEFT JOIN voyageurs v ON r.id_voyageur = v.id_voyageur
//             LEFT JOIN trajets t ON r.id_trajet = t.id_trajet
//             WHERE r.id_reservation = ?
//             """;

//         try (PreparedStatement stmt = connection.prepareStatement(sql)) {
//             stmt.setInt(1, idReservation);
//             try (ResultSet rs = stmt.executeQuery()) {
//                 if (rs.next()) {
//                     Voyageur voyageur = new Voyageur(
//                         rs.getLong("id_voyageur"),
//                         rs.getString("nom"),
//                         rs.getString("prenom"),
//                         rs.getString("email"),
//                         rs.getString("telephone")
//                     );

//                     Trajet trajet = new Trajet(
//                         rs.getInt("id_trajet"),
//                         rs.getString("ville_depart"),
//                         rs.getString("ville_arrivee"),
//                         rs.getTimestamp("date_depart").toLocalDateTime(),
//                         rs.getTimestamp("heure_depart").toLocalDateTime()
//                     );

//                     return new Reservation(
//                         rs.getInt("id_reservation"),
//                         voyageur,
//                         trajet,
//                         rs.getString("statut"),
//                         rs.getDate("date_reservation").toLocalDate()
//                     );
//                 }
//             }
//         }
//         return null;
//     }

//     // 🔹 Vérifier si un voyageur existe
//     private boolean voyageurExists(long idVoyageur) throws SQLException {
//         String sql = "SELECT COUNT(*) FROM voyageurs WHERE id_voyageur = ?";
//         try (PreparedStatement stmt = connection.prepareStatement(sql)) {
//             stmt.setLong(1, idVoyageur);
//             try (ResultSet rs = stmt.executeQuery()) {
//                 if (rs.next()) {
//                     return rs.getInt(1) > 0;
//                 }
//             }
//         }
//         return false;
//     }

//     // 🔹 Vérifier si un trajet existe
//     private boolean trajetExists(int idTrajet) throws SQLException {
//         String sql = "SELECT COUNT(*) FROM trajets WHERE id_trajet = ?";
//         try (PreparedStatement stmt = connection.prepareStatement(sql)) {
//             stmt.setInt(1, idTrajet);
//             try (ResultSet rs = stmt.executeQuery()) {
//                 if (rs.next()) {
//                     return rs.getInt(1) > 0;
//                 }
//             }
//         }
//         return false;
//     }

//     // ✅ Ajouter une nouvelle réservation
//     public void addReservation(Reservation reservation) throws SQLException {
//         if (reservation == null) {
//             LOGGER.severe("Reservation is null");
//             throw new SQLException("Reservation cannot be null");
//         }

//         if (reservation.getVoyageur() == null) {
//             LOGGER.severe("Voyageur is null in reservation");
//             throw new SQLException("Voyageur cannot be null");
//         }

//         if (reservation.getTrajet() == null) {
//             LOGGER.severe("Trajet is null in reservation");
//             throw new SQLException("Trajet cannot be null");
//         }

//         String statut = reservation.getStatut();
//         if (statut == null || statut.trim().isEmpty()) {
//             throw new SQLException("Le statut ne peut pas être vide");
//         }

//         if (statut.length() > 20) {
//             throw new SQLException("Le statut dépasse la longueur maximale autorisée (20 caractères).");
//         }

//         long idVoyageur = reservation.getVoyageur().getIdVoyageur();
//         int idTrajet = reservation.getTrajet().getIdTrajet();

//         // ✅ Vérifications avec gestion d'exceptions
//         try {
//             if (!voyageurExists(idVoyageur)) {
//                 throw new SQLException("Voyageur with ID " + idVoyageur + " does not exist");
//             }
//             if (!trajetExists(idTrajet)) {
//                 throw new SQLException("Trajet with ID " + idTrajet + " does not exist");
//             }
//         } catch (SQLException e) {
//             LOGGER.log(Level.SEVERE, "Error checking voyageur/trajet existence: " + e.getMessage(), e);
//             throw e;
//         }

//         String sql = "INSERT INTO reservations (id_voyageur, id_trajet, statut, date_reservation) VALUES (?, ?, ?, ?)";

//         try (PreparedStatement stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
//             stmt.setLong(1, idVoyageur);
//             stmt.setInt(2, idTrajet);
//             stmt.setString(3, statut);
//             stmt.setDate(4, Date.valueOf(reservation.getDateReservation()));

//             int rowsAffected = stmt.executeUpdate();
//             if (rowsAffected == 0) {
//                 throw new SQLException("Creating reservation failed, no rows affected.");
//             }

//             try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
//                 if (generatedKeys.next()) {
//                     reservation.setId_reservation(generatedKeys.getInt(1));
//                     LOGGER.info("Successfully created reservation with ID: " + reservation.getId_reservation());
//                 } else {
//                     throw new SQLException("Creating reservation failed, no ID obtained.");
//                 }
//             }
//         } catch (SQLException e) {
//             LOGGER.log(Level.SEVERE, "Error adding reservation: " + e.getMessage(), e);
//             throw e;
//         }
//     }

//     // ✅ Mettre à jour une réservation
//     public void updateReservation(Reservation reservation) throws SQLException {
//         if (reservation == null) {
//             throw new SQLException("Reservation ne peut pas être null");
//         }

//         String sql = "UPDATE reservations SET id_voyageur = ?, id_trajet = ?, statut = ?, date_reservation = ? WHERE id_reservation = ?";

//         try (PreparedStatement stmt = connection.prepareStatement(sql)) {
//             stmt.setLong(1, reservation.getVoyageur().getIdVoyageur());
//             stmt.setInt(2, reservation.getTrajet().getIdTrajet());
//             stmt.setString(3, reservation.getStatut());
//             stmt.setDate(4, Date.valueOf(reservation.getDateReservation()));
//             stmt.setInt(5, reservation.getId_reservation());

//             int rowsAffected = stmt.executeUpdate();
//             if (rowsAffected == 0) {
//                 throw new SQLException("Aucune réservation trouvée avec l'ID: " + reservation.getId_reservation());
//             }

//             LOGGER.info("Réservation mise à jour avec succès: " + reservation.getId_reservation());
//         } catch (SQLException e) {
//             LOGGER.log(Level.SEVERE, "Erreur lors de la mise à jour de la réservation: " + e.getMessage(), e);
//             throw e;
//         }
//     }

//     // ✅ Supprimer une réservation
//     public void deleteReservation(int id_reservation) throws SQLException {
//         String sql = "DELETE FROM reservations WHERE id_reservation = ?";

//         try (PreparedStatement stmt = connection.prepareStatement(sql)) {
//             stmt.setInt(1, id_reservation);

//             int rowsAffected = stmt.executeUpdate();
//             if (rowsAffected == 0) {
//                 throw new SQLException("Aucune réservation trouvée avec l'ID: " + id_reservation);
//             }

//             LOGGER.info("Réservation supprimée avec succès: " + id_reservation);
//         } catch (SQLException e) {
//             LOGGER.log(Level.SEVERE, "Erreur lors de la suppression de la réservation: " + e.getMessage(), e);
//             throw e;
//         }
//     }
// }

package dao;

import model.Reservation;
import model.Voyageur;
import model.Trajet;
import connexion.DbConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;
import java.util.logging.Level;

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

    public ReservationDAO() throws SQLException {
        connection = DbConnection.getConnection();
    }

    // 🔹 Récupérer toutes les réservations avec données complètes
    public List<Reservation> getAllReservations() throws SQLException {
        List<Reservation> reservations = new ArrayList<>();

        String sql = """
            SELECT r.id_reservation, r.id_voyageur, r.id_trajet, r.statut, r.date_reservation,
                   v.nom, v.prenom, v.email, v.telephone,
                   t.ville_depart, t.ville_arrivee, t.date_depart, t.heure_depart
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
                    rs.getInt("id_trajet"),
                    rs.getString("ville_depart") != null ? rs.getString("ville_depart") : "Inconnue",
                    rs.getString("ville_arrivee") != null ? rs.getString("ville_arrivee") : "Inconnue",
                    rs.getTimestamp("date_depart") != null ? rs.getTimestamp("date_depart").toLocalDateTime() : null,
                    rs.getTimestamp("heure_depart") != null ? rs.getTimestamp("heure_depart").toLocalDateTime() : null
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

    // 🔹 Récupérer une réservation par ID
    // public Reservation getReservationById(int reservationId) throws SQLException {
    //     String sql = """
    //         SELECT r.id_reservation, r.id_voyageur, r.id_trajet, r.statut, r.date_reservation,
    //                v.nom, v.prenom, v.email, v.telephone,
    //                t.ville_depart, t.ville_arrivee, t.date_depart, t.heure_depart
    //         FROM reservations r
    //         LEFT JOIN voyageurs v ON r.id_voyageur = v.id_voyageur
    //         LEFT JOIN trajets t ON r.id_trajet = t.id_trajet
    //         WHERE r.id_reservation = ?
    //         """;

    //     try (PreparedStatement stmt = connection.prepareStatement(sql)) {
    //         stmt.setInt(1, reservationId);
            
    //         try (ResultSet rs = stmt.executeQuery()) {
    //             if (rs.next()) {
    //                 // Créer objet Voyageur avec gestion des valeurs nulles
    //                 Voyageur voyageur = new Voyageur(
    //                     rs.getLong("id_voyageur"),
    //                     rs.getString("nom") != null ? rs.getString("nom") : "Nom inconnu",
    //                     rs.getString("prenom") != null ? rs.getString("prenom") : "",
    //                     rs.getString("email") != null ? rs.getString("email") : "",
    //                     rs.getString("telephone") != null ? rs.getString("telephone") : ""
    //                 );

    //                 // Créer objet Trajet avec gestion des valeurs nulles
    //                 Trajet trajet = new Trajet(
    //                     rs.getInt("id_trajet"),
    //                     rs.getString("ville_depart") != null ? rs.getString("ville_depart") : "Départ ?",
    //                     rs.getString("ville_arrivee") != null ? rs.getString("ville_arrivee") : "Arrivée ?",
    //                     rs.getTimestamp("date_depart") != null ? rs.getTimestamp("date_depart").toLocalDateTime() : null,
    //                     rs.getTimestamp("heure_depart") != null ? rs.getTimestamp("heure_depart").toLocalDateTime() : null
    //                 );

    //                 return new Reservation(
    //                     rs.getInt("id_reservation"),
    //                     voyageur,
    //                     trajet,
    //                     rs.getString("statut"),
    //                     rs.getDate("date_reservation") != null ? rs.getDate("date_reservation").toLocalDate() : null
    //                 );
    //             }
    //         }
    //     } catch (SQLException e) {
    //         LOGGER.log(Level.SEVERE, "Erreur lors de la récupération de la réservation ID: " + reservationId, e);
    //         throw e;
    //     }
        
    //     return null; // Réservation non trouvée
    // }

    // 🔹 Récupérer tous les IDs de réservations
    public List<Reservation> getAllReservationsIds() {
    List<Reservation> reservations = new ArrayList<>();
    String sql = "SELECT * FROM reservations";

    try (Connection conn = DbConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql);
         ResultSet rs = pstmt.executeQuery()) {

        VoyageurDAO voyageurDAO = new VoyageurDAO();
        TrajetDAO trajetDAO = new TrajetDAO();

        while (rs.next()) {
            Reservation reservation = new Reservation(0, null, null, sql, null);
            reservation.setId_reservation(rs.getInt("id_reservation"));
            reservation.setDateReservation(rs.getDate("date_reservation").toLocalDate());
            reservation.setStatut(rs.getString("statut"));

            long idVoyageur = rs.getLong("id_voyageur");
            Voyageur voyageur = voyageurDAO.getById(idVoyageur);
            reservation.setVoyageur(voyageur != null ? voyageur : new Voyageur());

            int idTrajet = rs.getInt("id_trajet");
            Trajet trajet = trajetDAO.getById(idTrajet);
            reservation.setTrajet(trajet != null ? trajet : new Trajet("Départ ?", "Arrivée ?", null, null, 0));

            reservations.add(reservation);
        }

    } catch (SQLException e) {
        LOGGER.log(Level.SEVERE, "Erreur lors de la récupération des réservations", e);
    }

    return reservations;
}

    // public List<Integer> getAllReservationIds() throws SQLException {
    //     List<Integer> ids = new ArrayList<>();
    //     String sql = "SELECT id_reservation FROM reservations ORDER BY id_reservation";
        
    //     try (PreparedStatement stmt = connection.prepareStatement(sql);
    //          ResultSet rs = stmt.executeQuery()) {
            
    //         while (rs.next()) {
    //             ids.add(rs.getInt("id_reservation"));
    //         }
    //     } catch (SQLException e) {
    //         LOGGER.log(Level.SEVERE, "Erreur lors de la récupération des IDs de réservations", e);
    //         throw e;
    //     }
        
    //     return ids;
    // }

    // 🔹 Vérifier si un voyageur existe
    private boolean voyageurExists(long idVoyageur) throws SQLException {
        String sql = "SELECT COUNT(*) FROM voyageurs WHERE id_voyageur = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setLong(1, idVoyageur);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        }
        return false;
    }

    // 🔹 Vérifier si un trajet existe
    private boolean trajetExists(int idTrajet) throws SQLException {
        String sql = "SELECT COUNT(*) FROM trajets WHERE id_trajet = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, idTrajet);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        }
        return false;
    }

    // 🔹 MÉTHODE POUR VALIDER ET CORRIGER LE STATUT
    private String validateAndFixStatut(String statut) {
        if (statut == null || statut.trim().isEmpty()) {
            LOGGER.warning("Statut null ou vide, utilisation du statut par défaut: " + StatutReservation.getDefault());
            return StatutReservation.getDefault();
        }

        statut = statut.trim();

        // Vérifier si le statut est valide
        if (StatutReservation.isValid(statut)) {
            return statut;
        }

        // Tentative de correction automatique pour les erreurs communes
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
                LOGGER.warning("Statut invalide '" + statut + "', utilisation du statut par défaut: "
                        + StatutReservation.getDefault());
                return StatutReservation.getDefault();
        }
    }

    // ✅ Ajouter une nouvelle réservation (VERSION CORRIGÉE)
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

        // 🔥 VALIDATION ET CORRECTION DU STATUT
        String statutOriginal = reservation.getStatut();
        String statutCorrige = validateAndFixStatut(statutOriginal);

        // DEBUG: Afficher les informations
        LOGGER.info("=== DEBUG STATUT ===");
        LOGGER.info("Statut reçu: '" + statutOriginal + "'");
        LOGGER.info("Statut corrigé: '" + statutCorrige + "'");
        LOGGER.info("Statuts valides: " + StatutReservation.EN_ATTENTE + ", " +
                StatutReservation.CONFIRME + ", " + StatutReservation.ANNULE);
        LOGGER.info("====================");

        // Mettre à jour le statut dans l'objet
        reservation.setStatut(statutCorrige);

        long idVoyageur = reservation.getVoyageur().getIdVoyageur();
        int idTrajet = reservation.getTrajet().getIdTrajet();

        // ✅ Vérifications avec gestion d'exceptions
        try {
            if (!voyageurExists(idVoyageur)) {
                throw new SQLException("Voyageur with ID " + idVoyageur + " does not exist");
            }
            if (!trajetExists(idTrajet)) {
                throw new SQLException("Trajet with ID " + idTrajet + " does not exist");
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error checking voyageur/trajet existence: " + e.getMessage(), e);
            throw e;
        }

        String sql = "INSERT INTO reservations (id_voyageur, id_trajet, statut, date_reservation) VALUES (?, ?, ?, ?)";

        try (PreparedStatement stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setLong(1, idVoyageur);
            stmt.setInt(2, idTrajet);
            stmt.setString(3, statutCorrige); // Utiliser le statut corrigé
            stmt.setDate(4, Date.valueOf(reservation.getDateReservation()));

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

    // ✅ Mettre à jour une réservation (VERSION CORRIGÉE)
    public void updateReservation(Reservation reservation) throws SQLException {
        if (reservation == null) {
            throw new SQLException("Reservation ne peut pas être null");
        }

        // 🔥 VALIDATION ET CORRECTION DU STATUT
        String statutOriginal = reservation.getStatut();
        String statutCorrige = validateAndFixStatut(statutOriginal);
        reservation.setStatut(statutCorrige);

        String sql = "UPDATE reservations SET id_voyageur = ?, id_trajet = ?, statut = ?, date_reservation = ? WHERE id_reservation = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setLong(1, reservation.getVoyageur().getIdVoyageur());
            stmt.setInt(2, reservation.getTrajet().getIdTrajet());
            stmt.setString(3, statutCorrige); // Utiliser le statut corrigé
            stmt.setDate(4, Date.valueOf(reservation.getDateReservation()));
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

    // ✅ Supprimer une réservation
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

    // 🔹 Méthode pour diagnostiquer les problèmes d'affichage
    public void diagnosticReservations() throws SQLException {
        LOGGER.info("=== DIAGNOSTIC DES RÉSERVATIONS ===");
        
        // Vérifier le nombre total de réservations
        String sqlCount = "SELECT COUNT(*) as total FROM reservations";
        try (PreparedStatement stmt = connection.prepareStatement(sqlCount);
             ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) {
                LOGGER.info("Nombre total de réservations: " + rs.getInt("total"));
            }
        }
        
        // Vérifier les voyageurs manquants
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
        
        // Vérifier les trajets manquants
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

    // 🔹 Méthode pour corriger les données orphelines
    public void corrigerDonneesOrphelines() throws SQLException {
        LOGGER.info("=== CORRECTION DES DONNÉES ORPHELINES ===");
        
        // Supprimer les réservations avec des voyageurs inexistants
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
        
        // Supprimer les réservations avec des trajets inexistants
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

    // 🔹 Statistiques pour le dashboard
    public int getNombreReservationsParStatut(String statut) throws SQLException {
        String sql = "SELECT COUNT(*) FROM reservations WHERE statut = ?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, statut);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }
        return 0;
    }

    // 🔹 MÉTHODES UTILITAIRES POUR LES CONTROLLERS

    /**
     * Retourne la liste des statuts valides pour les ComboBox
     */
    public static String[] getValidStatuts() {
        return new String[] {
                StatutReservation.EN_ATTENTE,
                StatutReservation.CONFIRME,
                StatutReservation.ANNULE
        };
    }

    /**
     * Retourne le statut par défaut
     */
    public static String getDefaultStatut() {
        return StatutReservation.getDefault();
    }

    // 🔹 Fermer la connexion
    public void close() {
        if (connection != null) {
            try {
                connection.close();
                LOGGER.info("Connexion fermée");
            } catch (SQLException e) {
                LOGGER.log(Level.WARNING, "Erreur lors de la fermeture de la connexion", e);
            }
        }
    }

    public Reservation getReservationById(int id_reservation) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getReservationById'");
    }
}