// package connexion;

// import java.sql.Connection;
// import java.sql.DriverManager;
// import java.sql.SQLException;

// public class DbConnection {
//     private static final String URL = "jdbc:mysql://localhost:3306/james?useSSL=false&serverTimezone=UTC";
//     private static final String USER = "root";
//     private static final String PASSWORD = ""; // Ajoutez votre mot de passe MySQL ici si nécessaire

//     private static Connection connection;

//     /**
//      * Retourne une connexion à la base de données.
//      * @return Connection à la base de données.
//      * @throws SQLException Si une erreur se produit lors de la connexion.
//      */
//     public static Connection getConnection() throws SQLException {
//         // Vérifie si la connexion est fermée ou nulle
//         if (connection == null || connection.isClosed()) {
//             try {
//                 // Chargement explicite du driver MySQL
//                 Class.forName("com.mysql.cj.jdbc.Driver");
//                 connection = DriverManager.getConnection(URL, USER, PASSWORD);
//             } catch (ClassNotFoundException e) {
//                 System.err.println("❌ Pilote JDBC introuvable !");
//                 throw new SQLException("Pilote JDBC introuvable !", e);
//             } catch (SQLException e) {
//                 System.err.println("❌ Erreur lors de la connexion à la base de données : " + e.getMessage());
//                 throw e; // Re-throw l'exception pour une gestion ultérieure
//             }
//         }
//         return connection;
//     }
// }



package connexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/james?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = ""; // Ajoutez votre mot de passe MySQL ici si nécessaire

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // Charger une seule fois
        } catch (ClassNotFoundException e) {
            System.err.println("❌ Pilote JDBC introuvable !");
        }
    }

    /**
     * Retourne une nouvelle connexion à la base de données.
     * @return Nouvelle connexion.
     * @throws SQLException Si une erreur se produit lors de la connexion.
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD); // nouvelle connexion à chaque fois
    }
}
