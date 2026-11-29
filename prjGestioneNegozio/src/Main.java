//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Carrello c = new Carrello(6);
    Prodotto insalata = new Alimentari("Insalata", 2.50, "Frutta e Verdura", "23/11/2026");
    Prodotto patatine = new Alimentari("Patatine", 1.80, "Fritto", "01/12/2026");

    Prodotto maglione = new Abbigliamento("Maglione", 49.90, "M", "Blu", "Cotone");
    Prodotto giacca = new Abbigliamento("Giacca", 89.00, "XXS", "Nero", "Cashmere");

    Prodotto profumo = new CuraPersona("Profumo", 35.00, "Vaniglia", 30);
    Prodotto bagnoschiuma = new CuraPersona("Bagnoschiuma", 6.50, "Lavanda", 1200);

    c.addProdotto(insalata);
    c.addProdotto(patatine);
    c.addProdotto(maglione);
    c.addProdotto(giacca);
    c.addProdotto(profumo);
    c.addProdotto(bagnoschiuma);

    System.out.println(c.toString());
}
