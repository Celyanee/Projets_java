package fr.poa.projet3;

public record Montant(int centimes) {
    public static  final Montant ZERO = new Montant(0);
    public Montant{
        if(centimes  < 0){
            throw new IllegalArgumentException("Montant negatif");
        }
    }
    public Montant plus(Montant autre){
        return new Montant(centimes + autre.centimes());
    }
    public String toString(){
        return String.format("%02d,%02d €",centimes/100, centimes % 100 );
    }
}
