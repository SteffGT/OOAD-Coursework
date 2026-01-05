package model.repositories.inMemory;

import java.util.ArrayList;
import java.util.List;
import model.listing.room;
import model.repositories.roomRepository;

public class inMemoryRoomRepository implements roomRepository {

    private final List<room> rooms = new ArrayList<>();

    @Override
    public void add(room room) {
        rooms.add(room);
    }

    @Override
    public int nextId() {
        return rooms.size() + 1;
    }

    @Override
    public room getRoomId(int id) {
        for (room room : rooms) {
            if (room.getRoomId() == id) {
                return room;
            }
        }
        return null;
    }

    @Override
    public room findByFeature(String feature) {
        for (room room : rooms) {
            if (room.getFeatures().contains(feature)) {
                return room;
            }
        }
        return null;
    }

    @Override
    public room findByOwner(room Owner) {
        for (room room : rooms) {
            if (room.getOwnerId() == Owner.getOwnerId()) {
                return room;
            }
        }
        return null;
    }

    @Override
    public List<room> findAll() {
        return new ArrayList<>(rooms);
    }


    @Override
    public void remove(int id) {
        rooms.removeIf(room -> room.getRoomId() == id);
    }
}