package fr.poa.projet3;

public class Tarif {
    public static Montant prix(Joueur joueur, Creneau creneau){
        switch (joueur){
                case Etudiant e -> {return new Montant(750* creneau.dureeEnMinutes()/60);}
            case Abonne a -> {return new Montant(0);}

            case Invite i ->{
                if(creneau.debut().estAvant(new Horaire(12, 0))){
                    return new Montant(1050* creneau.dureeEnMinutes()/60);
                }
                else{
                    return new Montant(1400* creneau.dureeEnMinutes()/60);
                }}


        }
    }
}
