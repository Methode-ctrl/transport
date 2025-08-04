package views.components;

import javax.swing.table.AbstractTableModel;

import model.Reservation;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

public class ReservationTableModel extends AbstractTableModel {

    private List<Reservation> reservations = new ArrayList<>();
    private final String[] columnNames = {"ID", "Voyageur", "Trajet", "Statut", "Date réservation"};

    public void setReservations(List<Reservation> reservations) {
        this.reservations = reservations;
        fireTableDataChanged();
    }

    @Override
    public int getRowCount() {
        return reservations.size();
    }

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    @Override
    public String getColumnName(int column) {
        return columnNames[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Reservation r = reservations.get(rowIndex);
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        switch (columnIndex) {
            case 0:
                return r.getId();
            case 1:
                // Sécurité : vérifier que voyageur n'est pas null
                if (r.getVoyageur() != null) {
                    return r.getVoyageur().getNom() + " " + r.getVoyageur().getPrenom();
                } else {
                    return "N/A";
                }
            case 2:
                // Sécurité : vérifier que trajet n'est pas null
                if (r.getTrajet() != null) {
                    return r.getTrajet().getVilleDepart() + " - " + r.getTrajet().getVilleArrivee();
                } else {
                    return "N/A";
                }
            case 3:
                return formatStatut(r.getStatut());
            case 4:
                return sdf.format(r.getDateReservation());
            default:
                return null;
        }
    }

    private String formatStatut(String statut) {
        switch (statut) {
            case "en_attente":
                return "🕒 En attente";
            case "confirmee":
                return "✅ Confirmée";
            case "annulee":
                return "❌ Annulée";
            case "expiree":
                return "⏳ Expirée";
            default:
                return statut;
        }
    }

    public Reservation getReservationAt(int rowIndex) {
        return reservations.get(rowIndex);
    }
}
