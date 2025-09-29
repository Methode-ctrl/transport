package model;

import java.util.Date;

public class Ticket {
    private int id_ticket;
    private String numero;
    private double prix;
    private Date date_emission;
    private int id_reservation;

    public Ticket() {}

    public Ticket(int id_ticket, String numero, double prix, Date date_emission, int id_reservation) {
        this.id_ticket = id_ticket;
        this.numero = numero;
        this.prix = prix;
        this.date_emission = date_emission;
        this.id_reservation = id_reservation;
    }

    public int getId_ticket() { return id_ticket; }
    public void setId_ticket(int id_ticket) { this.id_ticket = id_ticket; }

    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }

    public double getPrix() { return prix; }
    public void setPrix(double prix) { this.prix = prix; }

    public Date getDate_emission() { return date_emission; }
    public void setDate_emission(Date date_emission) { this.date_emission = date_emission; }

    public int getId_reservation() { return id_reservation; }
    public void setId_reservation(int id_reservation) { this.id_reservation = id_reservation; }
}
