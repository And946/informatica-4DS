public class Prodotto {
    private String nome;
    private String codice;
    private double prezzo_base;
    private double prezzo_scontato;


    public Prodotto(String nome, double prezzo_base) {
        this.nome = nome;
        crea_codice();
        this.prezzo_base = prezzo_base;
        this.prezzo_scontato = prezzo_scontato;
    }


    public String getNome() {
        return nome;
    }

    public String getCodice() {
        return codice;
    }

    public double getPrezzo_base() {
        return prezzo_base;
    }

    public double getPrezzo_scontato() {
        return prezzo_scontato;
    }

    public void applicaSconto(double sconto){
        this.prezzo_scontato = prezzo_base * (1-sconto);
    }

    public double getIva(){
        return 0;
    };

    private void crea_codice() {
        String codice = "";
        for(char c: nome.toCharArray()) {
            if(Character.isLetter(c) && "aeiou".indexOf(Character.toLowerCase(c)) == -1) {
                codice += Character.toString(c);
            }
        }
        this.codice = codice.toUpperCase();
    }

    @Override
    public String toString() {
        return nome + " " + codice + " " + prezzo_base + ", prezzo scontato: " + prezzo_scontato;
    }
}
