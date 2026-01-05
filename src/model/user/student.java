package model.user;

import java.util.List;
import java.util.Objects;
import java.time.LocalDate;

import model.listing.room;
import model.repositories.bookingRequestRepository;
import model.repositories.roomRepository;

public class student extends user {

    // Specific to the student class
    private String studentIntitution;

    public student(int userId, String username, String email, String hashedPassword,
            userRole role, boolean isActive, java.time.LocalDateTime createdAt,
            String studentIntitution) {

        super(userId, username, email, hashedPassword, role, isActive, createdAt);

        this.studentIntitution = Objects.requireNonNull(studentIntitution);
    }

    public List<room> SearchRoom(roomRepository rooms, bookingRequestRepository bookings, String city,
            LocalDate startDate, LocalDate endDate, int minOccupancy) {
        return rooms.search(city, startDate, endDate, minOccupancy, bookings);
    }

    public void CreateBookingRequest(int roomId, String dateRange) {
        // Implementation for creating booking request
    }

    public void rateRoom(int roomId, int rating, String review) {
        // Implementation for rating a room
    }

    @Override
    public String toString() {
        return "Student{" +
                super.toString() +
                ", studentIntitution='" + studentIntitution + '\'' +
                '}';
    }
}
