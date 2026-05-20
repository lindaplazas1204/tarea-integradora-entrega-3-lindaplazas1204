package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Random;

public class Controller {
    
    private ArrayList<Draw> draws;
    private int nextId;

    public Controller(){
        draws = new ArrayList<>();
        nextId = 1;
    }

    // =========================
    // 1. CREATE DRAW
    // =========================

    /**
     * Crea un nuevo sorteo en el sistema.
     *
     * @param name nombre del sorteo
     * @param description descripción del sorteo
     * @param budget presupuesto sugerido
     * @param date fecha del sorteo
     * @param maximumCapacity capacidad máxima de participantes
     * @return true si se crea correctamente, false en caso contrario
     *
     * Precondiciones:
     * - El nombre no puede ser nulo ni vacío.
     * - La fecha debe ser posterior al día actual.
     *
     * Postcondiciones:
     * - Se agrega un nuevo sorteo a la lista con estado CREATED.
     */
    public boolean createDraw(String name, String description, double budget, 
        LocalDate date, int maximumCapacity) {

        if(date.isBefore(LocalDate.now()) || date.isEqual(LocalDate.now())){
            return false;
        }
        
        if(name == null || name.equals("")){
            return false;
        }

        Draw newDraw = new Draw(nextId++, name, description, budget, date, maximumCapacity);
        draws.add(newDraw);
        return true;
    }

    // =========================
    // LIST DRAWS
    // =========================

    /**
     * Lista todos los sorteos registrados en el sistema.
     *
     * @return cadena de texto con el ID y nombre de cada sorteo
     *
     * Precondiciones:
     * - No aplica.
     *
     * Postcondiciones:
     * - No modifica el estado del sistema.
     */
    public String listDraws(){
        String msg = "";
        for(Draw d : draws){
            msg += "ID: " + d.getIdDraw() + " | Name: " + d.getName() + "\n";
        }
        return msg;
    }

    // =========================
    // FIND DRAW
    // =========================

    /**
     * Busca un sorteo por su ID.
     *
     * @param id identificador del sorteo
     * @return el objeto Draw si existe, null si no existe
     *
     * Precondiciones:
     * - El ID debe ser válido.
     *
     * Postcondiciones:
     * - No modifica el sistema.
     */
    public Draw findDrawById(int id){
        for(Draw d : draws){
            if(d.getIdDraw() == id){
                return d;
            }
        }
        return null;
    }

    /**
     * Busca un sorteo por su nombre.
     *
     * @param name nombre del sorteo
     * @return el objeto Draw si existe, null si no existe
     *
     * Precondiciones:
     * - El nombre no debe ser nulo.
     *
     * Postcondiciones:
     * - No modifica el sistema.
     */
    public Draw findDrawByName(String name){
        for(Draw d : draws){
            if(d.getName().equalsIgnoreCase(name)){
                return d;
            }
        }
        return null;
    }

    /**
     * Verifica si un sorteo existe en el sistema.
     *
     * @param name nombre del sorteo
     * @return true si existe, false si no
     *
     * Precondiciones:
     * - El nombre no debe ser nulo.
     *
     * Postcondiciones:
     * - No modifica el sistema.
     */
    public boolean drawExists(String name){
        return findDrawByName(name) != null;
    }

    // =========================
    // UPDATE DRAW
    // =========================

    /**
     * Modifica la descripción de un sorteo.
     *
     * @param name nombre del sorteo
     * @param description nueva descripción
     * @return mensaje indicando el resultado de la operación
     *
     * Precondiciones:
     * - El sorteo debe existir.
     * - El estado debe ser CREATED.
     * - La descripción no puede ser vacía.
     *
     * Postcondiciones:
     * - Se actualiza la descripción del sorteo.
     */
    public String updateDescription(String name, String description){

        Draw d = findDrawByName(name);

        if(d == null){
            return "Error: draw not found.";
        }

        if(d.getDrawStatus() != DrawStatus.CREATED){
            return "Error: draw cannot be modified.";
        }

        if(description == null || description.equals("")){
            return "Error: description cannot be empty.";
        }

        if(d.getDescription().equalsIgnoreCase(description)){
            return "Error: new description is the same as current.";
        }

        d.setDescription(description);
        return "Description updated successfully.";
    }

