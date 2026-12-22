package AdventOfCode.Anno2026;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Day1 {

    public static void risultato(ArrayList<Integer> lista) {
        int[] numeri = new int[lista.size()];

        for (int i = 0; i < numeri.length; i++) {
            numeri[i] = lista.get(i);
        }

        ArrayList<Integer> listaSenzaDoppi = new ArrayList<>();
        for (int i = 0; i < numeri.length; i++) {
            if (!listaSenzaDoppi.contains(numeri[i])) {
                listaSenzaDoppi.add(numeri[i]);
            }
        }

        ArrayList<Integer> listaQuanteVolte = new ArrayList<>();

        for (int i = 0; i < listaSenzaDoppi.size(); i++) {
            listaQuanteVolte.add(getQuanteVolte(numeri, listaSenzaDoppi.get(i)));
        }

        int min1 = trovaMin(listaQuanteVolte);
        int min2 = trovaMin(listaQuanteVolte);
        int min3 = trovaMin(listaQuanteVolte);

        int min = listaSenzaDoppi.get(min1) * listaSenzaDoppi.get(min2) * listaSenzaDoppi.get(min3);

        System.out.println(min);
    }

    public static int trovaMax(ArrayList<Integer> lista) {
        int max = 0;
        int posMax = 0;
        for (int i = 0; i < lista.size(); i++) {
            int temp = lista.get(i);
            if (max < temp) {
                max = temp;
                posMax = i;
            }
        }
        lista.remove(posMax);
        lista.add(posMax, 0);
        return posMax;
    }

    public static int trovaMin(ArrayList<Integer> lista) {
        int min = Integer.MAX_VALUE;
        int posMin = 0;
        for (int i = 0; i < lista.size(); i++) {
            int temp = lista.get(i);
            if (min > temp) {
                min = temp;
                posMin = i;
            }
        }
        lista.remove(posMin);
        lista.add(posMin, Integer.MAX_VALUE);
        return posMin;
    }

    public static int getQuanteVolte(int[] numeri, int numero) {
        int count = 0;
        for (int i = 0; i < numeri.length; i++) {
            if (numeri[i] == numero) count++;
        }
        return count;
    }

    public static ArrayList<Integer> leggiFile(String path) throws FileNotFoundException {
        Scanner s = new Scanner(new File(path));
        ArrayList<Integer> lista = new ArrayList<>();
        while (s.hasNextLine()) {
            String riga = s.nextLine().trim();
            if (!riga.isEmpty()) {
                lista.add(Integer.parseInt(riga));
            }
        }
        s.close();
        return lista;
    }

    public static void main(String[] args) throws Exception{
        String path = "AdventOfCode/Anno2026/Day1Input.txt";

        risultato(leggiFile(path));
    }
}