package fr.poa.projet4;

public record Resultat(Match match, int butsDomicile, int butsExterieur) {
    public Resultat(Match match, int butsDomicile, int butsExterieur){
        if(match == null){
            throw new NullPointerException("il faut un match");
        }
        if(butsDomicile <0 || butsExterieur <0){
            throw new IllegalArgumentException("un but ne peut pas etre inferieur a zero");
        }
        this.match = match;
        this.butsDomicile= butsDomicile;
        this.butsExterieur = butsExterieur;
    }
    public int differenceDe(Equipe equipe){
        if(!match.concerne(equipe)){
            throw new IllegalArgumentException("l'equipe ne joue pas");
        }
        if(match().domicile().equals(equipe)){
            return  butsDomicile - butsExterieur;
        }
        else{
            return  butsExterieur - butsDomicile;
        }
    }
    public int pointsDe(Equipe equipe){
        if(!match.concerne(equipe)){
            throw new IllegalArgumentException("l'equipe ne joue pas");
        }
        if(differenceDe(equipe)>0){
          return 3;
        } else if (differenceDe(equipe) == 0) {
            return 1;
        }
        else{
            return 0;
        }
    }
}
