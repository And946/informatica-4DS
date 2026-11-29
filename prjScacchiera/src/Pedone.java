public class Pedone extends Pedina{
    private static final char SIMBOLO = '♙';

    public Pedone(int x, int y) {
        super(x, y);
    }

    @Override
    public boolean checkRaggiungibile(int xR, int yR, int DIM) {
        boolean raggiungibile = false;
        if (checkCella(xR, yR, DIM) || stessaCella(xR, yR)) {
            throw new IllegalArgumentException();
        }
        if(this.x==xR){
            if (this.y == 1){
                if(this.y < yR && yR <= this.y+2){
                    raggiungibile = true;
                }
            }else if(this.y+1 == yR){
                raggiungibile = true;
            }
        }
        return raggiungibile;
    }

    @Override
    public char getSimbolo() {
        return SIMBOLO;
    }

    @Override
    public String toString() {
        return "Pedone " + super.toString();
    }
}
