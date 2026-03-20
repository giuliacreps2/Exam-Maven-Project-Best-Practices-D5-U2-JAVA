package giuliacrepaldi.entities;

import giuliacrepaldi.dropdown.TipologiaDiGioco;

import java.time.LocalDate;


public abstract class Gioco {
    private int contatore = 0;
    private long id;
    private String titolo;
    private LocalDate annoPubblicazione;
    private double prezzo;
    private TipologiaDiGioco tipologiaGioco;
    private int numMinGiocatori;
    private int numMaxGiocatori;

    public Gioco(long id, String titolo, LocalDate annoPubblicazione, double prezzo, TipologiaDiGioco tipologiaGioco) {
        this.id = ++contatore;
        this.titolo = titolo;
        this.annoPubblicazione = annoPubblicazione;
        this.prezzo = prezzo;
        this.tipologiaGioco = tipologiaGioco;
    }

    public Gioco(long id, String titolo, LocalDate annoPubblicazione, double prezzo, TipologiaDiGioco tipologiaGioco, int numMinGiocatori, int numMaxGiocatori) {
        this.id = ++contatore;
        this.titolo = titolo;
        this.annoPubblicazione = annoPubblicazione;
        this.prezzo = prezzo;
        this.tipologiaGioco = tipologiaGioco;
        this.numMinGiocatori = numMinGiocatori;
        this.numMaxGiocatori = numMaxGiocatori;
    }
}
