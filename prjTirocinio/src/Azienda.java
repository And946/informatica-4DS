public class Azienda {
    private String nome;
    private Tirocinio[] tirociniOfferti;

    public Azienda(int nTirocini) {
        this.nome = "";
        this.tirociniOfferti = new Tirocinio[nTirocini];
    }

    public Azienda() {
        this.nome = "";
        this.tirociniOfferti = new Tirocinio[10];
    }

    public Azienda(String nome, int nTirocini) {
        this.nome = nome;
        this.tirociniOfferti = new Tirocinio[nTirocini];
    }

    public void aggTirocinio(Tirocinio t) {
        int i = 0;
        boolean cond = true;
        while (i < tirociniOfferti.length && cond) {
            if (tirociniOfferti[i] == null) {
                tirociniOfferti[i] = t;
                cond = false;
            }
            ++i;
        }
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Tirocinio getTirocinio(int indice) {
        if (indice >= 0 && indice < tirociniOfferti.length) {
            return tirociniOfferti[indice];
        }
        return null;
    }

    public String toString() {
        String s = "Azienda: " + nome + "\n";
        for (int i = 0; i < tirociniOfferti.length; i++) {
            if (tirociniOfferti[i] != null) {
                s += (tirociniOfferti[i].getAttivitaSv() + "\n");
                s += (tirociniOfferti[i].getDataI() + " - " + tirociniOfferti[i].getDataF() + "\n");
            }
        }
        return s;
    }
}