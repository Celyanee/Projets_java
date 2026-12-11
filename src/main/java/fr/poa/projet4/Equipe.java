/*
 * IGUENANE Yanis — N° étudiant : 24009623
 */
package fr.poa.projet4;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class Equipe {
    private String nom;
    private final Set<String> joueurs = new TreeSet<>();
    public Equipe(String nom){
        if(nom == null){
            throw new NullPointerException("il faut entrer un nom");
        }
        if(nom.isBlank() | nom.isEmpty()){
            throw new IllegalArgumentException("il faut entrer un nom");
        }
        this.nom = nom;
    }
    public String nom(){
        return nom;
    }
    public boolean ajouterJoueur(String joueur){
        if(joueur == null){
            throw new NullPointerException("entrez un nom de joueur");
        }
        if(joueurs.contains(joueur)){
            return false;
        }
        if(joueurs.size()>=2) {
            throw new IllegalStateException("il y'a deja 2 jouer dans votre equipe");
        }
        else {
            return joueurs.add(joueur);
        }
    }
    public List<String> joueurs(){
        return List.copyOf(joueurs);
    }
    public boolean estComplete(){
        return joueurs.size() == 2;
    }
    public String toString(){
        return this.nom;
    }
    @Override
    public boolean equals(Object obj){
        if(obj instanceof Equipe autre){
            return this.nom().equals(autre.nom());
        }
        return false;
    }
    @Override
    public int hashCode(){
        return this.nom.hashCode();
    }
}
