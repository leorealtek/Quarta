package CompitiVacanze;

public class Persona {
    private String ID;
    private String nome;
    private String cognome;
    private Data dataDiNascita;
    private Data dataDiMorte;
    private String cittaDiNascita;
    private String IDGenitore;
    
    public Persona(String ID, String nome, String cognome, Data dataDiNascita, Data dataDiMorte, String cittaDiNascita, String IDGenitore) {
        this.ID = ID;
        this.nome = nome;
        this.cognome = cognome;
        this.dataDiNascita = dataDiNascita;
        this.dataDiMorte = dataDiMorte;
        this.cittaDiNascita = cittaDiNascita;
        this.IDGenitore = IDGenitore;
    }

    public Persona(String ID, String nome, String cognome, Data dataDiNascita, String cittaDiNascita, String IDGenitore) {
        this(ID, nome, cognome, dataDiNascita, null, cittaDiNascita, IDGenitore);
    }

    public String getID() {
        return ID;
    }

    public String getIDGenitore() {
        return IDGenitore;
    }

    @Override
    public String toString() {
        return nome + " " + cognome + ", " + " Data di nascita: " + dataDiNascita + ". Di " + cittaDiNascita + ". " +
                ((dataDiMorte == null) ? "Vivente" : ("Data di morte: " + dataDiMorte));
    }

    @Override
    public boolean equals(Object other) {
        if (other == null) return false;
        if (other instanceof Persona) {
            Persona p = (Persona) other;
            if (this.getID().equals(p.getID())) return true;
        }
        return false;
    }

    public boolean isParent(Persona p) {
        return this.getIDGenitore().equals(p.getID());
    }

    public String getNomeCompleto() {
        return nome + " " + cognome;
    }
    
}