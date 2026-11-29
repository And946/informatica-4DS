//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scacchiera scacchiera = new Scacchiera();
        Pedina[] pedine = new Pedina[16];

        pedine[0] = new Pedone(0, 1);
        pedine[1] = new Pedone(1, 1);
        pedine[2] = new Pedone(2, 1);
        pedine[3] = new Pedone(3, 1);
        pedine[4] = new Pedone(4, 1);
        pedine[5] = new Pedone(5, 1);
        pedine[6] = new Pedone(6, 1);
        pedine[7] = new Pedone(7, 1);

        pedine[8] = new Torre(0,0);
        pedine[9] = new Torre(7,0);

        pedine[10] = new Cavallo(1, 0);
        pedine[11] = new Cavallo(6, 0);

        pedine[12] = new Alfiere(2,0);
        pedine[13] = new Alfiere(5,0);

        pedine[14] = new Regina(3,0);
        pedine[15] = new Re(4,0);

        for (int i = 0; i < pedine.length; i++) {
            scacchiera.addPedina(pedine[i]);
        }

        System.out.print(scacchiera.toString());
    }
}