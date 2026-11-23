//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scacchiera scacchiera = new Scacchiera();

        Pedone p1B = new Pedone(0, 1);
        Pedone p2B = new Pedone(1, 1);
        Pedone p3B = new Pedone(2, 1);
        Pedone p4B = new Pedone(3, 1);
        Pedone p5B = new Pedone(4, 1);
        Pedone p6B = new Pedone(5, 1);
        Pedone p7B = new Pedone(6, 1);
        Pedone p8B = new Pedone(7, 1);

        Torre t1B = new Torre(0,0);
        Torre t2B = new Torre(7,0);

        Cavallo c1B = new Cavallo(1, 0);
        Cavallo c2B = new Cavallo(6, 0);

        Alfiere a1B = new Alfiere(2,0);
        Alfiere a2B = new Alfiere(5,0);

        Regina raB = new Regina(3,0);
        Re reB = new Re(4,0);

        Pedone p1N = new Pedone(0, 6);
        Pedone p2N = new Pedone(1, 6);
        Pedone p3N = new Pedone(2, 6);
        Pedone p4N = new Pedone(3, 6);
        Pedone p5N = new Pedone(4, 6);
        Pedone p6N = new Pedone(5, 6);
        Pedone p7N = new Pedone(6, 6);
        Pedone p8N = new Pedone(7, 6);

        Torre t1N = new Torre(0,7);
        Torre t2N = new Torre(7,7);

        Cavallo c1N = new Cavallo(1, 7);
        Cavallo c2N = new Cavallo(6, 7);

        Alfiere a1N = new Alfiere(2,7);
        Alfiere a2N = new Alfiere(5,7);

        Regina raN = new Regina(4,7);
        Re reN = new Re(3,7);

    }
}