    /**
     * Modifica el presupuesto de un sorteo.
     *
     * @param name nombre del sorteo
     * @param budget nuevo presupuesto
     * @return mensaje de resultado
     *
     * Precondiciones:
     * - El sorteo debe existir.
     * - Estado CREATED.
     * - El presupuesto debe ser mayor a 0.
     *
     * Postcondiciones:
     * - Se actualiza el presupuesto del sorteo.
     */
    public String updateBudget(String name, double budget){

        Draw d = findDrawByName(name);

        if(d == null){
            return "Error: draw not found.";
        }

        if(d.getDrawStatus() != DrawStatus.CREATED){
            return "Error: draw cannot be modified.";
        }

        if(budget <= 0){
            return "Error: budget must be greater than 0.";
        }

        if(d.getBudget() == budget){
            return "Error: new budget is the same as current.";
        }

        d.setBudget(budget);
        return "Budget updated successfully.";
    }

    /**
     * Modifica la fecha de un sorteo.
     *
     * @param name nombre del sorteo
     * @param date nueva fecha
     * @return mensaje de resultado
     *
     * Precondiciones:
     * - El sorteo debe existir.
     * - Estado CREATED.
     * - La fecha debe ser futura.
     *
     * Postcondiciones:
     * - Se actualiza la fecha del sorteo.
     */
    public String updateDate(String name, LocalDate date){

        Draw d = findDrawByName(name);

        if(d == null){
            return "Error: draw not found.";
        }

        if(d.getDrawStatus() != DrawStatus.CREATED){
            return "Error: draw cannot be modified.";
        }

        if(date.isBefore(LocalDate.now()) || date.isEqual(LocalDate.now())){
            return "Error: date must be after today.";
        }

        if(d.getDateDraw().equals(date)){
            return "Error: new date is the same as current.";
        }

        d.setDateDraw(date);
        return "Date updated successfully.";
    }

    /**
     * Modifica la capacidad máxima de un sorteo.
     *
     * @param name nombre del sorteo
     * @param capacity nueva capacidad
     * @return mensaje de resultado
     *
     * Precondiciones:
     * - El sorteo debe existir.
     * - Estado CREATED.
     * - La capacidad debe ser mayor a 0.
     * - No puede ser menor al número actual de participantes.
     *
     * Postcondiciones:
     * - Se actualiza la capacidad del sorteo.
     */
    public String updateCapacity(String name, int capacity){

        Draw d = findDrawByName(name);

        if(d == null){
            return "Error: draw not found.";
        }

        if(d.getDrawStatus() != DrawStatus.CREATED){
            return "Error: draw cannot be modified.";
        }

        if(capacity <= 0){
            return "Error: capacity must be greater than 0.";
        }

        if(capacity < d.getParticipations().size()){
            return "Error: capacity cannot be less than current participants.";
        }

        if(d.getMaximumCapacity() == capacity){
            return "Error: new capacity is the same as current.";
        }

        d.setMaximumCapacity(capacity);
        return "Capacity updated successfully.";
    }

    // =========================
    // CLONE DRAW
    // =========================

