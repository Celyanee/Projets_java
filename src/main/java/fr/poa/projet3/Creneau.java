package fr.poa.projet3;

public record Creneau(Horaire debut, Horaire fin ) {
    public Creneau {
        if(debut == null || fin == null){
            throw new NullPointerException("il faut donner une valeur au debut et a a fin");
        }
        if(!debut.estAvant(fin)){
            throw new IllegalArgumentException("le fin ne peut pas etre avant le debut");
        }
    }
    int dureeEnMinutes(){
        return fin.enMinutes() - debut.enMinutes();
    }
    boolean chevauche(Creneau autre){
            return (autre.debut().estAvant(fin()) && debut().estAvant(autre.fin()));}
}
