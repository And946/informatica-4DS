public class Carrello {
    private Prodotto[] prodotti;
    private int nProdotti;
    private double prezzo_totale;
    private double iva;


    public Carrello(int nProdotti) {
        this.nProdotti = 0;
        prodotti = new Prodotto[nProdotti];
        this.prezzo_totale = 0;
        this.iva = 0;
    }

    public int getnProdotti() {
        return nProdotti;
    }

    public double getPrezzo_totale() {
        return prezzo_totale;
    }

    public String getProdotto(int index){
        if(index < 0 || index >= nProdotti){
            throw new IndexOutOfBoundsException();
        }
        return prodotti[index].toString();
    }

    public void addProdotto(Prodotto p){
        if (nProdotti >= prodotti.length) {
            throw new IndexOutOfBoundsException();
        }
        prodotti[nProdotti] = p;
        this.prezzo_totale += prodotti[nProdotti].getPrezzo_scontato();
        this.iva += prodotti[nProdotti].getPrezzo_scontato()*prodotti[nProdotti].getIva();
        nProdotti++;
    }

    @Override
    public String toString() {
        final int LARGHEZZA = 48;
        String linea = "-".repeat(LARGHEZZA) + "\n";
        StringBuilder sb = new StringBuilder();

        sb.append("=".repeat(LARGHEZZA)).append("\n");
        sb.append(String.format("%" + ((LARGHEZZA + 9) / 2) + "s%n", "SCONTRINO"));
        sb.append("=".repeat(LARGHEZZA)).append("\n");
        sb.append(String.format("%-10s %-18s %8s %9s%n", "COD", "NOME", "BASE", "SCONTATO"));
        sb.append(linea);

        double totaleBase = 0;
        for (int i = 0; i < nProdotti; i++) {
            Prodotto p = prodotti[i];
            totaleBase += p.getPrezzo_base();
            sb.append(String.format("%-10.10s %-18.18s %8.2f %9.2f%n",
                    p.getCodice(), p.getNome(), p.getPrezzo_base(), p.getPrezzo_scontato()));
        }

        sb.append(linea);
        sb.append(String.format("%-29s %18.2f%n", "Totale senza sconti:", totaleBase));
        sb.append(String.format("%-29s %18.2f%n", "Totale ivato senza sconti:", totaleBase + iva));
        sb.append(String.format("%-29s %18.2f%n", "Risparmio:", totaleBase - prezzo_totale));
        sb.append(String.format("%-29s %18.2f%n", "Imponibile:", prezzo_totale));
        sb.append(String.format("%-29s %18.2f%n", "IVA:", iva));
        sb.append(linea);
        sb.append(String.format("%-29s %18.2f%n", "TOTALE DA PAGARE:", prezzo_totale + iva));
        sb.append(String.format("%-29s %18.2f%n", "Sconto %:", 100 - (prezzo_totale + iva)/(totaleBase + iva)*100));
        sb.append("=".repeat(LARGHEZZA)).append("\n");
        sb.append(String.format("Articoli: %d%n", nProdotti));

        return sb.toString();
    }
}
