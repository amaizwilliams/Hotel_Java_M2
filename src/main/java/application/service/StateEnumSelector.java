package application.service;

import application.domain.enums.State;
import application.util.FormValidationUtil;

public class StateEnumSelector {

    public static String addState(){
        String value = "";
        boolean init = true;

        while (init) {
            System.out.print("""
                    1. Activo
                    2. Inactivo
                    """);
            int option = FormValidationUtil.validateInt("Seleccione una opción:");
            switch (option) {
                case 1:
                    value = State.ACTIVO.getDescription();
                    init = false;
                    break;
                case 2:
                    value = State.INACTIVO.getDescription();
                    init = false;
                    break;
                default:
                    System.out.println("Opción no valida.");
            }
        }
        return value;
    }
}
