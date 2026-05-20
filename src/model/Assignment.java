package model;

/**
 * Representa la asignación final del sorteo:
 * quién da regalo a quién.
 */
public class Assignment {

    private User giver;
    private User receiver;

    /**
     * Constructor de asignación.
     *
     * @param giver quien da el regalo
     * @param receiver quien recibe el regalo
     *
     * Pre: ambos usuarios deben existir en el sorteo.
     * Post: se crea una asignación válida.
     */
    public Assignment(User giver, User receiver){
        this.giver = giver;
        this.receiver = receiver;
    }

    /** @return usuario que entrega regalo */
    public User getGiver(){ 
        return giver; 
    }
    
    /** @return usuario que recibe regalo */
    public User getReceiver(){ 
        return receiver; 
    }
}