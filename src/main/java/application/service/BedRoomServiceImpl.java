package application.service;

import application.domain.BedRoom;
import application.domain.BedRoomType;
import application.service.outputs.BedRoomService;
import application.service.ports.BedRoomRepositoryPort;
import application.service.ports.BedRoomTypeRepositoryPort;

import java.util.List;
import java.util.Optional;

public class BedRoomServiceImpl implements BedRoomService {

    private final BedRoomRepositoryPort bedRoomRepositoryPort;
    private final BedRoomTypeRepositoryPort bedRoomTypeRepositoryPort;

    public BedRoomServiceImpl(BedRoomRepositoryPort bedRoomRepositoryPort, BedRoomTypeRepositoryPort bedRoomTypeRepositoryPort) {
        this.bedRoomRepositoryPort = bedRoomRepositoryPort;
        this.bedRoomTypeRepositoryPort = bedRoomTypeRepositoryPort;
    }

    @Override
    public BedRoom createBedRoom(int roomId, String room, int typeId, double price, String state) {
        BedRoomType bedRoomType = addBedRoomType(typeId);

        if (bedRoomRepositoryPort.findBedRoomById(roomId).isPresent()) {
            throw new IllegalArgumentException("Ya existe una habitación con el ID: " + roomId);
        }

        BedRoom bedRoom = new BedRoom(roomId, room, bedRoomType, price, state);

        bedRoomRepositoryPort.saveBedRoom(bedRoom);

        return bedRoom;
    }

    @Override
    public BedRoom updateBedRoom(int id, String room, int typeId, double price, String state) {
        BedRoom bedRoom = bedRoomRepositoryPort.findBedRoomById(id)
                .orElseThrow(()-> new IllegalArgumentException(
                        "Habitación no encontrada"
                ));

        BedRoomType bedRoomType = addBedRoomType(typeId);

        bedRoom.setRoomId(id);
        bedRoom.setRoom(room);
        bedRoom.setBedRoomType(bedRoomType);
        bedRoom.setPrice(price);
        bedRoom.setState(state);

        bedRoomRepositoryPort.updateBedRoom(bedRoom.getRoomId(), bedRoom);
        return bedRoom;
    }

    @Override
    public Optional<BedRoom> getBedRoomById(int id) {
        return bedRoomRepositoryPort
                .findBedRoomById(id);
    }

    @Override
    public List<BedRoom> getAllBedRooms() {
        return bedRoomRepositoryPort.findAllBedRooms();
    }

    @Override
    public void deleteBedRoomById(int id) {
        bedRoomRepositoryPort.deleteBedRoomById(id);
    }

    private BedRoomType addBedRoomType(int typeId){
        BedRoomType bedRoomType = bedRoomTypeRepositoryPort
                .findBedRoomTypeById(typeId)
                .orElseThrow(()-> new IllegalArgumentException(
                        "No existe un tipo de habitación con id " + typeId
                ));
        return bedRoomType;
    }
}
