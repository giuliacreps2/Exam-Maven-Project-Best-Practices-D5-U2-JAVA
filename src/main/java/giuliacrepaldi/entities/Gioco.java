package giuliacrepaldi.entities;

import java.time.LocalDate;


public abstract class Gioco {
    private long id;
    private String titolo;
    private LocalDate annoPubblicazione;
    private double prezzo;
    private int numMinGiocatori;
    private int numMaxGiocatori;

    //Costruttore
    public Gioco(long id, String titolo, double prezzo) {
        this.id = id;
        this.titolo = titolo;
        this.prezzo = prezzo;
    }

    public Gioco(long id, String titolo, LocalDate annoPubblicazione, double prezzo) {
        this.id = id;
        this.titolo = titolo;
        this.annoPubblicazione = annoPubblicazione;
        this.prezzo = prezzo;
    }

    public Gioco(long id, String titolo, LocalDate annoPubblicazione, double prezzo, int numMinGiocatori, int numMaxGiocatori) {
        this.id = id;
        this.titolo = titolo;
        this.annoPubblicazione = annoPubblicazione;
        this.prezzo = prezzo;
        this.numMinGiocatori = numMinGiocatori;
        this.numMaxGiocatori = numMaxGiocatori;
    }

    public Gioco() {
        this.id = id;
        this.titolo = titolo;
        this.prezzo = prezzo;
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

    public int getNumMinGiocatori() {
        return numMinGiocatori;
    }

    public int getNumMaxGiocatori() {
        return numMaxGiocatori;
    }

    @Override
    public String toString() {
        return "Gioco{" +
                ", id=" + id +
                ", titolo='" + titolo + '\'' +
                ", annoPubblicazione=" + annoPubblicazione +
                ", prezzo=" + prezzo +
                ", numMinGiocatori=" + numMinGiocatori +
                ", numMaxGiocatori=" + numMaxGiocatori +
                '}';
    }
}
