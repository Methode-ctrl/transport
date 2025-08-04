// package model;

// /**
//  * Représente un utilisateur du système.
//  */
// public class Utilisateur {
//     private int id;
//     private String username;
//     private String password;
//     private String role;

//     // === Constructeurs ===

//     public Utilisateur() {
//         // Constructeur par défaut
//     }

//     public Utilisateur(int id, String username, String password, String role) {
//         this.id = id;
//         this.username = username;
//         this.password = password;
//         this.role = role;
//     }

//     // Ce constructeur manquait (et provoquait l'erreur) :
//     public Utilisateur(String username, String password, String role) {
//         this.username = username;
//         this.password = password;
//         this.role = role;
//     }

//     // === Getters ===

//     public int getId() {
//         return id;
//     }

//     public String getUsername() {
//         return username;
//     }

//     public String getPassword() {
//         return password;
//     }

//     public String getRole() {
//         return role;
//     }

//     // === Setters ===

//     public void setId(int id) {
//         this.id = id;
//     }

//     public void setUsername(String username) {
//         this.username = username;
//     }

//     public void setPassword(String password) {
//         this.password = password;
//     }

//     public void setRole(String role) {
//         this.role = role;
//     }

//     // === Méthodes utiles ===

//     @Override
//     public String toString() {
//         return "Utilisateur{" +
//                 "id=" + id +
//                 ", username='" + username + '\'' +
//                 ", role='" + role + '\'' +
//                 '}';
//     }

//     public boolean isAdmin() {
//         return "admin".equalsIgnoreCase(role);
//     }

//     public boolean isEmploye() {
//         return "employe".equalsIgnoreCase(role);
//     }

//     public int getId_utilisateur() {
//      // TODO Auto-generated method stub
//      throw new UnsupportedOperationException("Unimplemented method 'getId_utilisateur'");
//     }

// }
package model;

/**
 * Représente un utilisateur du système.
 */
public class Utilisateur {
    private int id;
    private String username;
    private String password;
    private String role;

    // === Constructeurs ===

    public Utilisateur() {
        // Constructeur par défaut
    }

    public Utilisateur(int id, String username, String password, String role) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.role = role;
    }

    public Utilisateur(String username, String password, String role) {
        this.username = username;
        this.password = password;
        this.role = role;
    }

    // === Getters ===

    public int getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getRole() {
        return role;
    }

    // === Setters ===

    public void setId(int id) {
        this.id = id;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setRole(String role) {
        this.role = role;
    }

    // === Méthodes utiles ===

    @Override
    public String toString() {
        return "Utilisateur{" +
                "id=" + id +
                ", username='" + username + '\'' +
                ", role='" + role + '\'' +
                '}';
    }

    public boolean isAdmin() {
        return "admin".equalsIgnoreCase(role);
    }

    public boolean isEmploye() {
        return "employe".equalsIgnoreCase(role);
    }

    // ** Corrigé ici **
    public int getId_utilisateur() {
        return id;
    }
}
