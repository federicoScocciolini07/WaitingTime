package it.sportovunque.model;

public class Abbonato {

    private String nome;
    private boolean abbonamentoAttivo = true;

    public boolean isAbbonamentoAttivo() {
        return abbonamentoAttivo;
    }

    public String getNome() {
        return nome;
    }
}
