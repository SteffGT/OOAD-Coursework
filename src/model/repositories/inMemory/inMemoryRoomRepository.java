package model.repositories.inMemory;

import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;

import model.listing.room;
import model.repositories.roomRepository;
import model.repositories.bookingRequestRepository;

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
    public List<room> search(String location, LocalDate startDate, LocalDate endDate, int minOccupancy,
            bookingRequestRepository bookings) {
        List<room> results = new ArrayList<>();
        for (room r : rooms) {
            boolean matchesLocation = r.getCity().equalsIgnoreCase(location);
            boolean matchesOccupancy = r.getMaxOccupancy() >= minOccupancy;
            boolean isAvailable = !bookings.hasConflictBooking(r.getRoomId(), startDate, endDate);

            if (matchesLocation && matchesOccupancy && isAvailable) {
                results.add(r);
            }
        }
        return results;
    }

    @Override
    public void remove(int id) {
        rooms.removeIf(room -> room.getRoomId() == id);
    }
}