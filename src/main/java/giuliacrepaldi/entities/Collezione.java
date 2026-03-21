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

}
