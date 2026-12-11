package fr.poa.projet1;

public abstract class Billet implements Vendable {
    private  final  Concert concert;
    private final int prixBase;
    protected Billet(Concert concert, int prixBase){
        this.concert = concert;
        this.prixBase = prixBase;
    }
    public Concert concert(){
        return this.concert;
    }
    public int prixBase(){
        return this.prixBase;
    }
    public abstract int prix();


}
