package AdventOfCode.Anno2025;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Day1 {
    public static int[] calcolaDirezione(int adesso, String spostamento) {
        int[] array = new int[2];
        char direzione = spostamento.charAt(0);
        int quanto = Integer.valueOf(spostamento.substring(1));
        int a;
        int quante = 0;

        if (direzione == 'L') {
            if (adesso == 0 && quanto > 0) {
                quante--; 
            }

            if (adesso - quanto < 0) {
                a = adesso - quanto + 100;
                quante++;
            }
            else a = adesso - quanto;
        }
        else {
            if (adesso + quanto >= 100) {
                a = adesso + quanto - 100;
                quante++;
            }
            else a = adesso + quanto;
        }

        while (a >= 100) {
            a -= 100;
            quante++;
        }

        while (a < 0) {
            a += 100;
            quante++;
        }

        if (direzione == 'L' && a == 0) quante++;

        array[0] = a;
        array[1] = quante;
        return array;
    }

    public static void risultato(ArrayList<String> lista) {
        int counter = 0;
        int adesso = 50;

        for (int i = 0; i < lista.size(); i++) {
            int[] res = calcolaDirezione(adesso, lista.get(i));
            adesso = res[0];
            counter += res[1];
        }

        System.out.println(counter);
    }

    public static ArrayList<String> leggiFile(String path) throws FileNotFoundException {
        Scanner s = new Scanner(new File(path));
        ArrayList<String> lista = new ArrayList<>();
        while (s.hasNextLine()) {
            String riga = s.nextLine().trim();
            if (!riga.isEmpty()) {
                lista.add(riga);
            }
        }
        s.close();
        return lista;
    }

    public static void main(String[] args) throws FileNotFoundException {
        risultato(leggiFile("AdventOfCode/Anno2025/Day1Input.txt"));
    }
}