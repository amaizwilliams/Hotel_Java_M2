package application.service;

import application.domain.enums.BedRoomState;
import application.util.FormValidationUtil;

public class BedRoomStateSelector {

    public static String bedRoomAddState(){
        String value = "";
        boolean init = true;

        while (init) {
            System.out.print("""
                    1. Disponible
                    2. Ocupada
                    3. En Mantenimiento
                    4. Reservada
                    """);
            int option = FormValidationUtil.validateInt("Seleccione una opción:");
            switch (option) {
                case 1:
                    value = BedRoomState.DISPONIBLE.getDescription();
                    init = false;
                    break;
                case 2:
                    value = BedRoomState.OCUPADA.getDescription();
                    init = false;
                    break;
                case 3:
                    value = BedRoomState.MANTENIMIENTO.getDescription();
                    init = false;
                    break;
                case 4:
                    value = BedRoomState.RESERVADA.getDescription();
                    init = false;
                    break;
                default:
                    System.out.println("Opción no valida.");

            }
        }
        return value;
    }
}
