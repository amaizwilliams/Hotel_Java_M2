package application.service.outputs;

// imports
import application.domain.Guest;
import java.util.Optional;

public interface GuestService {

    Guest createGuest(int id, String name, String lastName, String email, String password, String state, String origin, String guestType);
    Guest updateGuest(int id, String name, String lastName, String email, String password, String state, String origin, String guestType);
    Optional<Guest> getGuestById(int id);
}
