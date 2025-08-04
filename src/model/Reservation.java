package model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Reservation {
    private int id_reservation;
    private Voyageur voyageur;
    private Trajet trajet;
    private String statut;
    private LocalDate dateReservation;

    // Constructeur complet
    public Reservation(int id_reservation, Voyageur voyageur, Trajet trajet, String statut, LocalDate dateReservation) {
        this.id_reservation = id_reservation;
        this.voyageur = voyageur;
        this.trajet = trajet;
        this.statut = statut;
        this.dateReservation = dateReservation;
    }

    // Constructeur sans ID (cas de création avant insertion en BDD)
    public Reservation(Voyageur voyageur, Trajet trajet, String statut, LocalDate dateReservation) {
        this(-1, voyageur, trajet, statut, dateReservation);
    }

    // Getters de base
    public int getId_reservation() {
        return id_reservation;
    }

    public Voyageur getVoyageur() {
        return voyageur;
    }

    public Trajet getTrajet() {
        return trajet;
    }

    public String getStatut() {
        return statut;
    }

    public LocalDate getDateReservation() {
        return dateReservation;
    }

    // Setters
    public void setId_reservation(int id_reservation) {
        this.id_reservation = id_reservation;
    }

    public void setVoyageur(Voyageur voyageur) {
        this.voyageur = voyageur;
    }

    public void setTrajet(Trajet trajet) {
        this.trajet = trajet;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public void setDateReservation(LocalDate dateReservation) {
        this.dateReservation = dateReservation;
    }

    // 🔥 MÉTHODES UTILITAIRES CORRIGÉES (une seule version de chaque)

    /**
     * Retourne le nom complet du voyageur formaté avec gestion des valeurs null
     */
    public String getVoyageurNomComplet() {
        if (this.voyageur == null) {
            return "Voyageur inconnu";
        }
        
        String nom = this.voyageur.getNom();
        String prenom = this.voyageur.getPrenom();
        
        // 🔥 CORRECTION: Gestion des valeurs null et "null" string
        if (nom == null || nom.equals("null") || nom.trim().isEmpty()) {
            nom = "Nom inconnu";
        }
        if (prenom == null || prenom.equals("null")) {
            prenom = "";
        }
        
        return (nom + " " + prenom).trim();
    }

    /**
     * Retourne la description du trajet formatée avec gestion des valeurs null
     */
    public String getTrajetDescription() {
        if (this.trajet == null) {
            return "Trajet non défini";
        }
        
        String depart = this.trajet.getVilleDepart();
        String arrivee = this.trajet.getVilleArrivee();
        
        // 🔥 CORRECTION: Gestion des valeurs null et "null" string
        if (depart == null || depart.equals("null") || depart.trim().isEmpty()) {
            depart = "Départ ?";
        }
        if (arrivee == null || arrivee.equals("null") || arrivee.trim().isEmpty()) {
            arrivee = "Arrivée ?";
        }
        
        return depart + " → " + arrivee;
    }

    /**
     * Retourne la date de réservation formatée
     */
    public String getDateReservationFormatted() {
        if (this.dateReservation == null) {
            return "Date inconnue";
        }
        
        try {
            // Format français : DD/MM/YYYY
            return this.dateReservation.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        } catch (Exception e) {
            return this.dateReservation.toString();
        }
    }

    /**
     * Retourne le statut avec une icône
     */
    public String getStatutStyled() {
        if (statut == null || statut.equals("null")) {
            return "📋 Non défini";
        }

        String statutLower = statut.toLowerCase().trim();
        switch (statutLower) {
            case "confirmé":
            case "confirme":
                return "✅ Confirmé";
            case "en attente":
            case "en_attente":
                return "⏳ En attente";
            case "annulé":
            case "annule":
                return "❌ Annulé";
            default:
                return "📋 " + statut;
        }
    }

    /**
     * Alias pour getId_reservation() (compatibilité)
     */
    public int getId() {
        return getId_reservation();
    }

    @Override
    public String toString() {
        return "Reservation{" +
                "id_reservation=" + id_reservation +
                ", voyageur=" + getVoyageurNomComplet() +
                ", trajet=" + getTrajetDescription() +
                ", statut='" + statut + '\'' +
                ", dateReservation=" + getDateReservationFormatted() +
                '}';
    }
}