package model.repositories;

import model.listing.*;
import java.util.List;
import java.time.LocalDate;

public interface roomRepository {
    void add(room bookingRequest);

    int nextId();

    room getRoomId(int id);

    room findByFeature(String feature);

    room findByOwner(room Owner);

    List<room> findAll();

    List<room> search(String location, LocalDate startDate, LocalDate endDate, int minOccupancy,
            bookingRequestRepository bookings);

    void remove(int bookingId);
}