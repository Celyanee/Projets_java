package fr.poa.projet3;

public sealed interface Joueur permits Abonne, Etudiant, Invite {
    String nom();
}
