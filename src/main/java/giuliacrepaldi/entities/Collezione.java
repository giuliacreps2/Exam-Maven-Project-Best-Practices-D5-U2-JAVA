package giuliacrepaldi.entities;

import giuliacrepaldi.exceptions.IdNotFoundExcepetion;

import java.util.ArrayList;
import java.util.List;

public class Collezione {
    private List<Gioco> giochi = new ArrayList<>();

    //METODI
    //1.metodo per aggiungere un elemento (ma non con lo stesso id)
    List<Gioco> nuovoGioco(List<Gioco> collezione, Gioco gioco) throws IdNotFoundExcepetion {
        List<Gioco> nuovaCollezione = new ArrayList<>();
        if (gioco.getId() == -1) {
            System.out.println("Il formato id non è corretto");
            return null;
        } else if (gioco.getId() == 0) {
            throw new IdNotFoundExcepetion(gioco.getId());
        }
        for (int i = 0; i < collezione.size(); i++) {
            if (collezione.get(i).getId() == gioco.getId()) {
                System.out.println("Il formato id esiste già");
                return null;
            } else {
                nuovaCollezione.add(collezione.get(i));
            }
        }
        nuovaCollezione.add(gioco);
        return nuovaCollezione;
    }

    //2.metodo per ricerca ID
    public void ricercaGioco(List<Gioco> collezione, Gioco gioco) throws IdNotFoundExcepetion {
        boolean trovato = false;
        if (gioco.getId() == -1) {
            System.out.println("Il formato id non è corretto");
            return;
        } else if (gioco.getId() == 0) {
            throw new IdNotFoundExcepetion(gioco.getId());
        } else if (collezione.isEmpty()) {
            System.out.println("La collezione di giochi è vuota");
            return;
        }
        for (int i = 0; i < collezione.size(); i++) {
            if (collezione.get(i).getId() == gioco.getId()) {
                System.out.println("Il gioco è: " + gioco.getTitolo() + " e il suo id è: " + gioco.getId());
                return;
            }
        }
        System.out.println("Gioco non trovato");
    }

    //3.metodo per prezzo, deve ritornare quindi una lista di giochi
    // con prezzo inferiore al prezzo inserito

    //il metodo restituisce una List<Gioco>
    //Il mio metodo costruire
    //Il mio metodo finisce quando scorre tutta la lista
    //mi restituisce una lista nuova aggiornata
    //Se la ricerca mi dà risultato negativo stampo un messaggio, ma devo fare continuare il ciclo (?)


    public List<Gioco> trovaPrezzoInferiore(List<Gioco> collezione, double prezzo) {
        List<Gioco> giochiPrezzoInferiore = new ArrayList<>();
        for (int i = 0; i < collezione.size(); i++) {
            if (collezione.get(i).getPrezzo() <= prezzo) {
                giochiPrezzoInferiore.add(collezione.get(i));
            }
        }
        if (giochiPrezzoInferiore.isEmpty()) {
            System.out.println("Non c'è nessun gioco inferiore a questo prezzo");
        }
        return giochiPrezzoInferiore;
    }

    //4.ricerca per numero di giocatori
    //Il metodo restituisce una List<Gioco>
    //Il mio metodo costruisce
    //Il mio metodo finisce quando scorre tutta la lista
    //Mi restituisce una lista aggiornata
    //Se la mia ricerca mi dà risultato negativo stampo un messaggio.


    public List<Gioco> numeroGiocatori(List<Gioco> collezione, int numMinGiocatori, int numMaxGiocatori) {
        List<Gioco> listaGiochiPerGiocatori = new ArrayList<>();
        if (numMinGiocatori < 2) {
            System.out.println("La gioco deve avere un minimo di 2 giocatori");
            return null;
        }
        if (numMaxGiocatori > 12) {
            System.out.println("Il gioco deve rientrare tra 2 e 12");
            return null;
        }
        for (int i = 0; i < collezione.size(); i++) {
            if (collezione.get(i).getNumMinGiocatori() >= numMinGiocatori && collezione.get(i).getNumMaxGiocatori() <= numMaxGiocatori) {
                listaGiochiPerGiocatori.add(collezione.get(i));
            }
        }
        if (listaGiochiPerGiocatori.isEmpty()) {
            System.out.println("Non c'è nessun gioco con questo numero di giocatori");
        }
        return listaGiochiPerGiocatori;
    }

    //5.rimozione di un elemento dato un codice ID
    //Il metodo restituisce una List<Gioco>
    //Il mio metodo costruisce
    //Il mio metodo finisce quando scorre tutta la lista
    //Mi restituisce una lista aggiornata
    //Se la mia ricerca mi dà risultato negativo stampo un messaggio.

    //5.1 metodo con rimozione dalla lista originaria
    public List<Gioco> rimuoviGioco(List<Gioco> collezione, Gioco gioco) throws IdNotFoundExcepetion {
        boolean rimosso = false;
        if (gioco.getId() == -1) {
            System.out.println("Il formato id non è corretto");
            return null;
        } else if (gioco.getId() == 0) {
            throw new IdNotFoundExcepetion(gioco.getId());
        }
        for (int i = 0; i < collezione.size(); i++) {
            if (collezione.get(i).getId() == gioco.getId()) {
                rimosso = true;
                collezione.remove(collezione.get(i));
            }
        }
        if (!rimosso) {
            System.out.println("Nessun gioco è stato rimosso");
        }
        return collezione;
    }

//    //5.2 metodo con rimozione dalla lista originaria
//    public List<Gioco> rimuoviGioco(List<Gioco> collezione, Gioco gioco) throws IdNotFoundExcepetion {
//        List<Gioco> nuovaListaGiochi = new ArrayList<>();
//        if (gioco.getId() == -1) {
//            System.out.println("Il formato id non è corretto");
//            return null;
//        } else if (gioco.getId() == 0) {
//            throw new IdNotFoundExcepetion(gioco.getId());
//        }
//        for (int i = 0; i < collezione.size(); i++) {
//            if (collezione.get(i).getId() == gioco.getId()) {
//                collezione.remove(collezione.get(i));
//                nuovaListaGiochi.add(gioco);
//            }
//        }
//        return nuovaListaGiochi;
//    }
}
