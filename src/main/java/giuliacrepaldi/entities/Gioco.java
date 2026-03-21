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

    //Costruttore
    public Gioco(long id, String titolo, double prezzo) {
        this.id = ++contatore;
        this.titolo = titolo;
        this.prezzo = prezzo;
    }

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

    //Getter
    public long getId() {
        return id;
    }

    //Setter
    public void setId(long id) {
        this.id = id;
    }

    public String getTitolo() {
        return titolo;
    }

    public LocalDate getAnnoPubblicazione() {
        return annoPubblicazione;
    }

    public double getPrezzo() {
        return prezzo;
    }

    public TipologiaDiGioco getTipologiaGioco() {
        return tipologiaGioco;
    }

    public int getNumMinGiocatori() {
        return numMinGiocatori;
    }

    public int getNumMaxGiocatori() {
        return numMaxGiocatori;
    }

    @Override
    public String toString() {
        return "Gioco{" +
                "contatore=" + contatore +
                ", id=" + id +
                ", titolo='" + titolo + '\'' +
                ", annoPubblicazione=" + annoPubblicazione +
                ", prezzo=" + prezzo +
                ", tipologiaGioco=" + tipologiaGioco +
                ", numMinGiocatori=" + numMinGiocatori +
                ", numMaxGiocatori=" + numMaxGiocatori +
                '}';
    }
}
