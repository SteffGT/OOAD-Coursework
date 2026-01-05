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

        System.out.println("=== AUTH TEST ===");
        System.out.println(Student.authenticate("password123"));
        System.out.println(Student.authenticate("wrong"));

        System.out.println("\n=== DEACTIVATE TEST ===");
        System.out.println(Student.isActive());
        Student.deactivate();
        System.out.println(Student.isActive());

        System.out.println("\n=== CHANGE EMAIL TEST ===");
        System.out.println(Student.getEmail());
        Student.changeEmail("john.doe@cardiff.ac.uk");
        System.out.println(Student.getEmail());
    }
}