    /**
     * Clona un sorteo existente con un nuevo nombre.
     *
     * @param name nombre del sorteo original
     * @param newName nombre del nuevo sorteo
     * @return true si se clona correctamente, false si falla
     *
     * Precondiciones:
     * - El sorteo original debe existir.
     * - El nuevo nombre no debe estar vacío.
     * - No debe existir otro sorteo con el nuevo nombre.
     *
     * Postcondiciones:
     * - Se crea un nuevo sorteo con los mismos datos y participantes.
     */
    public boolean cloneDraw(String name, String newName){

        Draw original = findDrawByName(name);

        if(original == null){
            return false;
        }

        if(newName == null || newName.equals("")){
            return false;
        }

        if(drawExists(newName)){
            return false;
        }

        Draw copy = new Draw(
            nextId++,
            newName,
            original.getDescription(),
            original.getBudget(),
            original.getDateDraw(),
            original.getMaximumCapacity()
        );

        // copiar participantes
        for(Participation p : original.getParticipations()){
            copy.addParticipant(p.getUser());
        }

        draws.add(copy);
        return true;
    }

    // =========================
    // REGISTER PARTICIPANT
    // =========================

    /**
     * Registra un participante en un sorteo.
     *
     * @param drawName nombre del sorteo
     * @param email correo del participante
     * @param name nombre del participante
     * @return mensaje indicando el resultado
     *
     * Precondiciones:
     * - El sorteo debe existir.
     * - Debe estar en estado CREATED.
     * - El correo y nombre no pueden ser vacíos.
     * - No debe existir otro participante con el mismo correo en el sorteo.
     * - El sorteo no debe estar lleno.
     *
     * Postcondiciones:
     * - Se agrega el participante al sorteo.
     */
    public String addParticipant(String drawName, String email, String name){

        Draw draw = findDrawByName(drawName);

        if(draw == null){
            return "Error: draw not found.";
        }

        if(draw.getDrawStatus() != DrawStatus.CREATED){
            return "Error: draw not available.";
        }

        if(email == null || email.isEmpty() || name == null || name.isEmpty()){
            return "Error: invalid data.";
        }

        // validar duplicado dentro del sorteo
        for(Participation p : draw.getParticipations()){
            if(p.getUser().getEmail().equalsIgnoreCase(email)){
                return "Error: participant already exists in this draw.";
            }
        }

        // validar cupo
        if(draw.getParticipations().size() >= draw.getMaximumCapacity()){
            return "Error: draw is full.";
        }

        // crear participante SOLO para este sorteo
        User user = new User(email, name, UserType.PARTICIPANT);

        draw.addParticipant(user);

        return "Participant registered successfully.";
    }

    // =========================
    // EDIT PARTICIPANT
    // =========================

    /**
     * Modifica el nombre de un participante.
     *
     * @param drawName nombre del sorteo
     * @param email correo del participante
     * @param newName nuevo nombre
     * @return mensaje de resultado
     *
     * Precondiciones:
     * - El sorteo debe existir.
     * - Debe estar en estado CREATED.
     * - El nuevo nombre no puede estar vacío.
     * - El participante debe existir.
     *
     * Postcondiciones:
     * - Se actualiza el nombre del participante.
     */
    public String updateParticipant(String drawName, String email, String newName){

        Draw draw = findDrawByName(drawName);

        if(draw == null){
            return "Error: draw not found.";
        }

        if(draw.getDrawStatus() != DrawStatus.CREATED){
            return "Error: draw cannot be modified.";
        }

        if(newName == null || newName.trim().isEmpty()){
            return "Error: name cannot be empty.";
        }

        for(Participation p : draw.getParticipations()){

            if(p.getUser().getEmail().equalsIgnoreCase(email)){

                User user = p.getUser();

                if(user.getName().equalsIgnoreCase(newName)){
                    return "Error: new name is the same as current.";
                }

                user.setName(newName);

                return "Participant updated successfully.";
            }
        }

        return "Error: participant not found.";
    }

    // =========================
    // DELETE PARTICIPANT
    // =========================

