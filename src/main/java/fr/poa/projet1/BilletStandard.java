package fr.poa.projet1;

public class BilletStandard extends Billet{
    public BilletStandard (Concert concert, int prixBase){
        super(concert, prixBase);
    }
    @Override
    public int prix(){
        return this.prixBase();

    }

}
