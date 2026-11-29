public class Tirocinio {
    private String dataI;
    private String dataF;
    private int nOrePreviste;
    private int nOreSvolte;
    private String valutazione;
    private String attivitaSv;


    public Tirocinio(String dataI, String dataF, int nOrePreviste) {
        this.dataI = dataI;
        this.dataF = dataF;
        this.nOrePreviste = nOrePreviste;
        this.nOreSvolte = 0;
        this.valutazione = "";
        this.attivitaSv = "";
    }

    public Tirocinio(Tirocinio t) {
        this.dataI = t.dataI;
        this.dataF = t.dataF;
        this.nOrePreviste = t.nOrePreviste;
        this.nOreSvolte = t.nOreSvolte;
        this.valutazione = t.valutazione;
        this.attivitaSv = t.attivitaSv;
    }


    public Tirocinio(Tirocinio offerta, int oreSvolte) {
        this.dataI = offerta.dataI;
        this.dataF = offerta.dataF;
        this.nOrePreviste = offerta.nOrePreviste;
        this.nOreSvolte = oreSvolte;
        this.valutazione = "";
        this.attivitaSv = "";
    }

    public void aggAttSv(String attivita) {
        this.attivitaSv += attivita + "; ";
    }

    public int getNOrePreviste() { return nOrePreviste; }
    public int getNOreSvolte() { return nOreSvolte; }
    public String getDataI() { return dataI; }
    public String getDataF() { return dataF; }
    public String getValutazione() { return valutazione; }
    public String getAttivitaSv() { return attivitaSv; }
    public void setValutazione(String valutazione) {this.valutazione = valutazione;}
    public void setAttivitaSv(String attivitaSv) {this.attivitaSv = attivitaSv;}
    public String toString() {
        String s = "Tirocinio:";
        s += "\nSvolgimento: " + dataI + " - " +  dataF + "\n";
        s += "Ore svolte: " + nOreSvolte + " di " + nOrePreviste + "\n";
        s += valutazione + "\n";
        s += attivitaSv + "\n";
        return s;
    }
}
