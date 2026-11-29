public abstract class Pedina {
    protected int x;
    protected int y;

    public Pedina(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setX(int x) {
        this.x = x;
    }
    public void setY(int y) {
        this.y = y;
    }

    public int getDeltaX(int xR){
        int dX =  this.x - xR;
        return dX < 0? -dX : dX;
    }

    public int getDeltaY(int yR){
        int dY =  this.y - yR;
        return dY < 0? -dY : dY;
    }

    public abstract char getSimbolo();

    protected boolean stessaCella(int xR, int yR) {
        return getDeltaX(xR) == 0 && getDeltaY(yR) == 0;
    }

    protected boolean checkCella(int xR, int yR, int DIM) {
        return xR >= 0 && yR >= 0 && xR < DIM && yR < DIM;
    }

    public abstract boolean checkRaggiungibile(int x, int y, int DIM);

    @Override
    public String toString() {
        return "(" + x + "; " + y +')';
    }
}
