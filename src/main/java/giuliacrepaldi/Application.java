package giuliacrepaldi;

import java.util.Scanner;

public class Application {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("Scegli un'operazione");
            System.out.println("Aggiungi un gioco");
            System.out.println("2. Cerca gioco per ID");
            System.out.println("3. Trova giochi con prezzi inferiori");
            System.out.println("4. Cerca giochi per numero di giocatori");
            System.out.println("5. Rimuovi un gioco tramite ID");
            System.out.println("6. Aggiorna un gioco a partire dall'ID");
            System.out.println("7. Conosci tutte le statistiche sui giochi");
            System.out.println("0. Esci");

            int scelta = sc.nextInt();

            switch (scelta) {
                case 0:
                    break;
                case 1:
                    break;
                case 2:
                    break;
                case 3:
                    break;
                case 4:
                    break;
                case 5:
                    break;
                case 6:
                    break;

            }
        }

    }
}
