package application.domain.enums;

public enum BedRoomEnums {

    INDIVIDUAL ("Individual"),
    DOBLE ("Doble"),
    SUIT ("Suit");

    private String descripcion;

    BedRoomEnums(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }

}
