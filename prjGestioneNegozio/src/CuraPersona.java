public class CuraPersona extends Prodotto{
    private String fragranza;
    private int capacita;
    private static double iva = 0.22;

    public CuraPersona(String nome, double prezzo_base, String fragranza, int capacita) {
        super(nome, prezzo_base);
        this.fragranza = fragranza;
        this.capacita = capacita;
        super.applicaSconto(calcolaSconto());
    }

    public String getFragranza() {
        return fragranza;
    }

    public int getCapacita() {
        return capacita;
    }

    @Override
    public double getIva() {
        return iva;
    }

    public double calcolaSconto(){
        double sconto = 0;

        if(capacita>1000){
            sconto = 0.25;
        }else if(capacita>600){
            sconto = 0.15;
        }else if(capacita<50){
            sconto = 0.1;
        }
        return sconto;
    }

    public boolean portabileInAereo(){
        if (capacita>100){
            return false;
        }
        return true;
    }
}
