package fr.poa.projet4;

public record Match(Equipe domicile, Equipe exterieur) {
    public Match(Equipe domicile, Equipe exterieur){
        if( domicile == null |  exterieur == null ){
            throw new NullPointerException("il faut deux equipes");
        }
        if(domicile.equals(exterieur)){
            throw new IllegalArgumentException("domicile = exterieur");
        }
        this.domicile = domicile;
        this.exterieur = exterieur;
    }
    public boolean concerne(Equipe equipe){
        return domicile.equals(equipe) || exterieur.equals(equipe);
    }
}
