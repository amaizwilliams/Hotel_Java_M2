package application.view;

import application.domain.Guest;
import application.domain.enums.State;
import application.service.GuestEnumSelector;
import application.service.StateEnumSelector;
import application.service.outputs.GuestAdminService;
import application.service.outputs.GuestService;
import application.util.FormValidationUtil;

import java.util.List;

public class GuestView {

    private final GuestService guestService;
    private final GuestAdminService guestAdminService;

    public GuestView(GuestService guestService, GuestAdminService guestAdminService) {
        this.guestService = guestService;
        this.guestAdminService = guestAdminService;
    }

    public void createGuest(){
        try {
            int id = FormValidationUtil.validateInt("Ingresa el id del nuevo Huesped:");
            String name = FormValidationUtil.validateString("Ingrese el nombre del Huesped: ");
            String lastName = FormValidationUtil.validateString("Ingrese el apellido del Huesped: ");
            String email = FormValidationUtil.validateString("Ingrese el correo del Huesped: ");
            String password = FormValidationUtil.validateString("Ingrese la contraseña del Huesped: ");
            System.out.println("Ingrese el estado del huésped:");
            String state = StateEnumSelector.addState();
            String origin = FormValidationUtil.validateString("Ingrese el origen del huesped: ");
            System.out.println("Ingrese el Tipo de huésped:");
            String guestType = GuestEnumSelector.guestAddType();

            Guest created = guestService.createGuest(id, name, lastName, email, password, state, origin, guestType);
            System.out.println("Huésped creado: ID " + created.getId());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void updateGuest() {
        int id = FormValidationUtil.validateInt("Ingrese el ID del Huésped a actualizar: ");

        try {
            Guest currentGuest = guestService.getGuestById(id)
                    .orElseThrow(() -> new IllegalArgumentException("El huésped no existe"));

            String name = currentGuest.getName();
            String lastName = currentGuest.getLastName();
            String email = currentGuest.getEmail();
            String password = currentGuest.getPassword();
            String state = currentGuest.getState();
            String origin = currentGuest.getOrigen();
            String guestType = currentGuest.getTypeGuest();

            System.out.println("\nHuésped actual:\n" +
                    "ID: " + id + "\n" +
                    "Nombre: " + name + "\n" +
                    "Apellido: " + lastName + "\n" +
                    "Correo: " + email + "\n" +
                    "Contraseña: " + password + "\n" +
                    "Estado: " + state + "\n" +
                    "Origen: " + origin + "\n" +
                    "Tipo de huésped: " + guestType);

            int option = FormValidationUtil.validateInt("""
                    1. Nombre
                    2. Apellido
                    3. Correo
                    4. Contraseña
                    5. Estado
                    6. Origen
                    7. Tipo de huésped
                    """);
            switch (option){
                case 1:
                    name = FormValidationUtil.validateString("Ingrese el nuevo nombre: ");
                    break;
                case 2:
                    lastName = FormValidationUtil.validateString("Ingrese el nuevo apellido: ");
                    break;
                case 3:
                    email = FormValidationUtil.validateString("Ingrese el nuevo correo: ");
                    break;
                case 4:
                    password = FormValidationUtil.validateString("Ingrese la nueva contraseña: ");
                    break;
                case 5:
                    System.out.println("Ingrese el nuevo estado:");
                    state = StateEnumSelector.addState();
                    break;
                case 6:
                    origin = FormValidationUtil.validateString("Ingrese el nuevo origen: ");
                    break;
                case 7:
                    System.out.println("Ingrese el nuevo tipo de huésped: ");
                    guestType = GuestEnumSelector.guestAddType();
                    break;
                default:
                    System.out.println("Seleccione una opción valida.");
            }

            guestService.updateGuest(id, name, lastName, email, password, state, origin, guestType);

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void getAllGuests() {
        System.out.println("Mostrando todos los huésped...");

        List<Guest> guestList = guestAdminService.getAllGuests();

        for (Guest guest : guestList){
            System.out.println(guest.getId() + " "
            + guest.getName() + " "
            + guest.getLastName() + " "
            + guest.getEmail() + " "
            + guest.getPassword() + " "
            + guest.getState() + " "
            + guest.getOrigen() + " "
            + guest.getTypeGuest());
        }
    }

    public void getGuestById() {
        try {
            Guest guest = guestService.getGuestById(FormValidationUtil.validateInt("Ingrese el ID del huésped a buscar: "))
                    .orElseThrow(() -> new IllegalArgumentException("Huésped no encontrado."));

            System.out.println("\nHuésped encontrado:\n" +
                    "ID: " + guest.getId() + "\n" +
                    "Nombre: " + guest.getName() + "\n" +
                    "Apellido: " + guest.getLastName() + "\n" +
                    "Correo: " + guest.getEmail() + "\n" +
                    "Contraseña: " + guest.getPassword() + "\n" +
                    "Estado: " + guest.getState() + "\n" +
                    "Origen: " + guest.getOrigen() + "\n" +
                    "Tipo de huésped: " + guest.getTypeGuest());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void deleteGuestById(){
        guestAdminService.deleteGuestById(FormValidationUtil.validateInt("Ingrese el ID del Huésped a eliminar: "));
    }

}
