package fr.poa.projet2;

import java.util.Locale;

public class Concert {
    private final String code;
    private final String nom;
    private final int capacite;
    private int placesVendues;

    public Concert(String code, String nom, int capacite){
        if(capacite <=0 ){
            throw new IllegalArgumentException("capacité non conforme" + capacite);
        } else if (code == null) {
            throw new NullPointerException("code non conforme" + code);

        }
        else {
            this.code = code;
            this.nom= nom;
            this.capacite= capacite;}
    }

    public int placesRestantes() {
        return this.capacite - placesVendues;
    }

    public String code() {
        return code;
    }
    public String nom(){
        return nom;
    }
    @Override
    public boolean equals(Object obj){
        if (obj instanceof Concert autre){
            return autre.code().equals(this.code);
        }
        return false;
    }
    @Override
    public int hashCode(){
        return this.code.hashCode();
    }
    void reserver(int nombre){
        if(nombre <= 0){
            throw new IllegalArgumentException("nombre non conforme" + nombre);
        } else if (this.placesRestantes() < nombre) {
            throw new PlacesInsuffisantesException(code, nombre, placesRestantes());
        }
        else {
            placesVendues+= nombre;
        }
    }

}
