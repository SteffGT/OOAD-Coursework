package model.repositories.inMemory;

import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;
import model.booking.bookingRequest;
import model.booking.status;
import model.repositories.bookingRequestRepository;

public class inMemoryBookingRequestRepository implements bookingRequestRepository {

    private final List<bookingRequest> bookingRequests = new ArrayList<>();

    @Override
    public void add(bookingRequest bookingRequest) {
        bookingRequests.add(bookingRequest);
    }

    public int nextId() {
        return bookingRequests.size() + 1;
    }

    @Override
    public bookingRequest findById(int bookingId) {
        for (bookingRequest br : bookingRequests) {
            if (br.getBookingId() == bookingId) {
                return br;
            }
        }
        return null;
    }

    @Override
    public boolean hasConflictBooking(int roomId, LocalDate startDate, LocalDate endDate) {
        for (bookingRequest br : bookingRequests) {
            if (br.getBookedRoom() != roomId) {
                continue;
            }
            if (br.getBookingStatus() != status.ACCEPTED) {
                continue;
            }
            boolean overlaps = startDate.isBefore(br.getEndDate()) && endDate.isAfter(br.getStartDate());
            if (overlaps) {
                return true;
            }
        }
        return false;
    }

    @Override
    public bookingRequest findByRoom(int bookedRoom) {
        for (bookingRequest br : bookingRequests) {
            if (br.getBookedRoom() == bookedRoom) {
                return br;
            }
        }
        return null;
    }

    @Override
    public bookingRequest findAll() {
        return bookingRequests.isEmpty() ? null : bookingRequests.get(0);
    }

    @Override
    public List<bookingRequest> findByStatus(status status) {
        List<bookingRequest> requests = new ArrayList<>();
        for (bookingRequest br : bookingRequests) {
            if (br.getBookingStatus() == status) {
                requests.add(br);
            }
        }
        return requests;
    }

    @Override
    public void remove(int bookingId) {
        bookingRequests.removeIf(br -> br.getBookingId() == bookingId);
    }

}