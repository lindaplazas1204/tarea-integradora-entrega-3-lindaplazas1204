package ui;

import java.util.Scanner;
import model.Controller;
import model.Draw;
import model.Participation;

import java.time.LocalDate;



public class SecretDraw {

    private Scanner reader;
    private Controller controller;
    private boolean exit;

    /**
     * Constructor de la aplicación SecretDraw.
     *
     * Precondiciones:
     * - No aplica.
     *
     * Postcondiciones:
     * - Se inicializa el lector de datos.
     * - Se crea una instancia del Controller.
     * - Se establece el estado de ejecución en falso.
     */
    public SecretDraw() {
        reader = new Scanner(System.in);
        controller = new Controller();
        exit = false;
    }

    /**
     * Método principal que inicia la ejecución del programa.
     *
     * @param args argumentos de línea de comandos
     *
     * Precondiciones:
     * - No aplica.
     *
     * Postcondiciones:
     * - Se inicia el menú interactivo del sistema.
     */
    public static void main(String[] args) {
        SecretDraw app = new SecretDraw();
        app.startProgram();
    }

    /**
     * Inicia el ciclo principal del programa mostrando el menú.
     *
     * Precondiciones:
     * - El sistema debe estar correctamente inicializado.
     *
     * Postcondiciones:
     * - El menú se ejecuta continuamente hasta que el usuario decida salir.
     */
    public void startProgram() {
        while (!exit) {
            int option = showMenu();
            executeOption(option);
        }
    }

    /**
     * Muestra el menú de opciones al usuario y captura la opción seleccionada.
     *
     * @return número correspondiente a la opción seleccionada
     *
     * Precondiciones:
     * - El lector debe estar inicializado.
     *
     * Postcondiciones:
     * - Se retorna la opción ingresada por el usuario.
     */
    public int showMenu() {
        System.out.println("\n===== SECRET DRAW MENU =====");
        System.out.println("1. Register draw");
        System.out.println("2. Edit draw");
        System.out.println("3. Clone draw");
        System.out.println("4. Register participant");
        System.out.println("5. Edit participant");
        System.out.println("6. Delete participant");
        System.out.println("7. Add restriction");
        System.out.println("8. Run draw");
        System.out.println("9. Cancel draw");
        System.out.println("10. Check draw status");
        System.out.println("11. Exit");

        System.out.print("Select an option: ");
        int option = reader.nextInt();
        reader.nextLine();
        return option;
    }

    /**
     * Ejecuta la acción correspondiente según la opción seleccionada.
     *
     * @param option opción seleccionada por el usuario
     *
     * Precondiciones:
     * - La opción debe corresponder a un valor del menú.
     *
     * Postcondiciones:
     * - Se ejecuta el método correspondiente a la opción.
     */
    public void executeOption(int option) {

        switch (option) {

            case 1:
                registerDraw();
                break;

            case 2:
                editDraw();
                break;

            case 3:
                cloneDraw();
                break;

            case 4:
                registerParticipant();
                break;

            case 5:
                editParticipant();
                break;

            case 6:
                deleteParticipant();
                break;

            case 7:
                addRestriction();
                break;

            case 8:
                runDraw();
                break;

            case 9:
                cancelDraw();
                break;

            case 10:
                checkDrawStatus();
                break;

            case 11:
                exit = true;
                System.out.println("Exiting program...");
                break;

            default:
                System.out.println("Invalid option.");
        }
    }

    // =========================
    // REQ 1 - REGISTER DRAW
    // =========================

    /**
     * Permite registrar un nuevo sorteo solicitando datos al usuario.
     *
     * Precondiciones:
     * - El usuario debe ingresar datos válidos.
     *
     * Postcondiciones:
     * - Se intenta crear un sorteo en el sistema.
     * - Se muestra un mensaje indicando éxito o error.
     */
    public void registerDraw() {

        System.out.print("Enter draw name: ");
        String name = reader.nextLine();

        System.out.print("Enter description: ");
        String description = reader.nextLine();

        System.out.print("Enter budget: ");
        double budget = reader.nextDouble();

        System.out.print("Enter draw's date (yyyy mm dd): ");
        LocalDate drawDate = LocalDate.of(reader.nextInt(), reader.nextInt(), reader.nextInt());

        LocalDate today = LocalDate.now();

        while(drawDate.isBefore(today) || drawDate.isEqual(today)){
            System.out.println("The draw date must be after today");
            System.out.print("Enter draw's date again (yyyy mm dd): ");
            drawDate = LocalDate.of(reader.nextInt(), reader.nextInt(), reader.nextInt());
        }

        System.out.print("Enter maximum capacity: ");
        int maximumCapacity = reader.nextInt();
        reader.nextLine();

        boolean created = controller.createDraw(name, description, budget, drawDate, maximumCapacity);

        if(created){
            System.out.println("Draw created successfully");
        } else {
            System.out.println("Error creating draw");
        }
    }