    /**
     * Elimina un participante de un sorteo.
     *
     * @param drawName nombre del sorteo
     * @param email correo del participante
     * @return mensaje de resultado
     *
     * Precondiciones:
     * - El sorteo debe existir.
     * - Debe estar en estado CREATED.
     * - El correo no puede ser vacío.
     *
     * Postcondiciones:
     * - Se elimina el participante del sorteo.
     */
    public String removeParticipant(String drawName, String email){

        Draw draw = findDrawByName(drawName);

        if(draw == null){
            return "Error: draw not found.";
        }

        if(draw.getDrawStatus() != DrawStatus.CREATED){
            return "Error: draw cannot be modified.";
        }

        if(email == null || email.trim().isEmpty()){
            return "Error: invalid email.";
        }

        for(Participation p : draw.getParticipations()){

            if(p.getUser().getEmail().equalsIgnoreCase(email)){

                draw.getParticipations().remove(p);
                return "Participant removed successfully.";
            }
        }

        return "Error: participant not found.";
    }

    // =========================
    // ADD RESTRICTION
    // =========================

    /**
     * Agrega una restricción entre dos participantes.
     *
     * @param drawName nombre del sorteo
     * @param giverEmail correo del participante que da
     * @param receiverEmail correo del participante que recibe
     * @return mensaje de resultado
     *
     * Precondiciones:
     * - El sorteo debe existir.
     * - Estado CREATED.
     * - Ambos participantes deben existir.
     * - No pueden ser el mismo participante.
     * - No debe existir ya la restricción.
     *
     * Postcondiciones:
     * - Se agrega la restricción al sorteo.
     */
    public String addRestriction(String drawName, String giverEmail, String receiverEmail){

        Draw draw = findDrawByName(drawName);

        if(draw == null){
            return "Error: draw not found.";
        }

        if(draw.getDrawStatus() != DrawStatus.CREATED){
            return "Error: draw cannot be modified.";
        }

        if(giverEmail == null || receiverEmail == null ||
        giverEmail.trim().isEmpty() || receiverEmail.trim().isEmpty()){
            return "Error: invalid emails.";
        }

        if(giverEmail.equalsIgnoreCase(receiverEmail)){
            return "Error: a participant cannot restrict themselves.";
        }

        // validar que ambos existan
        boolean giverExists = false;
        boolean receiverExists = false;

        for(Participation p : draw.getParticipations()){

            if(p.getUser().getEmail().equalsIgnoreCase(giverEmail)){
                giverExists = true;
            }

            if(p.getUser().getEmail().equalsIgnoreCase(receiverEmail)){
                receiverExists = true;
            }
        }

        if(!giverExists || !receiverExists){
            return "Error: one or both participants not found.";
        }

        // validar duplicado de restricción
        for(Restriction r : draw.getRestrictions()){

            if(r.getGiver().getEmail().equalsIgnoreCase(giverEmail) &&
            r.getReceiver().getEmail().equalsIgnoreCase(receiverEmail)){
                return "Error: restriction already exists.";
            }
        }

        // guardar restricción
        User giver = null;
        User receiver = null;

        for(Participation p : draw.getParticipations()){

            if(p.getUser().getEmail().equalsIgnoreCase(giverEmail)){
                giver = p.getUser();
            }

            if(p.getUser().getEmail().equalsIgnoreCase(receiverEmail)){
                receiver = p.getUser();
            }
        }

        draw.addRestriction(giverEmail, receiverEmail);

        return "Restriction added successfully.";
    }

    // =========================
    // RUN DRAW
    // =========================

