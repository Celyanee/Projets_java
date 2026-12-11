package fr.poa.projet3;

public class CreneauIndisponibleException extends RuntimeException {
    private final Reservation conflit;
    public CreneauIndisponibleException(String message, Reservation conflit) {

        super(message);
        this.conflit = conflit;
    }
    public Reservation conflit(){
        return this.conflit;
    }
}
