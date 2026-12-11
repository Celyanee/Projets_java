package fr.poa.projet3;

public record Horaire(int heures, int minutes) {
    public Horaire{
        if(heures <0 | heures>23){
            throw new IllegalArgumentException("les heures c'est entre 0 a 23");
        }
        if(minutes<0 | minutes >59){
            throw new IllegalArgumentException("les minutes c'est entre 0 a 59");
        }
    }
    int enMinutes(){
        return 60*heures + minutes;
    }
    boolean estAvant(Horaire autre){
       return enMinutes() < autre.enMinutes();
    }
    @Override
    public String toString() {
        return String.format("%02d:%02d", heures , minutes);
    }
}
