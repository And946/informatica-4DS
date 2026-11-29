import java.util.Arrays;

public class Socio {
    private String nome;
    private String cognome;
    private int nTessera;
    private Escursione[] escursioni;
    private int nEscursioni;

    public Socio(String nome, String cognome, int nTessera) {
        this.nome = nome;
        this.cognome = cognome;
        this.nTessera = nTessera;
        this.escursioni = new Escursione[50];
        this.nEscursioni = 0;
    }

    public String getNome() {
        return nome;
    }

    public String getCognome() {
        return cognome;
    }

    public int getnTessera() {
        return nTessera;
    }

    public int getnEscursioni() {
        return nEscursioni;
    }

    public Escursione getEscursione(int i) {
        if (i < 0 || i >= this.nEscursioni) {
            throw new IllegalArgumentException("Non è presente un'escursione a questo indice");
        }
        return escursioni[i];
    }

    public void iscriviEscursione(Escursione e) {
        escursioni[nEscursioni] = e;
        nEscursioni++;
    }

    public int getTotaleOreSv(){
        int totale = 0;
        for (int i = 0; i < nEscursioni; i++){
            totale += escursioni[i].getOreSv();
        }
        return totale;
    }

    public int getTotaleOrePian(){
        int totale = 0;
        for (int i = 0; i < nEscursioni; i++){
            totale += escursioni[i].getOrePian();
        }
        return totale;
    }

    @Override
    public String toString() {
        String ris = "Socio: " + nome + " " + cognome + ", nTessera=" + nTessera + "\n";
        for(int i = 0; i < nEscursioni; i++){
            ris += (escursioni[i].toString() + "\n");
        }
        return ris;
    }
}
