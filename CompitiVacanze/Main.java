package CompitiVacanze;

import Lists.List;
import Lists.Albero;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        Genealogia g = new Genealogia("CompitiVacanze/genealogia.csv");
        List<Albero<Persona>> alberi = g.getAlberiGenealogici();

        if (alberi.isEmpty()) {
            System.out.println("Non sono presenti alberi genealogici.");
            s.close();
            return;
        }

        System.out.println("Capostipiti disponibili:");

        for (Albero<Persona> a : alberi) {
            Persona capostipite = a.estraiBFS().get(0);
            System.out.println(capostipite.getID() + " - " + capostipite);
        }

        System.out.print("\nInserisci l'ID del capostipite da visualizzare: ");
        String scelta = s.nextLine();

        boolean trovato = false;

        for (Albero<Persona> a : alberi) {
            Persona capostipite = a.estraiBFS().get(0);

            if (capostipite.getID().equals(scelta)) {
                System.out.println("\nAlbero genealogico di " + capostipite.getNomeCompleto()+ ":");
                a.estraiBFS().printLine();
                trovato = true;
                break;
            }
        }

        if (!trovato) {
            System.out.println("Nessun capostipite trovato con questo ID.");
        }

        s.close();
    }
}