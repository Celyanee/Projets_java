package fr.poa.projet3;

public record Reservation(Joueur joueur, Creneau creneau) {
    public Reservation{
        if(joueur == null || creneau == null){
            throw new NullPointerException("le joeur et le creneau est obligatoire");
        }
    }
    Montant prix(){
        return Tarif.prix(joueur, creneau);
    }
}
