package it.sportovunque.model;

import java.util.List;

public class Palestra {

    private int idPalestra;
    private String nome;
    private String citta;
    private String indirizzo;
    private List<Attivita> attivita;

    public List<Attivita> getAttivita() {
        return attivita;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public String toString() {
        return nome + " - " + citta + " (" + indirizzo + ")";
    }
}
