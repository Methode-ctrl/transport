package model;

public class Bus {
    private int id;
    private int idEmploye;
    private int idAgence;
    private String numeroPlaque;
    private String modele;

    public Bus() {}

    public Bus(int id, int idEmploye, int idAgence, String numeroPlaque, String modele) {
        this.id = id;
        this.idEmploye = idEmploye;
        this.idAgence = idAgence;
        this.numeroPlaque = numeroPlaque;
        this.modele = modele;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getIdEmploye() { return idEmploye; }
    public void setIdEmploye(int idEmploye) { this.idEmploye = idEmploye; }

    public int getIdAgence() { return idAgence; }
    public void setIdAgence(int idAgence) { this.idAgence = idAgence; }

    public String getNumeroPlaque() { return numeroPlaque; }
    public void setNumeroPlaque(String numeroPlaque) { this.numeroPlaque = numeroPlaque; }

    public String getModele() { return modele; }
    public void setModele(String modele) { this.modele = modele; }
}
