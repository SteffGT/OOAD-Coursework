package model;

import model.repositories.*;
import model.repositories.inMemory.*;
import model.user.*;

public class application {
    
    public static void main(String[] args) {
        
        // Create repositories
        userRepository users = new inMemoryUserRepository();
        roomRepository rooms = new inMemoryRoomRepository();
        bookingRequestRepository requests = new inMemoryBookingRequestRepository();

        // Seed some data
        student Student = new student(1, "John Doe", "JohnDoe@email.com", "password123", 
            userRole.Student, true, java.time.LocalDateTime.now(), "Cardiff University");

        users.add(Student);

        System.out.println(users.findAll());

    }
}
