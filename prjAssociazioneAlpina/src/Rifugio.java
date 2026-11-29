public class Rifugio {
    private String nome;
    private int quota;
    private int nPostiLetto;

    public Rifugio(String nome, int quota, int nPostiLetto) {
        this.nome = nome;
        this.quota = quota;
        this.nPostiLetto = nPostiLetto;
    }

    public String getNome() {
        return nome;
    }

    public int getQuota() {
        return quota;
    }

    public int getnPostiLetto() {
        return nPostiLetto;
    }

    public void prentaPosti(int posti){
        if (posti>nPostiLetto){
            throw new IllegalArgumentException("Numero di posti disponibili insufficienti.");
        }
        nPostiLetto -= posti;
    }

    @Override
    public String toString() {
        return "Rifugio " + nome + ", " + quota + " m s.l.m., posti letto disponibili: " + nPostiLetto;
    }
}
