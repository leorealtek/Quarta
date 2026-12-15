package AdventOfCode;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Day2 {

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
}