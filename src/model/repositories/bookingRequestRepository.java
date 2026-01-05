package model.repositories;

import java.util.List;
import java.time.LocalDate;

import model.booking.bookingRequest;
import model.booking.status;

public interface bookingRequestRepository {
    void add(bookingRequest request);

    int nextId();

    bookingRequest findById(int id);

    boolean hasConflictBooking(int roomId, LocalDate startDate, LocalDate endDate);

    List<bookingRequest> findByOwnerId(int ownerId, roomRepository rooms);

    void approveRequests(int bookingId);

    void rejectRequests(int bookingId);

    bookingRequest findByRoom(int bookedRoom);

    bookingRequest findAll();

    List<bookingRequest> findByStatus(status status);

    void remove(int id);
}
