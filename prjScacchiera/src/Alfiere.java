public class Alfiere extends Pedina{
    private static final char SIMBOLO = '♗';

    public Alfiere(int x, int y) {
        super(x, y);
    }

    @Override
    public boolean checkRaggiungibile(int xR, int yR, int DIM) {
        boolean raggiungibile = false;
        if (checkCella(xR, yR, DIM) || stessaCella(xR, yR)) {
            throw new IllegalArgumentException();
        }
        int dX = getDeltaX(xR);
        int dY = getDeltaY(yR);
        if (dX == dY) {
            raggiungibile = true;
        }
        return raggiungibile;
    }

    @Override
    public char getSimbolo() {
        return SIMBOLO;
    }

    @Override
    public String toString() {
        return "Alfiere " + super.toString();
    }
}
