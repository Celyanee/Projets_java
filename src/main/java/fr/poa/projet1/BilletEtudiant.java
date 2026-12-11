package fr.poa.projet1;

public class BilletEtudiant extends Billet{
    public BilletEtudiant(Concert concert, int prixBase){
        super(concert, prixBase);
    }
    @Override
    public int prix(){
        return this.prixBase() * 70 / 100;
    }

}
