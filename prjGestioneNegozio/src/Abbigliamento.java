public class Abbigliamento extends Prodotto{
    private String taglia;
    private String colore;
    private String materiale;
    private static double iva = 0.18;


    public Abbigliamento(String nome, double prezzo_base, String taglia, String colore, String materiale) {
        super(nome, prezzo_base);
        this.taglia = taglia;
        super.applicaSconto(calcolaSconto());
        this.colore = colore;
        this.materiale = materiale;
    }

    public String getTaglia() {
        return taglia;
    }

    public String getColore() {
        return colore;
    }

    public String getMateriale() {
        return materiale;
    }

    @Override
    public double getIva() {
        return iva;
    }

    public double calcolaSconto() {
        double sconto = 0;
        if (this.taglia.equalsIgnoreCase("XXS" ) || this.taglia.equalsIgnoreCase("XXL")){
            sconto = 0.25;
        }else if (this.taglia.equalsIgnoreCase("S") || this.taglia.equalsIgnoreCase("XL")) {
            sconto = 0.1;
        }else if(this.taglia.equalsIgnoreCase("M") || this.taglia.equalsIgnoreCase("L")) {
            sconto = 0.05;
        }
        return sconto;
    }

    public String qualitaMateriale() {
        String m = materiale.trim().toLowerCase();

        switch (m) {
            case "cashmere":
            case "seta":
            case "lana merino":
                return "alta qualità";
            case "cotone":
            case "lana":
            case "lino":
                return "media qualità";
            case "poliestere":
            case "acrilico":
            case "nylon":
                return "bassa qualità";
            default:
                return "qualità non classificata";
        }
    }
}
