package AdventOfCode;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Day2 {

    private static int calcolaPasso(String c1, String c2) {
        if (c1.equals(c2)) return 6;

        String lettere = "roygbv";
        
        int index1 = lettere.indexOf(c1);
        int index2 = lettere.indexOf(c2);

        if (index1 < index2) return index2 - index1;

        else return (index2 - index1) + 6;
    }

    public static void risultato(String input) {
        int risultato = 0;
        for (int i = 0; i < input.length() - 1; i++) {
            risultato += calcolaPasso(input.charAt(i) + "", input.charAt(i + 1) + "");
        }
        System.out.println(risultato);
    }

    public static void risultato2(String input) {
        String lettere = "roygbv";
        int distanzaTotale = 0;
        input = input.substring(1);
        for (int i = 0; i < lettere.length(); i++) {
            int quante = 0;
            for (int j = 0; j < input.length(); j++) {
                if (lettere.charAt(i) == input.charAt(j)){
                    quante++;
                }
            }
            if (i != 0) distanzaTotale += 5 + (quante - 1) * 6;
            else distanzaTotale += quante * 6;
        }
        System.out.println(distanzaTotale);
    }

    public static String leggiFile(String path) throws FileNotFoundException {
        Scanner s = new Scanner(new File(path));
        String lettere = "r";
        while (s.hasNextLine()) {
            String riga = s.nextLine().trim();
            if (!riga.isEmpty()) {
                lettere += riga;
            }
        }
        s.close();
        return lettere;
    }

    public static void main(String[] args) throws FileNotFoundException {
        risultato2(leggiFile("AdventOfCode/Day2Input.txt"));
    }
}