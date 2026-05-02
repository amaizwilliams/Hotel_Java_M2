package application.service;

import java.util.List;
import java.util.Optional;

import application.domain.Guest;
import application.repository.GuestRepository;
import application.service.outputs.GuestAdminService;
import application.service.outputs.GuestService;
import application.service.ports.GuestRepositoryPort;

public class GuestAdminServiceImpl implements GuestAdminService {

    private final GuestRepositoryPort guestRepositoryPort;

    public GuestAdminServiceImpl(GuestRepositoryPort guestRepositoryPort) {
        this.guestRepositoryPort = guestRepositoryPort;
    }

    @Override
    public List<Guest> getAllGuests() {
        return guestRepositoryPort.findAllGuests();
    }

    @Override
    public void deleteGuestById(int id) {
        guestRepositoryPort.deleteGuestById(id);
    }

}
