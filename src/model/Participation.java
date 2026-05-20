package model;

/**
 * Representa la relación entre un usuario y un sorteo.
 */
public class Participation {

    private User user;
    private Draw draw;

    /**
     * Constructor de participación.
     *
     * @param user usuario participante
     * @param draw sorteo al que pertenece
     *
     * Pre: user y draw no pueden ser nulos.
     * Post: se crea una participación válida.
     */
    public Participation(User user, Draw draw){
        this.user = user;
        this.draw = draw;
    }

    /** @return usuario participante */
    public User getUser(){
        return user;
    }

    /** @return sorteo asociado */
    public Draw getDraw(){
        return draw;
    }

    /**
     * Cambia el usuario de la participación.
     *
     * @param user nuevo usuario
     */
    public void setUser(User user){
        this.user = user;
    }
}