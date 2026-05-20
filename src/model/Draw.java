package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Random;

public class Draw {

    private int idDraw;
    private String name;
    private String description;
    private double budget; 
    private LocalDate dateDraw;
    private int maximumCapacity;
    private DrawStatus drawStatus;

    private ArrayList<Participation> participations;
    private ArrayList<Restriction> restrictions;
    private ArrayList<Assignment> assignments;

    public Draw(int idDraw, String name, String description, double budget, 
            LocalDate dateDraw, int maximumCapacity){

        this.idDraw = idDraw;
        this.name = name;
        this.description = description;
        this.budget = budget;
        this.dateDraw = dateDraw;
        this.maximumCapacity = maximumCapacity;
        this.drawStatus = DrawStatus.CREATED;

        participations = new ArrayList<>();
        restrictions = new ArrayList<>();
        assignments = new ArrayList<>();
    }

    // GETTERS
    public int getIdDraw(){ 
        return idDraw; 
    }
    public String getName(){ 
        return name; 
    }
    public String getDescription(){ 
        return description; 
    }
    public double getBudget(){ 
        return budget; 
    }
    public LocalDate getDateDraw(){ return dateDraw; }
    public int getMaximumCapacity(){ 
        return maximumCapacity; 
    }
    public DrawStatus getDrawStatus(){ return drawStatus; }
    public ArrayList<Participation> getParticipations(){ 
        return participations; 
    }
    public ArrayList<Restriction> getRestrictions(){
        return restrictions;
    }
    public ArrayList<Assignment> getAssignments(){
        return assignments;
    }

    // SETTERS
    public void setDescription(String description){ 
        this.description = description;
    }
    public void setBudget(double budget){ 
        this.budget = budget; 
    }
    public void setDateDraw(LocalDate dateDraw){ 
        this.dateDraw = dateDraw; 
    }
    public void setMaximumCapacity(int maximumCapacity){ 
        this.maximumCapacity = maximumCapacity; 
    }
    public void setDrawStatus(DrawStatus drawStatus){
        this.drawStatus = drawStatus;
    }

    // PARTICIPANTES

    /**
     * Registra un participante en el sorteo.
     *
     * @param user usuario a registrar
     * @return true si se registra correctamente, false si falla
     *
     * Pre: el sorteo debe estar en estado CREATED y no estar lleno.
     * Post: el usuario queda registrado en el sorteo.
     */
    public boolean addParticipant(User user){

        // validar capacidad
        if(participations.size() >= maximumCapacity){
            return false;
        }

        // validar duplicado por EMAIL (esto es lo correcto)
        for(Participation p : participations){
            if(p.getUser().getEmail().equalsIgnoreCase(user.getEmail())){
                return false;
            }
        }

        participations.add(new Participation(user, this));
        return true;
    }

    /**
     * Modifica el nombre de un participante.
     *
     * @param email correo del participante
     * @param newName nuevo nombre
     * @return true si se actualiza, false si no existe
     *
     * Pre: el sorteo debe estar en estado CREATED.
     * Post: el nombre del usuario es actualizado.
     */
    public boolean updateParticipant(String email, String newName){
        for(Participation p : participations){
            if(p.getUser().getEmail().equals(email)){
                p.getUser().setName(newName);
                return true;
            }
        }
        return false;
    }

    /**
     * Elimina un participante del sorteo.
     *
     * @param email correo del participante
     * @return true si se elimina, false si no existe
     *
     * Pre: sorteo en estado CREATED.
     * Post: el participante es eliminado.
     */
    public boolean removeParticipant(String email){
        for(int i = 0; i < participations.size(); i++){
            if(participations.get(i).getUser().getEmail().equals(email)){
                participations.remove(i);
                return true;
            }
        }
        return false;
    }

    // RESTRICCIONES

    /**
     * Agrega una restricción entre dos participantes.
     *
     * @param giverEmail quien no puede asignar
     * @param receiverEmail quien no puede recibir
     * @return true si se agrega correctamente
     *
     * Pre: ambos participantes deben existir.
     * Post: la restricción queda guardada.
     */
    public boolean addRestriction(String giverEmail, String receiverEmail){

        User giver = null;
        User receiver = null;

        for(Participation p : participations){
            if(p.getUser().getEmail().equals(giverEmail)){
                giver = p.getUser();
            }
            if(p.getUser().getEmail().equals(receiverEmail)){
                receiver = p.getUser();
            }
        }

        if(giver == null || receiver == null){
            return false;
        }

        if(giver.getEmail().equals(receiver.getEmail())){
            return false;
        }

        for(Restriction r : restrictions){
            if(r.getGiver().getEmail().equals(giverEmail) &&
               r.getReceiver().getEmail().equals(receiverEmail)){
                return false;
            }
        }

        restrictions.add(new Restriction(giver, receiver));
        return true;
    }

    // SORTEO CON RANDOM

    /**
     * Ejecuta el sorteo de forma aleatoria.
     *
     * @return true si el sorteo se ejecuta correctamente
     *
     * Pre: debe haber al menos 2 participantes y estado CREATED.
     * Post: se generan asignaciones aleatorias válidas y el estado cambia a SORTED.
     */
    public boolean runDraw(){

        if(drawStatus != DrawStatus.CREATED){
            return false;
        }

        if(participations.size() < 3){
            return false;
        }

        ArrayList<User> givers = new ArrayList<>();
        ArrayList<User> receivers = new ArrayList<>();

        for(Participation p : participations){
            givers.add(p.getUser());
            receivers.add(p.getUser());
        }

        Random random = new Random();
        boolean valid = false;
        int attempts = 0;

        while(!valid && attempts < 1000){

            attempts++;

            // mezclar
            for(int i = 0; i < receivers.size(); i++){
                int j = random.nextInt(receivers.size());

                User temp = receivers.get(i);
                receivers.set(i, receivers.get(j));
                receivers.set(j, temp);
            }

            valid = true;

            for(int i = 0; i < givers.size(); i++){

                User giver = givers.get(i);
                User receiver = receivers.get(i);

                // no puede asignarse a sí mismo
                if(giver.getEmail().equals(receiver.getEmail())){
                    valid = false;
                    break;
                }

                // respetar restricciones
                for(Restriction r : restrictions){
                    if(r.getGiver().getEmail().equals(giver.getEmail()) &&
                    r.getReceiver().getEmail().equals(receiver.getEmail())){
                        valid = false;
                        break;
                    }
                }

                if(!valid) break;
            }
        }

        if(!valid){
            return false; // no se pudo generar asignación válida
        }

        assignments.clear();

        for(int i = 0; i < givers.size(); i++){
            assignments.add(new Assignment(givers.get(i), receivers.get(i)));
        }

        drawStatus = DrawStatus.SORTED;
        return true;
    }

    /**
     * Cancela el sorteo.
     *
     * @return true si se cancela correctamente
     *
     * Pre: el sorteo no debe estar ya cancelado o ejecutado.
     * Post: el estado cambia a CANCELED.
     */
    public boolean cancelDraw(){

        if(drawStatus == DrawStatus.CANCELED){
            return false;
        }

        drawStatus = DrawStatus.CANCELED;
        return true;
    }

    
}