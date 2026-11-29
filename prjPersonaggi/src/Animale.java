public class Animale {
    private String nome;
    private Letargo letargo;
    private int forza;

    public Animale(String nome, Letargo letargo, int forza) {
        this.nome = nome;
        this.letargo = letargo;
        this.forza = forza;
    }
    public Animale(String nome, int forza) {
        this.nome = nome;
        this.forza = forza;
    }

    public void svolgiAzione(Azione azione) {
        this.forza += azione.getImpatto();
    }
    public int getForza() {
        return forza;
    }
}
