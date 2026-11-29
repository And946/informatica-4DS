public class Tappa {
    private String nome;
    private int orePian;
    private Sentiero sentiero;
    private Rifugio rifugio;

    public Tappa(String nome, int orePian, Sentiero sentiero, Rifugio rifugio) {
        this.nome = nome;
        this.orePian = orePian;
        this.sentiero = sentiero;
        this.rifugio = rifugio;
    }

    public String getNome() {
        return nome;
    }

    public int getOrePian() {
        return orePian;
    }

    public Sentiero getSentiero() {
        return sentiero;
    }

    public Rifugio getRifugio() {
        return rifugio;
    }

    public void setOrePian(int orePian) {
        this.orePian = orePian;
    }

    @Override
    public String toString() {
        return nome + ", ore pianificate: " + orePian + "\n"
                + "Sentiero percorso: " + sentiero.toString() + "\n"
                + "Rifugio d'arrivo: " + rifugio.toString();
    }
}
