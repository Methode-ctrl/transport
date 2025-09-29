package model;

import java.util.Date;

public class Paiement {
    private int Id_paiement;
    private double montant;
    private Date date_paiement;
    private int id_reservation;

    public Paiement() {}

    public Paiement(int Id_paiement, double montant, Date date_paiement, int id_reservation) {
        this.Id_paiement = Id_paiement;
        this.montant = montant;
        this.date_paiement = date_paiement;
        this.id_reservation = id_reservation;
    }

    public int getId_paiement() {
        return Id_paiement;
    }

    public void setId_paiement(int Id_paiement) {
        this.Id_paiement = Id_paiement;
    }

    public double getMontant() {
        return montant;
    }

    public void setMontant(double montant) {
        this.montant = montant;
    }

    public Date getDate_paiement() {
        return date_paiement;
    }

    public void setDate_paiement(Date date_paiement) {
        this.date_paiement = date_paiement;
    }

    public int getId_reservation() {
        return id_reservation;
    }

    public void setId_reservation(int id_reservation) {
        this.id_reservation = id_reservation;
    }

    public Object getReservation() {
     // TODO Auto-generated method stub
     throw new UnsupportedOperationException("Unimplemented method 'getReservation'");
    }
}