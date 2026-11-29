public class Regina extends Pedina{
    private static final char SIMBOLO = '♕';

    public Regina(int x, int y) {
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

        if(dX == dY){
            raggiungibile = true;
        }else if (dX == 0 || dY == 0){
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
        return "Regina " + super.toString();
    }
}
