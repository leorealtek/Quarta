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

        if (direzione == 'L') a = (adesso - quanto < 0) ? (adesso - quanto) + 100: adesso - quanto;
        else a = (adesso + quanto >= 100) ? (adesso + quanto) - 100 : adesso + quanto;
        while (a >= 100) {
            a -= 100;
            quante++;
        }
        while (a < 0) {
            a += 100;
            quante++;
        }

        array[0] = a;
        array[1] = quante;
        return array;
    }

    public static void risultato(ArrayList<String> lista) {
        int counter = 0;
        int adesso = 50;
        int quante = 0;

        for (int i = 0; i < lista.size(); i++) {
            adesso = calcolaDirezione(adesso, lista.get(i))[0];
            if (adesso == 0) counter++;
            quante += calcolaDirezione(adesso, lista.get(i))[1];
        }

        System.out.println(counter);
        System.out.println(quante);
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