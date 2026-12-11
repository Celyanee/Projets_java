package fr.poa.projet3;

public record Etudiant(String nom, String numeroEtudiant) implements Joueur {
    public Etudiant{
        if(!numeroEtudiant.matches("[0-9]{8}")){
            throw new IllegalArgumentException("le num etd doit avoir 8 chiffres");
        }
    }
}
