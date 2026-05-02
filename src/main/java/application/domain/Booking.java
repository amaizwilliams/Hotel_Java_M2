package application.domain;

import java.util.List;
import java.util.Scanner;

public class Booking {

    // ***********************************
    // Attributes
    // ***********************************
    private int id;
    private String fecha;
    private int cantidad;
    private int idGuest;
    private int idService;
    private int idBedRoom;


    // ***********************************
    // Constructores
    // ***********************************
    public Booking() {}

    public Booking(int id, String fecha, int cantidad, int idGuest, int idService, int idBedRoom) {
        this.id = id;
        this.fecha = fecha;
        this.cantidad = cantidad;
        this.idGuest = idGuest;
        this.idService = idService;
        this.idBedRoom = idBedRoom;
    }


    // ***********************************
    // Getter and Setter
    // ***********************************

    public int getId() { return id; }

    public void setId(int id) { this.id = id; }

    public String getFecha() { return fecha; }

    public void setFecha(String fecha) { this.fecha = fecha; }

    public int getCantidad() { return cantidad; }

    public void setCantidad(int cantidad) { this.cantidad = cantidad; }

    public int getIdGuest() { return idGuest; }

    public void setIdGuest(int idGuest) { this.idGuest = idGuest; }

    public int getIdService() { return idService; }

    public void setIdService(int idService) { this.idService = idService; }

    public int getIdBedRoom() { return idBedRoom; }

    public void setIdBedRoom(int idBedRoom) { this.idBedRoom = idBedRoom; }

}
