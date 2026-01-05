package model.user;

import java.util.ArrayList;
import java.util.List;
import model.booking.bookingRequest;
import model.listing.room;
import model.repositories.bookingRequestRepository;
import model.repositories.roomRepository;

public class owner extends user {

    private String PayoutDetails;
    private List<Integer> ownerListings = new ArrayList<>();

    public owner(int userId, String username, String email, String hashedPassword,
            userRole role, boolean isActive, java.time.LocalDateTime createdAt,
            String PayoutDetails, List<Integer> ownerListings) {
        super(userId, username, email, hashedPassword, role, isActive, createdAt);

        this.PayoutDetails = PayoutDetails;
        this.ownerListings = ownerListings;
    }

    public void addRooms(int roomId) {
        ownerListings.add(roomId);
    }

    public room editListing(int roomId, roomRepository rooms) {
        return rooms.getRoomId(roomId);
    }

    public void respondToBooking(int bookingId, boolean accepted, bookingRequestRepository requests) {
        bookingRequest br = requests.findById(bookingId);
        if (br == null) {
            throw new IllegalArgumentException("Booking request not found");
        }
        if (accepted) {
            br.acceptRequest();
        } else {
            br.rejectRequest();
        }

    }

    public List<bookingRequest> viewBookingRequests(bookingRequestRepository requests, roomRepository rooms) {
        return requests.findByOwnerId(this.getUserId(), rooms);
    }

    @Override
    public String toString() {
        return "Owner{" +
                super.toString() +
                ", PayoutDetails='" + PayoutDetails + '\'' +
                ", ownerListings=" + ownerListings +
                '}';
    }

    // getters
    public List<Integer> getRoomIds() {
        return ownerListings;
    }

}
