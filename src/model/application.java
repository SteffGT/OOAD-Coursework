package model;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import model.listing.*;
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

        owner Owner = new owner(2, "Jane Smith", "JaneSmith@email.com", "123password", 
                userRole.Owner, true, java.time.LocalDateTime.now(), "Jane's Rentals", new ArrayList<>());

        users.add(Owner);

        Set<feature> features = new HashSet<>();
        features.add(feature.Kitchen);

        room Room = new room(1, Owner.getUserId(), "Cozy Apartment", "A nice and cozy apartment in the city center.", 
                "123 Main Street", "Cardiff", "CF10 1AA", 150, features, 4, "photo.jpg", null, 4.5);

        rooms.add(Room);
        Owner.addRooms(Room.getRoomId());

        System.out.println("==================== All Rooms ====================");
        System.out.println(rooms.findAll());

        System.out.println("==================== All Users ====================");
        System.out.println(users.findAll());
    }
}
