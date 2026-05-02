package application.service;

import application.domain.enums.EmployeeEnums;
import application.util.FormValidationUtil;

public class EmployeeEnumSelector {

    public static String employeeAddPosition() {
        String value = "";
        boolean init = true;

        while (init) {
            System.out.print("""
                    1. Recepcionista
                    2. Camarera
                    3. Gerente
                    4. Seguridad
                    5. Mantenimiento
                    """);
            int option = FormValidationUtil.validateInt("Seleccione una opción:");
            switch (option) {
                case 1:
                    value = EmployeeEnums.RECEPCIONISTA.getDescription();
                    init = false;
                    break;
                case 2:
                    value = EmployeeEnums.CAMARERA.getDescription();
                    init = false;
                    break;
                case 3:
                    value = EmployeeEnums.GERENTE.getDescription();
                    init = false;
                    break;
                case 4:
                    value = EmployeeEnums.SEGURIDAD.getDescription();
                    init = false;
                    break;
                case 5:
                    value = EmployeeEnums.MANTENIMIENTO.getDescription();
                    init = false;
                    break;
                default:
                    System.out.println("Opción no valida.");
            }
        }
        return value;
    }
}