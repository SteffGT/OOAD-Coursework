package model.user;

import java.util.Objects;

public class student extends user {

    // Specific to the student class
    private String studentIntitution;

    public student(int userId, String username, String email, String hashedPassword,
            userRole role, boolean isActive, java.time.LocalDateTime createdAt,
            String studentIntitution) {

        super(userId, username, email, hashedPassword, role, isActive, createdAt);

        this.studentIntitution = Objects.requireNonNull(studentIntitution);
    }

    public void SearchRoom(String location, String dateRange, int maxOccupancy) {
        // Implementation for searching rooms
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
