package model;

public class Horaire {
    private long idHoraire;
    private long idEmploye;
    private long idTrajet;
    private String dateDepart;
    private String heureDepart;
    
    // Nouveaux champs pour l'affichage
    private String nomEmploye;
    private String prenomEmploye;
    private String villeDepart;
    private String villeArrivee;

    // Constructeur complet avec IDs et informations d'affichage
    public Horaire(long idHoraire, long idEmploye, long idTrajet, String dateDepart, String heureDepart,
                   String nomEmploye, String prenomEmploye, String villeDepart, String villeArrivee) {
        this.idHoraire = idHoraire;
        this.idEmploye = idEmploye;
        this.idTrajet = idTrajet;
        this.dateDepart = dateDepart;
        this.heureDepart = heureDepart;
        this.nomEmploye = nomEmploye;
        this.prenomEmploye = prenomEmploye;
        this.villeDepart = villeDepart;
        this.villeArrivee = villeArrivee;
    }

    // Constructeur pour création (sans ID horaire)
    public Horaire(long idEmploye, long idTrajet, String dateDepart, String heureDepart,
                   String nomEmploye, String prenomEmploye, String villeDepart, String villeArrivee) {
        this(0, idEmploye, idTrajet, dateDepart, heureDepart, nomEmploye, prenomEmploye, villeDepart, villeArrivee);
    }

    // Constructeur simple (pour compatibilité)
    public Horaire(long idHoraire, long idEmploye, long idTrajet, String dateDepart, String heureDepart) {
        this.idHoraire = idHoraire;
        this.idEmploye = idEmploye;
        this.idTrajet = idTrajet;
        this.dateDepart = dateDepart;
        this.heureDepart = heureDepart;
    }

    // Getters
    public long getIdHoraire() { return idHoraire; }
    public long getIdEmploye() { return idEmploye; }
    public long getIdTrajet() { return idTrajet; }
    public String getDateDepart() { return dateDepart; }
    public String getHeureDepart() { return heureDepart; }
    public String getNomEmploye() { return nomEmploye; }
    public String getPrenomEmploye() { return prenomEmploye; }
    public String getVilleDepart() { return villeDepart; }
    public String getVilleArrivee() { return villeArrivee; }

    // Setters
    public void setIdHoraire(long idHoraire) { this.idHoraire = idHoraire; }
    public void setIdEmploye(long idEmploye) { this.idEmploye = idEmploye; }
    public void setIdTrajet(long idTrajet) { this.idTrajet = idTrajet; }
    public void setDateDepart(String dateDepart) { this.dateDepart = dateDepart; }
    public void setHeureDepart(String heureDepart) { this.heureDepart = heureDepart; }
    public void setNomEmploye(String nomEmploye) { this.nomEmploye = nomEmploye; }
    public void setPrenomEmploye(String prenomEmploye) { this.prenomEmploye = prenomEmploye; }
    public void setVilleDepart(String villeDepart) { this.villeDepart = villeDepart; }
    public void setVilleArrivee(String villeArrivee) { this.villeArrivee = villeArrivee; }

    // Méthodes utilitaires
    public String getNomCompletEmploye() {
        return (prenomEmploye != null && nomEmploye != null) ? 
               prenomEmploye + " " + nomEmploye : "Employé #" + idEmploye;
    }
    
    public String getTrajetComplet() {
        return (villeDepart != null && villeArrivee != null) ? 
               villeDepart + " → " + villeArrivee : "Trajet #" + idTrajet;
    }
}