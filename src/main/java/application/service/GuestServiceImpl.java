package application.service;

import application.domain.Guest;
import application.domain.enums.State;
import application.service.outputs.GuestService;
import application.service.ports.GuestRepositoryPort;

import java.util.Optional;

public class GuestServiceImpl implements GuestService {

    private final GuestRepositoryPort guestRepositoryPort;

    public GuestServiceImpl(GuestRepositoryPort guestRepositoryPort) {
        this.guestRepositoryPort = guestRepositoryPort;
    }


    @Override
    public Guest createGuest(int id, String name, String lastName, String email, String password, String state, String origin, String guestType) {
        if(guestRepositoryPort.findGuestById(id).isPresent()){
            throw new IllegalArgumentException("Ya existe un huésped con el ID: " + id);
        }

        Guest guest = new Guest(id, name, lastName, email, password, state, origin, guestType);

        guestRepositoryPort.saveGuest(guest);

        return guest;
    }

    @Override
    public Guest updateGuest(int id, String name, String lastName, String email, String password, String state, String origin, String guestType) {
        Guest guest = guestRepositoryPort.findGuestById(id)
                        .orElseThrow(() -> new IllegalArgumentException("Huésped no encontrado."));

        guest.setId(id);
        guest.setName(name);
        guest.setLastName(lastName);
        guest.setEmail(email);
        guest.setPassword(password);
        guest.setState(state);
        guest.setOrigen(origin);
        guest.setTypeGuest(guestType);

        guestRepositoryPort.updateGuest(guest.getId(), guest);
        return guest;
    }

    @Override
    public Optional<Guest> getGuestById(int id) {
        return guestRepositoryPort.findGuestById(id);
    }
}

