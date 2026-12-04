package AdventOfCode;

import java.util.ArrayList;

public class Day1 {

    public static int[] numeroPiuContenuto(int[] numeri) {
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

        
    }

    public static int getQuanteVolte(int[] numeri, int numero) {
        int count = 0;
        for (int i = 0; i < numeri.length; i++) {
            if (numeri[i] == numero) count++;
        }
        return count;
    }
}