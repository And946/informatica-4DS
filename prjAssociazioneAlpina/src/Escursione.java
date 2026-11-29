public class Escursione {
    private String titolo;
    private String dataI;
    private String dataF;
    private int orePian;
    private int oreSv;
    private int valutazione;
    private String attivitaSv;
    private Tappa[] tappe;
    private Guida guida;
    private int nTappe;
    private Socio[] socIscritti;
    private int nSoci;

    public Escursione(Guida guida, String dataI, String titolo, String dataF, int orePian) {
        this.guida = guida;
        this.dataI = dataI;
        this.titolo = titolo;
        this.dataF = dataF;
        this.orePian = orePian;
        this.oreSv = 0;
        this.valutazione = 0;
        this.attivitaSv = "";
        this.nTappe = 0;
        this.nSoci = 0;
        this.socIscritti = new Socio[50];
        this.tappe = new Tappa[50];
    }

    public String getTitolo() {
        return titolo;
    }

    public String getDataI() {
        return dataI;
    }

    public String getDataF() {
        return dataF;
    }

    public int getOrePian() {
        return orePian;
    }

    public int getOreSv() {
        return oreSv;
    }

    public int getValutazione() {
        return valutazione;
    }

    public String getAttivitaSv() {
        return attivitaSv;
    }

    public Tappa getTappa(int index) {
        if (index <= 0 || index > nTappe) {
            throw new IndexOutOfBoundsException();
        }
        return tappe[index];
    }

    public Guida getGuida() {
        return guida;
    }

    public int getnTappe() {
        return nTappe;
    }

    public Socio getSocIscritti(int index) {
        if (index <= 0 || index > nSoci) {
            throw new IndexOutOfBoundsException();
        }
        return socIscritti[index];
    }

    public double getTotaleKM(){
        double totale = 0;
        for(Tappa tappa : tappe){
            totale += tappa.getSentiero().getLunghezzaKM();
        }
        return totale;
    }

    public void setOreSvolte(int oreSvolte) {
        this.oreSv = oreSvolte;
    }

    public void setValutazione(int valutazione) {
        this.valutazione = valutazione;
    }

    public void setAttivitaSv(String attivitaSv) {
        this.attivitaSv = attivitaSv;
    }

    public void aggiungiTappa(Tappa tappa) {
        if (nTappe >= tappe.length) {
            duplica_tappe();
        }
        tappe[nTappe] = tappa;
        nTappe++;
    }

    public void rimuoviTappa(int index) {
        if (index <= 0 || index >= nTappe) {
            throw new IndexOutOfBoundsException();
        }
        this.nTappe--;
        for (int i = index; i < nTappe; i++) {
            tappe[i] = tappe[i + 1];
        }
    }

    public void aggiungiSocio(Socio socio) {
        if (nSoci >= socIscritti.length) {
            duplica_soci();
        }
        socIscritti[nSoci] = socio;
        nSoci++;
    }

    public void rimuoviSocio(int index) {
        if (index <= 0 || index >= nSoci) {
            throw new IndexOutOfBoundsException();
        }
        this.nSoci--;
        for (int i = index; i < nSoci; i++) {
            socIscritti[i] = socIscritti[i + 1];
        }
    }

    private void duplica_soci() {
        Socio[] temp = new Socio[nSoci];
        for (int i = 0; i < nSoci; i++) {
            temp[i] = socIscritti[i];
        }
        socIscritti = temp;
    }

    private void duplica_tappe() {
        Tappa[] temp = new Tappa[nTappe];
        for (int i = 0; i < nTappe; i++) {
            temp[i] = tappe[i];
        }
        tappe = temp;
    }

    @Override
    public String toString() {
        String ris = "Escursione: " + titolo + ", dal " + dataI + " al " + dataF +
                ", orePian=" + orePian + ", oreSv=" + oreSv +
                ", valutazione=" + valutazione +
                ", attivita=" + attivitaSv + "\n";
        ris += "- Guida: " + guida + "\n";

        ris += "- Tappe:\n";
        for (int i = 0; i < nTappe; i++) {
            ris += "    " + tappe[i].toString() + "\n";
        }

        ris += "- Soci iscritti:\n";
        for (int i = 0; i < nSoci; i++) {
            ris += "    " + socIscritti[i].getNome() + " " + socIscritti[i].getCognome() + "\n";
        }
        return ris;
    }
}
