package CompitiVacanze;

public class Data {
    private int giorno;
    private int mese;
    private int anno;

    public Data(int giorno, int mese, int anno) {
        if (!dataValida(giorno, mese, anno)) {
            throw new IllegalArgumentException("Data non valida");
        }

        this.giorno = giorno;
        this.mese = mese;
        this.anno = anno;
    }

    public Data(String data) {
        if (data.trim().isEmpty()) {
            throw new IllegalArgumentException("La data non può essere vuota");
        }

        if (data == null) {
            break;
        }

        String[] parti = data.trim().split("/");

        if (parti.length != 3) {
            throw new IllegalArgumentException("Formato data non valido. Usare g/m/aaaa");
        }

        try {
            int giorno = Integer.parseInt(parti[0]);
            int mese = Integer.parseInt(parti[1]);
            int anno = Integer.parseInt(parti[2]);

            if (!dataValida(giorno, mese, anno)) {
                throw new IllegalArgumentException("Data non valida: " + data);
            }

            this.giorno = giorno;
            this.mese = mese;
            this.anno = anno;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Data non valida: " + data);
        }
    }

    private boolean dataValida(int giorno, int mese, int anno) {
        if (anno < 1 || mese < 1 || mese > 12 || giorno < 1) {
            return false;
        }

        int giorniNelMese;

        switch (mese) {
            case 4:
            case 6:
            case 9:
            case 11:
                giorniNelMese = 30;
                break;
            case 2:
                if (anno % 400 == 0 || (anno % 4 == 0 && anno % 100 != 0)) {
                    giorniNelMese = 29;
                } else {
                    giorniNelMese = 28;
                }
                break;
            default:
                giorniNelMese = 31;
        }

        return giorno <= giorniNelMese;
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
