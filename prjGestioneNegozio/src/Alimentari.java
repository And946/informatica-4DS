import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class Alimentari extends Prodotto{
    private String categoria;
    private String scadenza;
    private boolean sano;
    private static double iva = 0.04;

    public Alimentari(String nome, double prezzo_base, String categoria, String scadenza) {
        super(nome, prezzo_base);
        this.categoria = categoria;
        this.scadenza = scadenza;
        applicaSconto(calcolaSconto());
        this.sano = salutare();
    }

    public String getCategoria() {
        return categoria;
    }

    public String getScadenza() {
        return scadenza;
    }

    public boolean isSano() {
        return sano;
    }

    @Override
    public double getIva() {
        return iva;
    }

    public double calcolaSconto(){
        int giorni_rimanenti = giorniAllaScadenza();
        double sconto = 0;
        switch(giorni_rimanenti){
            case 1:
                sconto = 0.5;
                break;
            case 2:
                sconto = 0.25;
                break;
            case 5:
                sconto = 0.15;
                break;
            case 10:
                sconto = 0.05;
                break;
        }
        return sconto;
    }

    public boolean salutare(){
        if (categoria.equals("Frutta e Verdura")){
            return true;
        }else{
            return false;
        }
    }

    private int giorniAllaScadenza() {
        return (int) ChronoUnit.DAYS.between(LocalDate.now(), LocalDate.parse(scadenza, DateTimeFormatter.ofPattern("dd/MM/yyyy")));
    }
}
