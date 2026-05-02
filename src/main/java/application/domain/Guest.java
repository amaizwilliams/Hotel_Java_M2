package application.domain;


public class Guest extends Person{

    // ***********************************
    // Attributes
    // ***********************************
    private String origen;
    private String typeGuest;

    // ***********************************
    // Constructores
    // ***********************************
    public Guest() {
    }

    public Guest(int id, String name, String lastName, String email, String password, String state, String origen, String typeGuest) {
        super(id, name, lastName, email, password, state);
        this.origen = origen;
        this.typeGuest = typeGuest;

    }


    // ***********************************
    // Getter and Setter
    // ***********************************

    public String getOrigen() {
        return origen;
    }

    public void setOrigen(String origen) {
        this.origen = origen;
    }

    public String getTypeGuest() {
        return typeGuest;
    }

    public void setTypeGuest(String typeGuest) {
        this.typeGuest = typeGuest;
    }
}