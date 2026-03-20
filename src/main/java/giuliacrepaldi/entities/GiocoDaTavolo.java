package giuliacrepaldi.entities;

import giuliacrepaldi.dropdown.TipologiaDiGioco;

import java.time.Duration;
import java.time.LocalDate;

public class GiocoDaTavolo extends Gioco {
    private Duration durataPartitaMedia;

    public GiocoDaTavolo(long id, String titolo, LocalDate annoPubblicazione, double prezzo, TipologiaDiGioco tipologiaGioco, int numMinGiocatori, int numMaxGiocatori) {
        super(id, titolo, annoPubblicazione, prezzo, tipologiaGioco, numMinGiocatori, numMaxGiocatori);
    }

    public GiocoDaTavolo(int i, String titolo, LocalDate annoPubblicazione, double prezzo, int numMinGiocatori, int numMaxGiocatori, TipologiaDiGioco tipologiaGioco, Duration durataPartitaMedia) {
        super(0, titolo, annoPubblicazione, prezzo, tipologiaGioco, numMinGiocatori, numMaxGiocatori);
        this.durataPartitaMedia = durataPartitaMedia;
    }

}
