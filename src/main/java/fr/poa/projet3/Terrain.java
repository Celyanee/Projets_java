package fr.poa.projet3;

import java.util.ArrayList;
import java.util.List;

public class Terrain {
    private String code;
    private final List<Reservation> reservations = new ArrayList<>();
    public Terrain(String code){
        if(code == null){
            throw new NullPointerException("le terrains dois avoir un code"+ this.code);
        }
        this.code = code;
    }
    public String code(){
        return this.code;
    }
    @Override
    public boolean equals(Object obj){
        if(obj instanceof Terrain autre){
            return this.code().equals(autre.code());
        }
        return false;

    }
    @Override
    public int hashCode(){
        return this.code.hashCode();
    }
    public Reservation reserver(Joueur joueur, Creneau creneau) {
        for (Reservation existante : this.reservations){
            if (creneau.chevauche(existante.creneau())) {
                throw new CreneauIndisponibleException("probleme: " + this.code, existante);
            }
        }
        Reservation reserv = new Reservation(joueur, creneau);
        this.reservations.add(reserv);
        return reserv;

    }
    public List<Reservation> reservations() {
        return List.copyOf(this.reservations);
    }
    void annuler(Reservation reservation){
        if(!this.reservations.remove(reservation)){
            throw new IllegalArgumentException("la reservation n'exiate pas");
        }

    }
    Montant recette(){
        Montant i = Montant.ZERO;
        for(Reservation cumule  : reservations){
            i = i.plus(cumule.prix());
        }
        return i;
    }

}
