public class Guida {
    private String nome;
    private int nTesserino;

    public Guida(String nome, int nTesserino) {
        this.nome = nome;
        this.nTesserino = nTesserino;
    }

    public String getNome() {
        return nome;
    }

    public int getnTesserino() {
        return nTesserino;
    }

    public void setnTesserino(int nTesserino) {
        this.nTesserino = nTesserino;
    }

    @Override
    public String toString() {
        return nome + " " + nTesserino;
    }
}
