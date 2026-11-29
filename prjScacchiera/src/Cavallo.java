public class Cavallo extends Pedina{
    private static final char SIMBOLO = '♘';

    public Cavallo(int x, int y) {
        super(x, y);
    }

    @Override
    public boolean checkRaggiungibile(int xR, int yR, int DIM) {
        if (checkCella(xR, yR, DIM) || stessaCella(xR, yR)) {
            throw new IllegalArgumentException();
        }
        boolean raggiungibile = false;
        int dX = getDeltaX(xR);
        int dY = getDeltaY(yR);
        if(dX == 1 && dY == 2 || dX == 2 && dY == 1){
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
        return "Cavallo " + super.toString();
    }
}
