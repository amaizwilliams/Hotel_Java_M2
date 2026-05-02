package application.domain.enums;

public enum EmployeeEnums {

    RECEPCIONISTA("Recepcionista"),
    CAMARERA("Camarera"),
    GERENTE("Gerente"),
    SEGURIDAD("Seguridad"),
    MANTENIMIENTO("Mantenimiento");

    private final String description;

    EmployeeEnums(String description){
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