    /**
     * Ejecuta el sorteo asignando amigos secretos de forma aleatoria.
     *
     * @param drawName nombre del sorteo
     * @return mensaje de resultado
     *
     * Precondiciones:
     * - El sorteo debe existir.
     * - Estado CREATED.
     * - Debe haber al menos 2 participantes.
     *
     * Postcondiciones:
     * - Se generan asignaciones válidas sin repetición.
     * - Se respetan las restricciones.
     * - El estado cambia a SORTED.
     */
    public String runDraw(String drawName){

        Draw draw = findDrawByName(drawName);

        if(draw == null){
            return "Error: draw not found.";
        }

        if(draw.getDrawStatus() != DrawStatus.CREATED){
            return "Error: draw cannot be executed.";
        }

        if(draw.getParticipations().size() < 2){
            return "Error: not enough participants.";
        }

        ArrayList<User> givers = new ArrayList<>();
        ArrayList<User> receivers = new ArrayList<>();

        for(Participation p : draw.getParticipations()){
            givers.add(p.getUser());
            receivers.add(p.getUser());
        }

        Random random = new Random();

        boolean valid = false;
        int attempts = 0;

        while(!valid && attempts < 1000){

            attempts++;
            valid = true;

            // random
            for(int i = receivers.size() - 1; i > 0; i--){

                int j = random.nextInt(i + 1);

                User temp = receivers.get(i);
                receivers.set(i, receivers.get(j));
                receivers.set(j, temp);
            }

            for(int i = 0; i < givers.size(); i++){

                User giver = givers.get(i);
                User receiver = receivers.get(i);

                // no puede asignarse a sí mismo
                if(giver.getEmail().equalsIgnoreCase(receiver.getEmail())){
                    valid = false;
                    break;
                }

                // respetar restricciones
                for(Restriction r : draw.getRestrictions()){

                    if(r.getGiver().getEmail().equalsIgnoreCase(giver.getEmail()) &&
                    r.getReceiver().getEmail().equalsIgnoreCase(receiver.getEmail())){
                        valid = false;
                        break;
                    }
                }

                if(!valid){
                    break;
                }
            }
        }

        if(!valid){
            return "Error: no valid assignment possible due to restrictions.";
        }

        draw.getAssignments().clear();

        for(int i = 0; i < givers.size(); i++){
            draw.getAssignments().add(
                new Assignment(givers.get(i), receivers.get(i))
            );
        }

        draw.setDrawStatus(DrawStatus.SORTED);

        return "Draw executed successfully.";
    }

    // =========================
    // CANCEL DRAW
    // =========================

    /**
     * Cancela un sorteo.
     *
     * @param drawName nombre del sorteo
     * @return mensaje de resultado
     *
     * Precondiciones:
     * - El sorteo debe existir.
     * - No debe estar ya cancelado o ejecutado.
     *
     * Postcondiciones:
     * - El estado del sorteo cambia a CANCELED.
     */
   public String cancelDraw(String drawName){

        Draw draw = findDrawByName(drawName);

        if(draw == null){
            return "Error: draw not found.";
        }

        // no permitir si ya está ejecutado o anulado
        if(draw.getDrawStatus() == DrawStatus.CANCELED){
            return "Error: draw is already canceled.";
        }

        if(draw.getDrawStatus() == DrawStatus.SORTED ||
        draw.getDrawStatus() == DrawStatus.PLAYED){
            return "Error: draw cannot be canceled because it was already executed.";
        }

        draw.setDrawStatus(DrawStatus.CANCELED);

        return "Draw canceled successfully.";
    }

    // =========================
    // STATUS
    // =========================

    /**
     * Obtiene la información general de un sorteo.
     *
     * @param drawName nombre del sorteo
     * @return cadena con información del sorteo y participantes
     *
     * Precondiciones:
     * - El sorteo debe existir.
     *
     * Postcondiciones:
     * - No modifica el sistema.
     */
    public String getDrawStatus(String drawName){

        Draw draw = findDrawByName(drawName);

        if(draw == null){
            return "Error: draw not found.";
        }

        String msg = "";

        msg += "===== DRAW INFO =====\n";
        msg += "Name: " + draw.getName() + "\n";
        msg += "Description: " + draw.getDescription() + "\n";
        msg += "Budget: " + draw.getBudget() + "\n";
        msg += "Date: " + draw.getDateDraw() + "\n";
        msg += "Status: " + draw.getDrawStatus() + "\n";

        msg += "\n--- PARTICIPANTS ---\n";

        for(Participation p : draw.getParticipations()){
            msg += "- " + p.getUser().getEmail() + " | " + p.getUser().getName() + "\n";
        }

        return msg;
    }
}