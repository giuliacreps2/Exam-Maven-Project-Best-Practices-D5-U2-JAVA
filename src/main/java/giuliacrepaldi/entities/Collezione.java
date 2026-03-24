package giuliacrepaldi.entities;

import giuliacrepaldi.exceptions.IdNotFoundException;

import java.util.*;

public class Collezione extends Gioco {

    public Collezione(long id, String titolo, double prezzo) {
        super(id, titolo, prezzo);
    }

    public Collezione() {
        super();
    }


    //METODI
    //1.metodo per aggiungere un elemento (ma non con lo stesso id)
    public List<Gioco> nuovoGioco(List<Gioco> collezione, Gioco gioco) throws IdNotFoundException {
        List<Gioco> nuovaCollezione = new ArrayList<>(collezione);
        if (gioco.getId() == -1) {
            System.out.println("Il formato id non è corretto");
            return null;
        } else if (gioco.getId() == 0) {
            throw new IdNotFoundException(gioco.getId());
            // throw new IdNotFoundException(gioco.getId());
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

    //1.1 metodo con gli streams e lamba function
    public List<Gioco> nuovoGioco2(List<Gioco> collezione, Gioco gioco) throws IdNotFoundException {
        if (gioco.getId() == -1) {
            System.out.println("Il formato id non è corretto");
            return null;
        } else if (gioco.getId() == 0) {
            throw new IdNotFoundException(gioco.getId());
        }
        boolean idGioco = collezione.stream().anyMatch(g -> g.getId() == gioco.getId());
        if (idGioco) {
            System.out.println("Esiste già questo id");
            return null;
        }
        List<Gioco> nuovaCollezione = new ArrayList<>(collezione);
        nuovaCollezione.add(gioco);
        return nuovaCollezione;
    }


    //2.metodo per ricerca ID
    public void ricercaGioco(List<Gioco> collezione, Gioco gioco) throws IdNotFoundException {
        boolean trovato = false;
        if (gioco.getId() == -1) {
            System.out.println("Il formato id non è corretto");
            return;
        } else if (gioco.getId() == 0) {
            throw new IdNotFoundException(gioco.getId());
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

    //2.1 metodo con gli streams e lamba
    public void ricercaGioco2(List<Gioco> collezione, long id) throws IdNotFoundException {
        if (id == -1) {
            System.out.println("Il formato id non è corretto");
            return;
        } else if (id == 0) {
            throw new IdNotFoundException(id);
        } else if (collezione.isEmpty()) {
            System.out.println("La collezione di giochi è vuota");
            return;
        }
        Optional<Gioco> risultato = collezione.stream().filter(g -> g.getId() == id).findFirst();
        risultato.ifPresentOrElse(
                g -> System.out.println("Il gioco è: " + g.getTitolo() + " e il suo id è: " + g.getId()),
                () -> System.out.println("Gioco non trovato")
        );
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

    //3.1 metodo con gli streams e lamba
    public List<Gioco> trovaPrezzoInferiore2(List<Gioco> collezione, double prezzo) {
        List<Gioco> comparatorePrezzi = collezione.stream().filter(g -> g.getPrezzo() <= prezzo).toList();
        if (comparatorePrezzi.isEmpty()) {
            System.out.println("Non c'è nessun gioco inferiore a questo prezzo");
        }
        return comparatorePrezzi;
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

    //4.1 metodo con gli streams e lamba
    public List<Gioco> numeroGiocatori2(List<Gioco> collezione, int numMinGiocatori, int numMaxGiocatori) {
        if (numMinGiocatori < 2) {
            System.out.println("La gioco deve avere un minimo di 2 giocatori");
            return null;
        }
        if (numMaxGiocatori > 12) {
            System.out.println("Il gioco deve rientrare tra 2 e 12");
            return null;
        }
        List<Gioco> listaNumeroGiocatori = collezione.stream().filter(g -> g.getNumMinGiocatori() >= numMinGiocatori && g.getNumMaxGiocatori() <= numMaxGiocatori).sorted().toList();
        if (listaNumeroGiocatori.isEmpty()) {
            System.out.println("Non esiste nessun gioco corrispondente");
        }
        return listaNumeroGiocatori;
    }

    //5.rimozione di un elemento dato un codice ID
    //Il metodo restituisce una List<Gioco>
    //Il mio metodo costruisce
    //Il mio metodo finisce quando scorre tutta la lista
    //Mi restituisce una lista aggiornata
    //Se la mia ricerca mi dà risultato negativo stampo un messaggio.
    //5.1 metodo con rimozione dalla lista originaria
    public List<Gioco> rimuoviGioco(List<Gioco> collezione, Gioco gioco) throws IdNotFoundException {
        boolean rimosso = false;
        if (gioco.getId() == -1) {
            System.out.println("Il formato id non è corretto");
            return null;
        } else if (gioco.getId() == 0) {
            throw new IdNotFoundException(gioco.getId());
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

    //5.1.1 metodo con gli streams e lamba
    public List<Gioco> rimuoviGioco2(List<Gioco> collezione, long id) throws IdNotFoundException {
        if (id == -1) {
            System.out.println("Il formato id non è corretto");
            return null;
        } else if (id == 0) {
            throw new IdNotFoundException(id);
        }
        List<Gioco> eliminaGioco = collezione.stream().filter(g -> !(g.getId() == id)).toList();
        if (eliminaGioco.size() == collezione.size()) {
            System.out.println("Nessun gioco è stato rimosso");
        }
        return eliminaGioco;
    }

    //5.2 metodo con rimozione dalla lista originaria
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


    //6.aggiornamento di un elemento esistente dato l'ID
    public List<Gioco> aggiornaGioco(List<Gioco> collezione, long id, Gioco giocoAggiornato) throws IdNotFoundException {
        if (giocoAggiornato.getId() == -1) {
            System.out.println("Il formato id non è corretto");
            return null;
        } else if (giocoAggiornato.getId() == 0) {
            throw new IdNotFoundException(giocoAggiornato.getId());
            //throw new IdNotFoundExcepetion(giocoAggiornato.getId());
        }
        return collezione.stream().map(g -> g.getId() == id ? giocoAggiornato : g).toList();
    }


    //7.statistiche della collezione: stampa il numero totale di videogiochi e giochi da tavolo presenti, il gioco
    //con il prezzo più alto e la medie dei prezzi di tutti gli elementi.
    public void statisticheGiochi(List<Gioco> collezione) {
        List<Gioco> totaleVideogiochi = collezione.stream().filter(g -> g instanceof Videogioco).toList();
        System.out.println("Totale Videogiochi è di: " + totaleVideogiochi.size());
        List<Gioco> totaleGiochiDaTavolo = collezione.stream().filter(g -> g instanceof GiocoDaTavolo).toList();
        System.out.println("Totale Giochi da Tavolo è di: " + totaleGiochiDaTavolo.size());
//        OptionalDouble prezzoMassimo = collezione.stream().mapToDouble(Gioco::getPrezzo).max();
//        System.out.println("Il gioco con il prezzo massimo è: " + Gioco.getTitolo() + prezzoMassimo);
        Optional<Gioco> prezzoMassimo = collezione.stream().max(Comparator.comparingDouble(Gioco::getPrezzo));
        prezzoMassimo.ifPresent(g -> System.out.println("Il gioco con il prezzo massimo è: " + g.getTitolo() + " " + g.getPrezzo()));
        OptionalDouble mediaPrezziGiochi = collezione.stream().mapToDouble(Gioco::getPrezzo).average();
        mediaPrezziGiochi.ifPresent(m -> System.out.println("Il prezzo medio è: " + m));

    }

}
