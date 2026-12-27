package CompitiVacanze;

public class Persona {
    private int ID;
    private String nome;
    private String cognome;
    private Data dataDiNascita;
    private Data dataDiMorte;
    private String cittaDiNascita;
    private int IDGenitore;
    
    public Persona(int ID, String nome, String cognome, Data dataDiNascita, Data dataDiMorte, String cittaDiNascita, int IDGenitore) {
        this.ID = ID;
        this.nome = nome;
        this.cognome = cognome;
        this.dataDiNascita = dataDiNascita;
        this.dataDiMorte = dataDiMorte;
        this.cittaDiNascita = cittaDiNascita;
        this.IDGenitore = IDGenitore;
    }
}