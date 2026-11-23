public class Pedina {
    protected int x;
    protected int y;

    public Pedina(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /*
    public boolean chekRaggiungibile(int x, int y){
        return true;
    }*/

    @Override
    public String toString() {
        return "Pedina{" +
                "x=" + x +
                ", y=" + y +
                '}';
    }
}