    // =========================
    // REQ 2 - EDIT DRAW
    // =========================

    /**
     * Permite modificar la información de un sorteo existente.
     *
     * Precondiciones:
     * - El sorteo debe existir.
     *
     * Postcondiciones:
     * - Se modifica el atributo seleccionado del sorteo.
     * - Se muestra el resultado de la operación.
     */
    public void editDraw(){

        System.out.print("Enter draw name to edit: ");
        String name = reader.nextLine();

        if(!controller.drawExists(name)){
            System.out.println("Error: draw not found.");
            return;
        }

        int option;

        do{
            System.out.println("\n--- EDIT DRAW MENU ---");
            System.out.println("1. Edit description");
            System.out.println("2. Edit budget");
            System.out.println("3. Edit date");
            System.out.println("4. Edit maximum capacity");
            System.out.println("5. Exit");

            option = reader.nextInt();
            reader.nextLine();

            switch(option){

                case 1:
                    System.out.print("New description: ");
                    String description = reader.nextLine();
                    System.out.println(controller.updateDescription(name, description));
                    break;

                case 2:
                    System.out.print("New budget: ");
                    double budget = reader.nextDouble();
                    reader.nextLine();
                    System.out.println(controller.updateBudget(name, budget));
                    break;

                case 3:
                    System.out.print("New date (yyyy mm dd): ");
                    LocalDate date = LocalDate.of(reader.nextInt(), reader.nextInt(), reader.nextInt());
                    reader.nextLine();
                    System.out.println(controller.updateDate(name, date));
                    break;

                case 4:
                    System.out.print("New maximum capacity: ");
                    int max = reader.nextInt();
                    reader.nextLine();
                    System.out.println(controller.updateCapacity(name, max));
                    break;
                case 5:
                    System.out.println("Returning to menu...");
                    break;

                default:
                    System.out.println("Invalid option.");
            }

        }while(option != 5);
}

    // =========================
    // REQ 3 - CLONE DRAW
    // =========================

    /**
     * Permite clonar un sorteo existente.
     *
     * Precondiciones:
     * - El sorteo original debe existir.
     * - El nuevo nombre debe ser válido.
     *
     * Postcondiciones:
     * - Se crea una copia del sorteo con los mismos datos y participantes.
     */
    public void cloneDraw(){

        System.out.println(controller.listDraws());

        System.out.print("Enter draw name to clone: ");
        String name = reader.nextLine();

        // validar si existe
        if(!controller.drawExists(name)){
            System.out.println("Error: draw not found.");
            return;
        }

        System.out.print("Enter new name for the cloned draw: ");
        String newName = reader.nextLine();

        boolean result = controller.cloneDraw(name, newName);

        if(result){
            System.out.println("Draw cloned successfully.");
        } else {
            System.out.println("Error: could not clone draw.");
            System.out.println("Possible reasons:");
            System.out.println("- Name is empty or already used");
            System.out.println("- Problem copying participants");
        }
    }

    // =========================
    // REQ 4 - REGISTER PARTICIPANT
    // =========================

    /**
     * Permite registrar un participante en un sorteo.
     *
     * Precondiciones:
     * - El sorteo debe existir.
     * - Los datos ingresados deben ser válidos.
     *
     * Postcondiciones:
     * - Se intenta registrar el participante en el sorteo.
     * - Se muestra el resultado al usuario.
     */
   public void registerParticipant(){

        System.out.println(controller.listDraws());

        System.out.print("Enter draw name: ");
        String drawName = reader.nextLine();

        System.out.print("Enter participant email: ");
        String email = reader.nextLine();

        System.out.print("Enter participant name: ");
        String name = reader.nextLine();

        String result = controller.addParticipant(drawName, email, name);

        System.out.println(result);
    }

    // =========================
    // REQ 5 - EDIT PARTICIPANT
    // =========================

