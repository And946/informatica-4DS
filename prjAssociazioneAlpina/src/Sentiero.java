public class Sentiero {
    private String codice;
    private double lunghezzaKM;
    private int dislivello;

    public Sentiero(String codice, double lunghezzaKM, int dislivello) {
        this.codice = codice;
        this.lunghezzaKM = lunghezzaKM;
        this.dislivello = dislivello;
    }

    public String getCodice() {
        return codice;
    }

    public double getLunghezzaKM() {
        return lunghezzaKM;
    }

    public int getDislivello() {
        return dislivello;
    }

    public void setCodice(String codice) {
        this.codice = codice;
    }

    public void setLunghezzaKM(double lunghezzaKM) {
        this.lunghezzaKM = lunghezzaKM;
    }

    public void setDislivello(int dislivello) {
        this.dislivello = dislivello;
    }

    @Override
    public String toString() {
        return "Sentiero " + codice + ", lunghezza: " + lunghezzaKM +  ", dislivello: " + dislivello;
    }
}
