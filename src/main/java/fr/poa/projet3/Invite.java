package fr.poa.projet3;

public record Invite(String nom, Abonne parrain) implements Joueur {
    public Invite{
        if(parrain == null){
            throw new NullPointerException("vous devez avoir un parrain");
        }
    }

}
