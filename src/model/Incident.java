package model;

import java.time.LocalDate;

public class Incident {
    private int id;
    private String typeIncid;
    private LocalDate dateIncid;
    private String localisation;
    private int idEmploye;

    public Incident() {
    }

    public Incident(int id, String typeIncid, LocalDate dateIncid, String localisation, int idEmploye) {
        this.id = id;
        this.typeIncid = typeIncid;
        this.dateIncid = dateIncid;
        this.localisation = localisation;
        this.idEmploye = idEmploye;
    }

    // Getters et Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTypeIncid() { return typeIncid; }
    public void setTypeIncid(String typeIncid) { this.typeIncid = typeIncid; }

    public LocalDate getDateIncid() { return dateIncid; }
    public void setDateIncid(LocalDate dateIncid) { this.dateIncid = dateIncid; }

    public String getLocalisation() { return localisation; }
    public void setLocalisation(String localisation) { this.localisation = localisation; }

    public int getIdEmploye() { return idEmploye; }
    public void setIdEmploye(int idEmploye) { this.idEmploye = idEmploye; }

    // Pour compatibilité avec IncidentAdminListView
    public int getIdIncident() {
        return id;
    }

    // Si tu veux afficher le nom d'un employé, tu dois faire un lien via l'objet Employe (à ajouter selon tes besoins)
    public String getEmploye() {
        return "Employé #" + idEmploye; // ou tu retournes une propriété si tu charges l'objet Employe plus tard
    }
}