    /**
     * Permite modificar el nombre de un participante en un sorteo.
     *
     * Precondiciones:
     * - El sorteo debe existir.
     * - El participante debe existir.
     *
     * Postcondiciones:
     * - Se actualiza el nombre del participante.
     * - Se muestra el resultado de la operación.
     */
    public void editParticipant(){

        System.out.println(controller.listDraws());

        System.out.print("Enter draw name: ");
        String drawName = reader.nextLine();

        System.out.print("Enter participant email: ");
        String email = reader.nextLine();

        System.out.print("Enter new name: ");
        String newName = reader.nextLine();

        String result = controller.updateParticipant(drawName, email, newName);

        System.out.println(result);
    }

    // =========================
    // REQ 6 - DELETE PARTICIPANT
    // =========================

    /**
     * Permite eliminar un participante de un sorteo.
     *
     * Precondiciones:
     * - El sorteo debe existir.
     * - El participante debe existir.
     *
     * Postcondiciones:
     * - Se elimina el participante del sorteo.
     * - Se muestra el resultado de la operación.
     */
    public void deleteParticipant(){

        System.out.println(controller.listDraws());

        System.out.print("Enter draw name: ");
        String drawName = reader.nextLine();

        Draw draw = controller.findDrawByName(drawName);

        if(draw == null){
            System.out.println("Error: draw not found.");
            return;
        }

        // mostrar participantes
        System.out.println("\nParticipants:");
        for(Participation p : draw.getParticipations()){
            System.out.println("- " + p.getUser().getEmail() + " | " + p.getUser().getName());
        }

        System.out.print("\nEnter participant email to delete: ");
        String email = reader.nextLine();

        String result = controller.removeParticipant(drawName, email);

        System.out.println(result);
    }

    // =========================
    // REQ 7 - ADD RESTRICTION
    // =========================

    /**
     * Permite registrar una restricción entre dos participantes.
     *
     * Precondiciones:
     * - El sorteo debe existir.
     * - Ambos participantes deben existir.
     *
     * Postcondiciones:
     * - Se registra la restricción en el sistema.
     * - Se muestra el resultado al usuario.
     */
    public void addRestriction(){

        System.out.println(controller.listDraws());

        System.out.print("Enter draw name: ");
        String drawName = reader.nextLine();

        Draw draw = controller.findDrawByName(drawName);

        if(draw == null){
            System.out.println("Error: draw not found.");
            return;
        }

        // mostrar participantes
        System.out.println("\nParticipants:");
        for(Participation p : draw.getParticipations()){
            System.out.println("- " + p.getUser().getEmail() + " | " + p.getUser().getName());
        }

        System.out.print("\nEnter giver email: ");
        String giver = reader.nextLine();

        System.out.print("Enter receiver email: ");
        String receiver = reader.nextLine();

        String result = controller.addRestriction(drawName, giver, receiver);

        System.out.println(result);
    }

    // =========================
    // REQ 8 - RUN DRAW
    // =========================

    /**
     * Ejecuta el sorteo asignando amigos secretos de forma aleatoria.
     *
     * Precondiciones:
     * - El sorteo debe existir.
     * - Debe tener suficientes participantes.
     *
     * Postcondiciones:
     * - Se generan asignaciones válidas.
     * - Se muestra el resultado al usuario.
     */
  public void runDraw(){

        System.out.println(controller.listDraws());

        System.out.print("Enter draw name: ");
        String drawName = reader.nextLine();

        String result = controller.runDraw(drawName);

        System.out.println(result);
    }

    // =========================
    // REQ 9 - CANCEL DRAW
    // =========================

    /**
     * Permite anular un sorteo.
     *
     * Precondiciones:
     * - El sorteo debe existir.
     *
     * Postcondiciones:
     * - Se cambia el estado del sorteo a CANCELED.
     * - Se muestra el resultado al usuario.
     */
    public void cancelDraw(){

        System.out.println(controller.listDraws());

        System.out.print("Enter draw name: ");
        String drawName = reader.nextLine();

        String result = controller.cancelDraw(drawName);

        System.out.println(result);
    }

    // =========================
    // REQ 10 - CHECK STATUS
    // =========================

    /**
     * Consulta la información general de un sorteo.
     *
     * Precondiciones:
     * - El sorteo debe existir.
     *
     * Postcondiciones:
     * - Se muestra la información del sorteo y sus participantes.
     */
   public void checkDrawStatus(){
        System.out.println(controller.listDraws());

        System.out.print("Enter draw name: ");
        String drawName = reader.nextLine();

        String result = controller.getDrawStatus(drawName);

        System.out.println(result);
    }
}