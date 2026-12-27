package CompitiVacanze;

import java.time.DateTimeException;
import java.time.LocalDate;

public class Data {
    private int giorno;
    private int mese;
    private int anno;

    public Data(int giorno, int mese, int anno) {
        try {
            LocalDate.of(anno, mese, giorno);
        } catch (DateTimeException e) {
            throw new IllegalArgumentException("Data non valida");
        }

        this.giorno = giorno;
        this.mese = mese;
        this.anno = anno;
    }

    public Data(String data) {
        if (data == null || data.trim().isEmpty()) {
            throw new IllegalArgumentException("La data non può essere vuota");
        }

        String[] parti = data.trim().split("/");

        if (parti.length != 3) {
            throw new IllegalArgumentException("Formato data non valido. Usare g/m/aaaa");
        }

        try {
            this.giorno = Integer.parseInt(parti[0]);
            this.mese = Integer.parseInt(parti[1]);
            this.anno = Integer.parseInt(parti[2]);

            LocalDate.of(this.anno, this.mese, this.giorno);
        } catch (NumberFormatException | DateTimeException e) {
            throw new IllegalArgumentException("Data non valida: " + data);
        }
    }

    public int getGiorno() {
        return giorno;
    }

    public int getMese() {
        return mese;
    }

    public int getAnno() {
        return anno;
    }

    @Override
    public String toString() {
        return giorno + "/" + mese + "/" + anno;
    }
}
