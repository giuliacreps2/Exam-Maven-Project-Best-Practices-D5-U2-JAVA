package giuliacrepaldi.exceptions;

public class IdNotFoundException extends Exception {

    public IdNotFoundException(long id) {
        super("Gioco con id:" + id + ", non trovato");
    }
}

