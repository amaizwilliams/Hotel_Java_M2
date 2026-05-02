package application.repository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import application.domain.Guest;
import application.domain.enums.GuestEnums;
import application.domain.enums.State;
import application.service.ports.GuestRepositoryPort;


public class GuestRepository implements GuestRepositoryPort {

    List<Guest> guests = new ArrayList<>(
        Arrays.asList(
            new Guest(1, "Maria", "gomez", "mg@gmail.com", "12345678", State.ACTIVO.getDescription(), "Medellín", GuestEnums.NUEVO.getDescripcion()),
            new Guest(2, "Juan", "Perez", "juan@mail.com","12345678", State.ACTIVO.getDescription(), "Bogotá", GuestEnums.FRECUENTE.getDescripcion()),
            new Guest(3, "Pedro", "Ramirez", "ramirez@gmail.com", "654321", State.ACTIVO.getDescription(), "Panama", GuestEnums.FIJO.getDescripcion())
        )
    );

    @Override
    public Guest saveGuest(Guest guest) {
        guests.add(guest);
        return guest;
    }

    @Override
    public Guest updateGuest(int id, Guest guest) {
        for(int i=0; i<guests.size(); i++){
            if (guests.get(i).getId() == id){
                guests.set(i, guest);
                return guest;
            }
        }
        throw new IllegalArgumentException("Huésped con ID " + id + " no existe.");
    }

    @Override
    public Optional<Guest> findGuestById(int id) {
        for (Guest guest : guests){
            if(guest.getId() == id){
                return Optional.of(guest);
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Guest> findAllGuests() {
        return guests;
    }

    @Override
    public void deleteGuestById(int id) {
        for (Guest guest : guests){
            if(guest.getId() == id){
                guests.remove(guest);
                System.out.println("Huésped con ID " + id + " ha sido eliminado.");
                return;
            }
        }
        System.out.println("Huésped con ID " + id + " no encontrado.");
    }
}
