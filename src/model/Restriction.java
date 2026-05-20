package model;

/**
 * Representa una restricción entre dos participantes:
 * un usuario no puede ser asignado a otro.
 */
public class Restriction {

    private User giver;
    private User receiver;

    /**
     * Constructor de restricción.
     *
     * @param giver quien NO puede regalar a receiver
     * @param receiver quien NO puede recibir de giver
     *
     * Pre: ambos usuarios deben existir en el sorteo.
     * Post: se crea la restricción.
     */
    public Restriction(User giver, User receiver){
        this.giver = giver;
        this.receiver = receiver;
    }

    /** @return usuario que da el regalo */
    public User getGiver(){
        return giver;
    }

    /** @return usuario restringido */
    public User getReceiver(){
        return receiver;
    }
}