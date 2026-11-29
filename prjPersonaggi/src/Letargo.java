public class Letargo {
    private int durata;
    private int mInizio;
    private int mFine;

    public Letargo(int durata, int mInizio, int mFine){
        if(durata<0){
            throw new IllegalArgumentException("Durata non può essere negativo");
        }
        this.durata = durata;
        if(mInizio<=0 || mInizio>12){
            throw new IllegalArgumentException("Numero mese non valido");
        }
        this.mInizio = mInizio;
        if(mFine<=0 || mFine>12){
            throw new IllegalArgumentException("Numero mese non valido");
        }
        this.mFine = mFine;
    }

    public int getDurata() {
        return durata;
    }
    public int getmInizio() {
        return mInizio;
    }
    public int getmFine() {
        return mFine;
    }
    public double getImpatto(){
        return durata/1000.0;
    }
}
