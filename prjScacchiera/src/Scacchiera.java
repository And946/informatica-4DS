public class Scacchiera {
    private Pedina[][] scacchiera;
    private final int DIM = 8;

    public Scacchiera() {
        this.scacchiera = new Pedina[DIM][DIM];
    }

    public void addPedina(Pedina pedina) {
        int x =  pedina.getX();
        int y = pedina.getY();
        scacchiera[x][y] = pedina;
    }

    @Override
    public String toString() {
        StringBuilder s = new StringBuilder();
        s.append("Scacchiera\n\t");
        for (int i = 0; i < DIM; i++) {
            s.append(i+1).append("\t\t");
        }
        s.append("\n").repeat("-", (DIM)*8+1);
        s.append("\n");
        for (int i = 0; i < DIM; i++) {
            s.append(i+1).append("|\t");
            int lInizio = s.length();
            for (int j = 0; j < DIM; j++) {
                if(scacchiera[i][j] == null) {
                    s.append("\t|\t");
                }else {
                    s.append(this.scacchiera[i][j].getSimbolo()).append("\t");
                    s.append("|").append("\t");
                }
            }
            s.append("\n");
            s.repeat("-", (DIM)*8+1);
            s.append("\n");
        }
        return s.toString();
    }
}
