package fr.poa.projet1;

public class BilletVIP extends Billet{
    public BilletVIP(Concert concert, int prixBase){
        super(concert, prixBase);
    }
    @Override
    public int prix(){
        return this.prixBase()*50 /100 + this.prixBase();
    }
}
