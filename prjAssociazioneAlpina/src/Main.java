//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    SistemaEscursioni sis =  new SistemaEscursioni();
    Rifugio r = new Rifugio("Brentei", 2600, 50);
    Rifugio r2 = new Rifugio("Paganella", 2000, 10);
    Sentiero s = new Sentiero("E404", 9.5, 1200);
    Sentiero s2 = new Sentiero("E412", 5, 100);
    Tappa t = new Tappa("arrivo al Brentei", 3, s, r);
    Tappa t2 = new Tappa("arrivo al Paganella", 3, s2, r2);
    Guida g = new Guida("Mario", 5679839);
    Escursione e = new Escursione(g, "08/11/2026", "rif Brentei + Paganella", "10/11/2026", 8);
    Escursione e2 = new Escursione(g, "03/11/2026", "A/R rif Brentei", "03/11/2026", 10);

    e.aggiungiTappa(t);
    e.aggiungiTappa(t2);
    e2.aggiungiTappa(t);

    Socio so = new Socio("Mario", "Rossi", 112233);
    Socio so2 = new Socio("Claudio", "Rossi", 223344);
    Socio so3 = new Socio("Francesco", "Rossi", 334455);

    e.setOreSvolte(7);

    e2.setOreSvolte(12);

    sis.registraSocio(so);
    sis.registraSocio(so2);
    sis.registraSocio(so3);

    sis.registraEscursione(e);
    sis.registraEscursione(e2);

    sis.iscriviSocio(0, 0);
    sis.iscriviSocio(0, 1);
    sis.iscriviSocio(1, 0);

    System.out.println(so.toString());
    System.out.println(so2.toString());
    System.out.println(so3.toString());
    System.out.println("socio1, rapporto oreSv/orePain" + sis.oreSvRispettoAOrePian(0));
    System.out.println("socio2, rapporto oreSv/orePain" + sis.oreSvRispettoAOrePian(1));
    System.out.println("socio3, rapporto oreSv/orePain" + sis.oreSvRispettoAOrePian(2));
}
