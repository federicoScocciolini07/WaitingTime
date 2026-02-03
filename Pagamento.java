package it.sportovunque.model;

public class Pagamento {

    private double importo;

    public Pagamento(double importo) {
        this.importo = importo;
    }

    public void effettuaPagamento() {
        System.out.println("Pagamento effettuato: €" + importo);
    }
}
