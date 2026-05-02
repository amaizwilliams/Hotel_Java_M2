package application.userInterfice;

import application.util.FormValidationUtil;
import application.view.BedRoomView;
import application.view.EmployeeView;
import application.view.GuestView;
import java.util.Scanner;

public class MenuApp {

    Scanner sc = new Scanner(System.in);

    private final GuestView guestView;
    private final BedRoomView bedRoomView;
    private final EmployeeView employeeView;

    public MenuApp(GuestView guestView, BedRoomView bedRoomView, EmployeeView employeeView) {
        this.guestView = guestView;
        this.bedRoomView = bedRoomView;
        this.employeeView = employeeView;
    }


    public void showMainMenu() {

        System.out.println("Bienvenido al Hotel Java");
        int init = FormValidationUtil.validateInt("Presione 1 para iniciar la aplicación");

        while (init != 0) {
            int option = FormValidationUtil.validateInt("""
                    \nSeleccione una opción:
                    1. Registrar Usuario.
                    2. Iniciar Sesión.
                    3. Salir.
                    """);
            switch (option) {
                case 1:
                    System.out.println("Registrar Usuario");
                    guestView.createGuest();
                    break;
                case 2:
                    System.out.println("Iniciar sesión");
                    showMenus();
                    break;
                case 3:
                    init = 0;
                    break;
                default:
                    System.out.println("Opción no valida, por favor seleccione una opción valida");
            }
        }
    }

    public void showMenus() {
        System.out.println("\nMenus:");

        boolean init = true;
        while (init) {
            int option = FormValidationUtil.validateInt("""
                    Seleccione una opción:
                    1. Menu Habitaciones
                    2. Menu Huéspedes
                    3. Menu Empleados
                    4. Salir
                    """);
            switch (option){
                case 1:
                    showBedRoomMenu();
                    break;
                case 2:
                    showGuestMenu();
                    break;
                case 3:
                    showEmployeeMenu();
                    break;
                case 4:
                    System.out.println("Saliendo...");
                    init = false;
                    break;
            }
        }
    }


    public void showGuestMenu(){

        System.out.println("\nMenu Huéspedes");

        boolean init = true;

        while(init){
            int option = FormValidationUtil.validateInt("""
                \nSeleccione una opción:
                1. Crear Huésped
                2. Actualizar Huésped
                3. Buscar Huésped por id
                4. Listar Huéspedes
                5. Eliminar Huésped
                6. Salir
                """);
            switch (option){
                case 1:
                    System.out.println("\nCrear Huésped");
                    guestView.createGuest();
                    break;
                case 2:
                    System.out.println("\nActualizar Huésped");
                    guestView.updateGuest();
                    break;
                case 3:
                    System.out.println("\nBuscar huésped por id: ");
                    guestView.getGuestById();
                    break;
                case 4:
                    System.out.println("\nListar Huéspedes");
                    guestView.getAllGuests();
                    break;
                case 5:
                    System.out.println("\nEliminar Huésped");
                    guestView.deleteGuestById();
                    break;
                case 6:
                    System.out.println("Saliendo del menu de huéspedes");
                    init = false;
                    break;
                default:
                    System.out.println("Opción no valida, por favor seleccione una opción valida");
            }
        }
    }

    public void showBedRoomMenu(){

        System.out.println("\nMenu Habitaciones");

        boolean init = true;

        while(init){

            int option = FormValidationUtil.validateInt("""
                    \nSeleccione una opción:
                    1. Crear Habitación
                    2. Actualizar Habitación
                    3. Buscar Habitaciones por id
                    4. Listar Habitaciones
                    5. Eliminar Habitación
                    6. Salir
                    """);
            switch (option){
                case 1:
                    System.out.println("Crear Habitación");
                    bedRoomView.createBedRoom();
                    break;
                case 2:
                    System.out.println("Actualizar Habitación");
                    bedRoomView.updateBedRoom();
                    break;
                case 3:
                    System.out.println("Buscar Habitación por id");
                    bedRoomView.getBedRoomById();
                    break;
                case 4:
                    System.out.println("Listar Habitaciones");
                    bedRoomView.getAllBedRooms();
                    break;
                case 5:
                    System.out.println("Eliminar Habitaciones");
                    bedRoomView.deleteBedRoomById();
                    break;
                case 6:
                    System.out.println("Saliendo del menu de habitaciones");
                    init = false;
                    break;
                default:
                    System.out.println("Opción no valida, por favor seleccione una opción valida");
            }
        }
    }

    public void showEmployeeMenu(){

        System.out.println("\nMenu Empleados");

        boolean init = true;

        while(init){
            int option = FormValidationUtil.validateInt("""
                \nSeleccione una opción:
                1. Crear Empleado
                2. Actualizar Empleado
                3. Buscar Empleado por id
                4. Listar Empleado
                5. Eliminar Empleado
                6. Salir
                """);
            switch (option){
                case 1:
                    System.out.println("\nCrear Empleado");
                    employeeView.createEmployee();
                    break;
                case 2:
                    System.out.println("\nActualizar Empleado");
                    employeeView.updateEmployee();
                    break;
                case 3:
                    System.out.println("\nBuscar Empleado por id: ");
                    employeeView.getEmployeeById();
                    break;
                case 4:
                    System.out.println("\nListar Empleado");
                    employeeView.getAllEmployees();
                    break;
                case 5:
                    System.out.println("\nEliminar Empleado");
                    employeeView.deleteEmployeeById();
                    break;
                case 6:
                    System.out.println("Saliendo del menu de Empleados");
                    init = false;
                    break;
                default:
                    System.out.println("Opción no valida, por favor seleccione una opción valida");
            }
        }
    }
}
