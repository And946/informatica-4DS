public class SistemaEscursioni {
    private Socio[] soci;
    private Escursione[] escursioni;
    private int nSoci;
    private int nEscursioni;

    public SistemaEscursioni() {
        soci = new Socio[50];
        escursioni = new Escursione[50];
    }

    public void registraSocio(Socio socio) {
        soci[nSoci] = socio;
        nSoci++;
    }

    public Socio getSocio(int index) {
        if (index < 0 || index >= nSoci) {
            throw new IndexOutOfBoundsException();
        }
        return soci[index];
    }

    public void registraEscursione(Escursione escursione) {
        escursioni[nEscursioni] = escursione;
        nEscursioni++;
    }

    public void iscriviSocio(int index, int ind_escursione) {
        if (index < 0 || index >= nSoci) {
            throw new IndexOutOfBoundsException();
        }
        if (ind_escursione < 0 || ind_escursione >= nEscursioni) {
            throw new IndexOutOfBoundsException();
        }
        soci[index].iscriviEscursione(escursioni[ind_escursione]);
        escursioni[ind_escursione].aggiungiSocio(soci[index]);
    }

    public String visualizzaEscSocio(int index){
        if (index < 0 || index >= nSoci) {
            throw new IndexOutOfBoundsException();
        }
        String escursioni = "Escursioni svolte: \n";
        for(int i = 0; i < soci[index].getnEscursioni(); i++){
            escursioni += (soci[index].getEscursione(i).toString() + "\n");
        }
        return escursioni;
    }

    public double oreSvRispettoAOrePian(int ind_socio){
        if (ind_socio < 0 || ind_socio >= nSoci) {
            throw new IndexOutOfBoundsException();
        }
        return (double) soci[ind_socio].getTotaleOreSv() /soci[ind_socio].getTotaleOrePian();
    }

    public String escursioniTappaARifugio(Rifugio rifugio){
        String risultato = "Escursioni che hanno fatto tappa al rifugio " + rifugio.getNome() + ":\n";
        for(int i = 0; i < nEscursioni; i++){
            boolean found = false;
            int j = 0;
            while (j < escursioni[i].getnTappe() && !found) {
                if (escursioni[i].getTappa(j).getRifugio().getNome().equalsIgnoreCase(rifugio.getNome())){
                    found = true;
                }
                j++;
            }
            if (found){
                risultato += (escursioni[i].getTitolo() + "\n");
            }
        }
        return risultato;
    }

    public double totaleLunghezzaEscusrione(int ind_escursione){
        if (ind_escursione < 0 || ind_escursione >= nEscursioni) {
            throw new IndexOutOfBoundsException();
        }
        return escursioni[ind_escursione].getTotaleKM();
    }
}
