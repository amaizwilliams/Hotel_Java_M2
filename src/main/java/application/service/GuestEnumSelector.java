package application.service;

import application.domain.enums.GuestEnums;
import application.domain.enums.State;
import application.util.FormValidationUtil;

public class GuestEnumSelector {

    public static String guestAddType(){
        String value = "";
        boolean init = true;

        while (init) {
            System.out.print("""
                    1. Nuevo
                    2. Frecuente
                    3. Fijo
                    """);
            int option = FormValidationUtil.validateInt("Seleccione una opción:");
            switch (option) {
                case 1:
                    value = GuestEnums.NUEVO.getDescripcion();
                    init = false;
                    break;
                case 2:
                    value = GuestEnums.FRECUENTE.getDescripcion();
                    init = false;
                    break;
                case 3:
                    value = GuestEnums.FIJO.getDescripcion();
                    init = false;
                    break;
                default:
                    System.out.println("Opción no valida.");
            }
        }
        return value;
    }
}
