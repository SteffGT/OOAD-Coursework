package model.seed;

import model.user.*;
import model.listing.*;
import model.booking.*;
import model.repositories.*;
import java.util.*;

public class DemoDataLoader {

        /*
         * This entire class simply loads some pre-defined demo data, to better
         * demonstrate the application's functionality
         */

        public static void loadDemoData(userRepository users, roomRepository rooms, bookingRequestRepository requests) {

                // Seed some data
                student Student = new student(users.nextId(), "John Doe", "JohnDoe@email.com", "password123",
                                userRole.Student, true, java.time.LocalDateTime.now(), "Cardiff University");

                users.add(Student);

                owner Owner = new owner(users.nextId(), "Jane Smith", "JaneSmith@email.com", "123password",
                                userRole.Owner, true, java.time.LocalDateTime.now(), "Jane's Rentals",
                                new ArrayList<>());

                users.add(Owner);

                administrator Admin = new administrator(users.nextId(), "Admin", "Admin@email.com", "1234",
                                userRole.Administrator, true, java.time.LocalDateTime.now());

                users.add(Admin);

                Set<feature> features = new HashSet<>();
                features.add(feature.Kitchen);

                room Room = new room(1, Owner.getUserId(), "Cozy Apartment",
                                "A nice and cozy apartment in the city center.",
                                "123 Main Street", "Cardiff", "CF10 1AA", 150, features, 4, "photo.jpg", 4.5);

                rooms.add(Room);
                Owner.addRooms(Room.getRoomId());

                bookingRequest Request = new bookingRequest(requests.nextId(), Room.getRoomId(), Student.getUserId(),
                                java.time.LocalDate.of(2024, 10, 1), java.time.LocalDate.of(2024, 10, 7),
                                model.booking.status.PENDING, java.time.LocalDate.now(), java.time.LocalDate.now());

                requests.add(Request);
        }
}