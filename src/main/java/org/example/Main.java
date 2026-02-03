package it.sportovunque;

import it.sportovunque.model.*;
import it.sportovunque.service.GestioneFile;

import java.time.LocalDate;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        System.out.println("Benvenuto in SportOvunque!");

        List<Palestra> palestre =
                GestioneFile.leggiPalestre("src/main/resources/palestre.json");

        Palestra palestra = palestre.get(0);
        Attivita attivita = palestra.getAttivita().get(0);

        Prenotazione p = new Prenotazione(LocalDate.now(), attivita);

        if (p.conferma()) {
            Pagamento pagamento = new Pagamento(attivita.getPrezzo());
            pagamento.effettuaPagamento();
            System.out.println("Prenotazione confermata!");
        } else {
            System.out.println("Posti esauriti.");
        }
    }
}
