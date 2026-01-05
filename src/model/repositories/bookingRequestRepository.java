package model.repositories;

import java.util.List;
import model.booking.bookingRequest;
import model.booking.status;

public interface bookingRequestRepository{
    void add(bookingRequest request);
    int nextId();
    bookingRequest findById(int id);
    bookingRequest findByRoom(int bookedRoom);
    bookingRequest findAll();
    List<bookingRequest> findByStatus(status status);
    void remove(int id);
}
