package giuliacrepaldi.entities;

import giuliacrepaldi.dropdown.GenereVideogiochi;
import giuliacrepaldi.dropdown.PiattaformaVideogiochi;
import giuliacrepaldi.dropdown.TipologiaDiGioco;

import java.time.Duration;
import java.time.LocalDate;


public class Videogioco extends Gioco {
    private PiattaformaVideogiochi piattaforma;
    private Duration durata;
    private GenereVideogiochi genere;

    //Costruttore

    public Videogioco(long id, String titolo, double prezzo) {
        super(id, titolo, prezzo);
    }

    public Videogioco(long id, String titolo, LocalDate annoPubblicazione, double prezzo, TipologiaDiGioco tipologiaGioco) {
        super(id, titolo, annoPubblicazione, prezzo, tipologiaGioco);
    }

    //Getter
    public PiattaformaVideogiochi getPiattaforma() {
        return piattaforma;
    }

    public Duration getDurata() {
        return durata;
    }

    public GenereVideogiochi getGenere() {
        return genere;
    }

    @Override
    public long getId() {
        return super.getId();
    }


    @Override
    public String toString() {
        return "Videogiochi{" +
                super.toString() +
                ", piattaforma=" + piattaforma +
                ", durata=" + durata +
                ", genere=" + genere +
                "} ";
    }
}
