package fr.poa.projet2;

public class PlacesInsuffisantesException extends RuntimeException {
    private int demandees;
    private int restantes;
    public PlacesInsuffisantesException(String code,int demandees, int restantes) {

        super("pas assez de places pour le concert" + code);
        this.demandees = demandees;
        this.restantes = restantes;
    }
    int demandees(){
        return demandees;
    }
    int restantes(){
        return restantes;
    }
}
