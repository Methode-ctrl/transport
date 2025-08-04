package model;

public class Employe {
    private int id_employe;
    private String nom;
    private String prenom;
    private String poste;
    private String telephone;
    private String email;
    private int id_agence;

    // Getters & Setters
    public int getId_employe() { return id_employe; }
    public void setId_employe(int id_employe) { this.id_employe = id_employe; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }

    public String getPoste() { return poste; }
    public void setPoste(String poste) { this.poste = poste; }

    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public int getId_agence() { return id_agence; }
    public void setId_agence(int id_agence) { this.id_agence = id_agence; }
}
