package model;

public class Branche {
    private long idBranche;
    private String nom;
    private String adresse;
    private long idAgence;

    public Branche(long idBranche, String nom, String adresse, long idAgence) {
        this.idBranche = idBranche;
        this.nom = nom;
        this.adresse = adresse;
        this.idAgence = idAgence;
    }

    public Branche(String nom, String adresse, long idAgence) {
        this.nom = nom;
        this.adresse = adresse;
        this.idAgence = idAgence;
    }

    public long getIdBranche() { return idBranche; }
    public void setIdBranche(long idBranche) { this.idBranche = idBranche; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getAdresse() { return adresse; }
    public void setAdresse(String adresse) { this.adresse = adresse; }

    public long getIdAgence() { return idAgence; }
    public void setIdAgence(long idAgence) { this.idAgence = idAgence; }
}
