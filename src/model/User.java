package model;
/**
 * Representa un usuario participante del sorteo.
 */

public class User {

    private String email;
    private String name;
    private UserType type;

     /**
     * Constructor de la clase User.
     *
     * @param email correo del usuario (identificador único)
     * @param name nombre del usuario
     * @param type tipo de usuario (organizador o participante)
     *
     * Precondición: email y name no deben ser nulos o vacíos.
     * Postcondición: se crea un usuario con los datos asignados.
     */

    public User(String email, String name, UserType type){
        this.email = email;
        this.name = name;
        this.type = type;
    }
    
    /** @return correo del usuario */
    public String getEmail(){ 
        return email; 
    }
     /** @return nombre del usuario */
    public String getName(){ 
        return name; 
    }
    /** @return tipo de usuario */
    public UserType getType(){ 
        return type; 
    }

    /**
     * Modifica el nombre del usuario.
     *
     * @param name nuevo nombre
     *
     * Pre: name no puede ser nulo ni vacío.
     * Post: el nombre del usuario es actualizado.
     */
    public void setName(String name){
        this.name = name;
    }
}