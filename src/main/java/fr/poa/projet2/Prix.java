package fr.poa.projet2;

public record Prix(int centimes) {

    public Prix{
        if (centimes < 0 ){
            throw new IllegalArgumentException("prix invalide" + centimes);
        }

    }
    public static final Prix ZERO = new Prix(0);

    Prix plus(Prix autre){

        return new Prix(this.centimes + autre.centimes());
    }
    Prix pourcentage(int pourcent){
        return new Prix(this.centimes * pourcent /100);
    }

}
