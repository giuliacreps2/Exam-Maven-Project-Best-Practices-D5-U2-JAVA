package giuliacrepaldi;

import giuliacrepaldi.dropdown.GenereVideogiochi;
import giuliacrepaldi.dropdown.PiattaformaVideogiochi;
import giuliacrepaldi.entities.Collezione;
import giuliacrepaldi.entities.Gioco;
import giuliacrepaldi.entities.GiocoDaTavolo;
import giuliacrepaldi.entities.Videogioco;
import giuliacrepaldi.exceptions.IdNotFoundException;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Application {

    public static void main(String[] args) throws IdNotFoundException {
        Scanner sc = new Scanner(System.in);
        List<Gioco> collezione = new ArrayList<>();
        Collezione c = new Collezione();
        System.out.println(collezione);
        double prezzo = 0;
        int numMinimo = 0;
        int numMassimo = 0;
        String titolo = null;
        LocalDate annoPubblicazione = null;
        int tipoGioco = 0;
        long id = 0;
        PiattaformaVideogiochi piattaforma = null;
        GenereVideogiochi genereVideogiochi = null;


        while (true) {
            System.out.println("Scegli un'operazione: ");
            System.out.println("1. Aggiungi un gioco");
            System.out.println("2. Cerca gioco per ID");
            System.out.println("3. Trova giochi con prezzi inferiori");
            System.out.println("4. Cerca giochi per numero di giocatori");
            System.out.println("5. Rimuovi un gioco tramite ID");
            System.out.println("6. Aggiorna un gioco a partire dall'ID");
            System.out.println("7. Conosci tutte le statistiche sui giochi");
            System.out.println("8. Stampa collezione");
            System.out.println("0. Esci");

            int scelta = sc.nextInt();

            switch (scelta) {
                case 0:
                    System.out.println("Ciao e grazie!");
                    System.exit(0);
                    break;
                case 1:
                    try {
                        System.out.println("Che tipo di gioco vuoi aggiungere?");
                        System.out.println("1. Videogioco");
                        System.out.println("2. Gioco da tavolo");
                        tipoGioco = sc.nextInt();

                        System.out.println("Inserisci un ID");
                        id = sc.nextLong();
                        sc.nextLine();
                        System.out.println("Inserisci un titolo");
                        titolo = sc.nextLine();
                        System.out.println("Inserisci la data di pubblicazione (es. 2021-01-03)");
                        annoPubblicazione = LocalDate.parse(sc.next());
                        System.out.println("Inserisci il prezzo");
                        prezzo = Double.parseDouble(sc.next().replace(",", "."));
                        sc.nextLine();
                        Gioco nuovoGioco2 = null;

                        switch (tipoGioco) {
                            case 1:
                                System.out.println("Scegli la piattaforma: ");
                                PiattaformaVideogiochi[] piattaforme = PiattaformaVideogiochi.values();
                                for (int i = 0; i < piattaforme.length; i++) {
                                    System.out.println(i + ". " + piattaforme[i]);
                                }
                                int sceltaPiattaforma = sc.nextInt();
                                piattaforma = piattaforme[sceltaPiattaforma];
                                System.out.println("Inserisci la durata in minuti");
                                long minuti = sc.nextLong();
                                Duration durata = Duration.ofMinutes(minuti);
                                System.out.println("Scegli il genere del videogioco");
                                GenereVideogiochi[] generi = GenereVideogiochi.values();
                                for (int i = 0; i < generi.length; i++) {
                                    System.out.println(i + ". " + generi[i]);
                                }
                                int sceltaGenere = sc.nextInt();
                                GenereVideogiochi genere = generi[sceltaGenere];
                                nuovoGioco2 = new Videogioco(id, titolo, annoPubblicazione, prezzo, piattaforma, durata, genere);
                                break;
                            case 2:
                                System.out.println("Inserisci il numero minimo di giocatori");
                                numMinimo = sc.nextInt();
                                sc.nextLine();
                                System.out.println("Inserisci il numero massimo di giocatori");
                                numMassimo = sc.nextInt();
                                sc.nextLine();
                                nuovoGioco2 = new GiocoDaTavolo(id, titolo, annoPubblicazione, prezzo, numMinimo, numMassimo);
                                break;
                        }
                        List<Gioco> nuovaCollezione = c.nuovoGioco2(collezione, nuovoGioco2);
                        if (nuovaCollezione != null) {
                            collezione = nuovaCollezione;
                            System.out.println("Gioco aggiunto con successo!");
                        }
                    } catch (IdNotFoundException e) {
                        System.out.println("Errore ID: " + e.getMessage());
                    } catch (DateTimeParseException e) {
                        System.out.println("Formato data non valido! Usa yyyy-MM-dd");
                    } catch (InputMismatchException e) {
                        System.out.println("Valore inserito non valido!");
                        sc.nextLine();
                    }
                    break;
                case 2:
                    try {
                        System.out.println("Inserisci l'ID del gioco");
                        id = sc.nextLong();
                        sc.nextLine();
                        c.ricercaGioco2(collezione, id);
                    } catch (IdNotFoundException e) {
                        System.out.println("Errore ID: " + e.getMessage());
                    } catch (DateTimeParseException e) {
                        System.out.println("Formato data non valido! Usa yyyy-MM-dd");
                    } catch (InputMismatchException e) {
                        System.out.println("Valore inserito non valido!");
                        sc.nextLine();
                    }
                    break;
                case 3:
                    System.out.println("Inserisci il prezzo massimo:");
                    prezzo = sc.nextDouble();
                    List<Gioco> giochiEconomici = c.trovaPrezzoInferiore2(collezione, prezzo);
                    System.out.println(giochiEconomici);
                    break;
                case 4:
                    System.out.println("Inserisci il numero minimo di giocatori: ");
                    numMinimo = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Inserisci il numero massimo di giocatori: ");
                    numMassimo = sc.nextInt();
                    sc.nextLine();
                    List<Gioco> giochiPerGiocatori = c.numeroGiocatori2(collezione, numMinimo, numMassimo);
                    System.out.println(giochiPerGiocatori);
                    break;
                case 5:
                    try {
                        System.out.println("Inserisci l'id del gioco che vuoi eliminare");
                        id = sc.nextLong();
                        sc.nextLine();
                        List<Gioco> giocoEliminato = c.rimuoviGioco2(collezione, id);
                        if (giocoEliminato != null) {
                            collezione = giocoEliminato;
                            System.out.println("Gioco eliminato con successo!");
                        }
                    } catch (IdNotFoundException e) {
                        System.out.println("Errore ID: " + e.getMessage());
                    } catch (DateTimeParseException e) {
                        System.out.println("Formato data non valido! Usa yyyy-MM-dd");
                    } catch (InputMismatchException e) {
                        System.out.println("Valore inserito non valido!");
                        sc.nextLine();
                    }
                    break;
                case 6:
                    try {
                        System.out.println("Che tipo di gioco vuoi aggiornare?");
                        System.out.println("1. Videogioco");
                        System.out.println("2. Gioco da tavolo");
                        tipoGioco = sc.nextInt();

                        System.out.println("Inserisci un ID");
                        id = sc.nextLong();
                        sc.nextLine();
                        System.out.println("Inserisci un titolo");
                        titolo = sc.nextLine();
                        System.out.println("Inserisci la data di pubblicazione (es. 2021-01-03)");
                        annoPubblicazione = LocalDate.parse(sc.next());
                        System.out.println("Inserisci il prezzo");
                        prezzo = Double.parseDouble(sc.next().replace(",", "."));
                        sc.nextLine();
                        Gioco giocoAggiornato = null;

                        switch (tipoGioco) {
                            case 1:
                                System.out.println("Scegli la piattaforma: ");
                                PiattaformaVideogiochi[] piattaforme = PiattaformaVideogiochi.values();
                                for (int i = 0; i < piattaforme.length; i++) {
                                    System.out.println(i + ". " + piattaforme[i]);
                                }
                                int sceltaPiattaforma = sc.nextInt();
                                piattaforma = piattaforme[sceltaPiattaforma];
                                System.out.println("Inserisci la durata in minuti");
                                long minuti = sc.nextLong();
                                Duration durata = Duration.ofMinutes(minuti);
                                System.out.println("Scegli il genere del videogioco");
                                GenereVideogiochi[] generi = GenereVideogiochi.values();
                                for (int i = 0; i < generi.length; i++) {
                                    System.out.println(i + ". " + generi[i]);
                                }
                                int sceltaGenere = sc.nextInt();
                                GenereVideogiochi genere = generi[sceltaGenere];
                                giocoAggiornato = new Videogioco(id, titolo, annoPubblicazione, prezzo, piattaforma, durata, genere);
                                break;
                            case 2:
                                System.out.println("Inserisci il numero minimo di giocatori");
                                numMinimo = sc.nextInt();
                                sc.nextLine();
                                System.out.println("Inserisci il numero massimo di giocatori");
                                numMassimo = sc.nextInt();
                                sc.nextLine();
                                giocoAggiornato = new GiocoDaTavolo(id, titolo, annoPubblicazione, prezzo, numMinimo, numMassimo);
                                break;
                        }
                        List<Gioco> nuovaCollezione2 = c.aggiornaGioco(collezione, id, giocoAggiornato);
                        if (nuovaCollezione2 != null) {
                            collezione = nuovaCollezione2;
                            System.out.println("Gioco aggiornato con successo!");
                        }
                    } catch (IdNotFoundException e) {
                        System.out.println("Errore ID: " + e.getMessage());
                    } catch (DateTimeParseException e) {
                        System.out.println("Formato data non valido! Usa yyyy-MM-dd");
                    } catch (InputMismatchException e) {
                        System.out.println("Valore inserito non valido!");
                        sc.nextLine();
                    }
                    break;
                case 7:
                    System.out.println("Conosci tutte le statistiche sulla collezione giochi");
                    c.statisticheGiochi(collezione);
                    break;
                case 8:
                    System.out.println(collezione);
                    break;

            }
        }

    }
}
