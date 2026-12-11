package fr.poa.projet2;

public class Tarif {
    private Billet billet;
    public static Prix prix(Billet billet){
        return switch (billet) {
            case BilletStandard(Prix prixBase) -> prixBase;
            case BilletEtudiant(Prix prixBase, String _) -> prixBase.pourcentage(70);
            case BilletVIP(Prix prixBase) -> prixBase.pourcentage(150);
            case Invitation(String _) -> Prix.ZERO;
        };


    }
}


