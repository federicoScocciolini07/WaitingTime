package it.sportovunque.model;

public class Attivita {

    private String tipologia;
    private String giornoSettimana;
    private String orario;
    private double prezzo;
    private int maxPosti;
    private int postiOccupati = 0;

    public boolean disponibile() {
        return postiOccupati < maxPosti;
    }

    public void prenota() {
        if (disponibile()) {
            postiOccupati++;
        }
    }

    public double getPrezzo() {
        return prezzo;
    }

    @Override
    public String toString() {
        return tipologia + " " + giornoSettimana + " " + orario +
                " (" + postiOccupati + "/" + maxPosti + ")";
    }
}
