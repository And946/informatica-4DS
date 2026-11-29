public class Studente {
    private String nome;
    private String cognome;
    private Tirocinio[] tSvolti;
    private int nTSvolti;

    public Studente(String nome, String cognome) {
        this.nome = nome;
        this.cognome = cognome;
        this.tSvolti = new Tirocinio[10];
        this.nTSvolti = 0;
    }

    public Studente(Studente s) {
        this.nome = s.nome;
        this.cognome = s.cognome;
        this.nTSvolti = s.nTSvolti;
        this.tSvolti = new Tirocinio[s.tSvolti.length];
        for (int i = 0; i < s.nTSvolti; i++) {
            this.tSvolti[i] = new Tirocinio(s.tSvolti[i]);
        }
    }

    public void aggTirocinioSv(Tirocinio t, int oreSv) {
        if (nTSvolti < tSvolti.length) {
            tSvolti[nTSvolti] = new Tirocinio(t, oreSv);
            nTSvolti++;
        }
    }

    public void visualizzaTirociniSvolti() {
        int totPreviste = 0;
        int totSvolte = 0;
        for (int i = 0; i < nTSvolti; i++) {
            totPreviste += tSvolti[i].getNOrePreviste();
            totSvolte += tSvolti[i].getNOreSvolte();
        }
        System.out.println("Studente: " + nome + " " + cognome);
        System.out.println("Ore totali svolte: " + totSvolte + " / " + totPreviste);
    }
}