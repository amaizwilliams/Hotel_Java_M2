package application.domain.enums;

public enum State {

    ACTIVO("Activo"),
    INACTIVO("Inactivo");

    private final String description;

    State(String description){
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
