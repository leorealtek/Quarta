package CompitiVacanze;

import Lists.List;
import Lists.Albero;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Genealogia {
    private String path;
    private List<Persona> capostipiti;
    private List<Persona> persone;
    private List<Albero<Persona>> alberiGenealogici;

    public Genealogia(String path) {
        this.path = path;
        this.capostipiti = new List<>();
        this.persone = new List<>();
        this.alberiGenealogici = new List<>();
        try {
            leggiFile();
        } catch (FileNotFoundException e) {
            System.out.println("Il file a " + path + " non esiste.");
        }
        riempiAlberi();
    }

    private void leggiFile() throws FileNotFoundException {
        Scanner s = new Scanner(new File(path));
        List<String> ID = new List<>();

        while(s.hasNextLine()) {
            String line = s.nextLine();

            String IDtemp = "";
            String nomeTemp = "";
            String cognomeTemp = "";
            String dataDiNascitaTemp = "";
            String dataDiMorteTemp = "";
            String cittaDiNascitaTemp = "";
            String IDGenitoreTemp = "";

            int trovate = 0;

            for(int i = 0; i < line.length(); i++) {
                char c = line.charAt(i);
                if (c == ',') {
                    trovate++;
                    continue;
                }

                switch (trovate) {
                    case 0:
                        IDtemp += c;
                        break;
                    case 1:
                        nomeTemp += c;
                        break;
                    case 2:
                        cognomeTemp += c;
                        break;
                    case 3:
                        dataDiNascitaTemp += c;
                        break;
                    case 4:
                        dataDiMorteTemp += c;
                        break;
                    case 5:
                        cittaDiNascitaTemp += c;
                        break;
                    case 6:
                        IDGenitoreTemp += c;
                        break;
                    default:
                        break;
                }
            }

            if (!IDGenitoreTemp.equals("-1") && !ID.contains(IDGenitoreTemp)) throw new IllegalArgumentException("Il genitore non esiste");

            if (dataDiMorteTemp.equals("")) {
                if (IDGenitoreTemp.equals("-1")) {
                    capostipiti.add(new Persona(IDtemp, nomeTemp, cognomeTemp, new Data(dataDiNascitaTemp), 
                    cittaDiNascitaTemp, IDGenitoreTemp));
                }
                else {
                    persone.add(new Persona(IDtemp, nomeTemp, cognomeTemp, new Data(dataDiNascitaTemp), 
                    cittaDiNascitaTemp, IDGenitoreTemp));
                }
            }
            else {
                if (IDGenitoreTemp.equals("-1")) {
                    capostipiti.add(new Persona(IDtemp, nomeTemp, cognomeTemp, new Data(dataDiNascitaTemp), 
                    new Data(dataDiMorteTemp), cittaDiNascitaTemp, IDGenitoreTemp));
                }
                else {
                    persone.add(new Persona(IDtemp, nomeTemp, cognomeTemp, new Data(dataDiNascitaTemp), 
                    new Data(dataDiMorteTemp), cittaDiNascitaTemp, IDGenitoreTemp));
                }
            }
            ID.add(IDtemp);
        }
        s.close();
    }

    private void riempiAlberi() {
        for(int i = 0; i < capostipiti.length(); i++) {
            alberiGenealogici.add(new Albero<>());
            alberiGenealogici.get(i).inserisciBFS(capostipiti.get(i), null);
        }

        int count = 0;
        while(count < persone.length()) {
            Persona p = persone.get(count);
            boolean inserita = false;

            for (Albero<Persona> a : alberiGenealogici) {
                for (Persona persona : a) {
                    if (p.isParent(persona)) {
                        a.inserisciBFS(p, persona);
                        persone.remove(count);
                        inserita = true;
                        break;
                    }
                }
                if (inserita) break;
            }
            if (!inserita) count++;
        }
    }

    public List<Albero<Persone>> getAlberiGenealogici() {
        return alberiGenealogici;
    }
}