package model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class Trajet {
    private int idTrajet;
    private String villeDepart;
    private String villeArrivee;
    private LocalDate dateDepart;
    private LocalTime heureDepart;
    private long id_agence;

    public Trajet(int idTrajet,String villeDepart, String villeArrivee, LocalDate dateDepart, LocalTime heureDepart, int id_agence) {
        this.idTrajet = idTrajet;
        this.villeDepart = villeDepart;
        this.villeArrivee = villeArrivee;
        this.dateDepart = dateDepart;
        this.heureDepart = heureDepart;
        this.id_agence = 0;
    }


    public Trajet(int i, String string, String string2, LocalDateTime localDateTime, LocalDateTime localDateTime2) {
     //TODO Auto-generated constructor stub
}


    public Trajet(int idTrajet2, String trim, String trim2, LocalDate dateDepart2, LocalTime heureDepart2,
          long id_agence2) {
     //TODO Auto-generated constructor stub
}


    public int getIdTrajet() { return idTrajet; }
    public String getVilleDepart() { return villeDepart; }
    public String getVilleArrivee() { return villeArrivee; }
    public LocalDate getDateDepart() { return dateDepart; }
    public LocalTime getHeureDepart() { return heureDepart; }
    public long getId_agence() { return id_agence; }

    public void setIdTrajet(int idTrajet) { this.idTrajet = idTrajet; }
    public void setVilleDepart(String villeDepart) { this.villeDepart = villeDepart; }
    public void setVilleArrivee(String villeArrivee) { this.villeArrivee = villeArrivee; }
    public void setDateDepart(LocalDate dateDepart) { this.dateDepart = dateDepart; }
    public void setHeureDepart(LocalTime heureDepart) { this.heureDepart = heureDepart; }
    public void setId_agence( long id_agence) { this.id_agence = id_agence; }

    public String getTrajet() {
        return villeDepart + " → " + villeArrivee;
    }

    @Override
    public String toString() {
        return getTrajet();
    }

}