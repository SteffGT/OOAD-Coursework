package model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.List;

import model.booking.bookingRequest;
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

                // Load demo data
                model.seed.DemoDataLoader.loadDemoData(users, rooms, requests);

                // Application logic
                Scanner userInput = new Scanner(System.in);
                System.out.println("Welcome to the Student Housing Booking Application!");

                // Login Process
                System.out.print("Please enter your email to log in: ");
                String email = userInput.nextLine();

                user currentUser = users.findByEmail(email);
                if (currentUser == null) {
                        System.out.println("No user found with that email. Please register first.");
                        userInput.close();
                        return;
                } else {
                        System.out.println("Please enter your password: ");
                        String password = userInput.nextLine();
                        if (currentUser.authenticate(password)) {
                                System.out.println("Login successful! Welcome, " + currentUser.getUsername() + ".");

                                // Student Menu and options
                                if (currentUser.getRole() == userRole.Student) {

                                        boolean studentSession = true;
                                        while (studentSession) {
                                                System.out.println("====== Student Menu ======");
                                                System.out.println("Please select an optionL");
                                                System.out.println("1. Search for Rooms");
                                                System.out.println("2. Create Booking Request");
                                                System.out.println("3. Rate a Room");
                                                System.out.println("4. Logout");
                                                System.out.println("==========================");
                                                int choice = Integer.parseInt(userInput.nextLine());

                                                // Allow students to search for rooms
                                                if (choice == 1) {
                                                        System.out.print("Enter location: ");
                                                        String location = userInput.nextLine();
                                                        System.out.print("Enter the start (e.g., 2024-07-10): ");
                                                        LocalDate startDate = LocalDate.parse(userInput.nextLine());
                                                        System.out.print("Enter the end (e.g., 2024-07-01: ");
                                                        LocalDate endDate = LocalDate.parse(userInput.nextLine());
                                                        System.out.print("Enter maximum occupancy: ");
                                                        int maxOccupancy = Integer.parseInt(userInput.nextLine());

                                                        ArrayList<room> foundRooms = (ArrayList<room>) ((model.user.student) currentUser)
                                                                        .SearchRoom(rooms, requests, location,
                                                                                        startDate,
                                                                                        endDate, maxOccupancy);
                                                        System.out.println("Found Rooms:");
                                                        for (room r : foundRooms) {
                                                                System.out.println(r);
                                                        }

                                                        // Allow students to create booking requests
                                                } else if (choice == 2) {
                                                        System.out.print("Enter Room ID to book: ");
                                                        int roomId = Integer.parseInt(userInput.nextLine());
                                                        System.out.print(
                                                                        "Enter date range (e.g., 2024-07-01 to 2024-07-10): ");
                                                        String dateRange = userInput.nextLine();

                                                        ((model.user.student) currentUser).CreateBookingRequest(roomId,
                                                                        dateRange);
                                                        System.out.println("Booking request created successfully.");

                                                        // Allow students to rate rooms
                                                } else if (choice == 3) {
                                                        System.out.print("Enter Room ID to rate: ");
                                                        int roomId = Integer.parseInt(userInput.nextLine());
                                                        System.out.print("Enter rating (1-5): ");
                                                        int rating = Integer.parseInt(userInput.nextLine());
                                                        System.out.print("Enter review: ");
                                                        String review = userInput.nextLine();

                                                        ((model.user.student) currentUser).rateRoom(roomId, rating,
                                                                        review);
                                                        System.out.println("Thank you for your feedback!");

                                                        // Logout option for students
                                                } else if (choice == 4) {
                                                        System.out.println("Logging out. Goodbye!");
                                                        studentSession = false;
                                                } else {
                                                        System.out.println("Invalid input");
                                                }
                                        }

                                        // Owner Menu and options
                                } else if (currentUser.getRole() == userRole.Owner) {

                                        boolean ownerSession = true;
                                        while (ownerSession) {
                                                System.out.println("========= Owner Menu =========");
                                                System.out.println("Please select an option:");
                                                System.out.println("1. View Booking Requests");
                                                System.out.println("2. Approve/Reject Booking Request");
                                                System.out.println("3. View Rooms");
                                                System.out.println("4. Logout");
                                                System.out.println("==============================");
                                                int choice = Integer.parseInt(userInput.nextLine());

                                                // Allow owners to view booking requests
                                                if (choice == 1) {
                                                        List<bookingRequest> ownerRequests = ((owner) currentUser)
                                                                        .viewBookingRequests(requests,
                                                                                        rooms);
                                                        for (bookingRequest br : ownerRequests) {
                                                                System.out.println(br);
                                                        }

                                                        // Allow owners to approve/reject booking requests
                                                } else if (choice == 2) {
                                                        System.out.print("Enter Booking Request ID to process: ");
                                                        int requestId = Integer.parseInt(userInput.nextLine());
                                                        System.out.print("Enter 'approve' or 'reject': ");
                                                        String decision = userInput.nextLine();

                                                        if (decision.equals("approve")) {
                                                                requests.approveRequests(requestId);
                                                        } else if (decision.equals("reject")) {
                                                                requests.rejectRequests(requestId);
                                                        } else {
                                                                System.out.println("Request ID not found");
                                                        }
                                                        // Allow owners to view rooms
                                                } else if (choice == 3) {
                                                        // Logout option for owners
                                                } else if (choice == 4) {
                                                        System.out.println("Logging out. Goodbye!");
                                                        ownerSession = false;
                                                } else {
                                                        System.out.println("Invalid input");
                                                }
                                        }

                                        // Admin Menu and operations
                                } else if (currentUser.getRole() == userRole.Administrator) {

                                        boolean adminSession = true;
                                        while (adminSession) {
                                                System.out.println("========= Owner Menu =========");
                                                System.out.println("Please select an option:");
                                                System.out.println("1. Show all users");
                                                System.out.println("2. Show all listings");
                                                System.out.println("3. Create a new user");
                                                System.out.println("4. Deactivate a user");
                                                System.out.println("5. Remove a listing");
                                                System.out.println("6. Generate a recent report");
                                                System.out.println("7. Logout");
                                                System.out.println("==============================");
                                                int choice = Integer.parseInt(userInput.nextLine());

                                                if (choice == 1) {
                                                        System.out.println(users.findAll());
                                                } else if (choice == 2) {
                                                        System.out.println(rooms.findAll());
                                                } else if (choice == 3) {
                                                        System.out.println("Please enter the name of the user: ");
                                                        String name = userInput.nextLine();
                                                        System.out.println("Please enter an email for the account: ");
                                                        String userEmail = userInput.nextLine();
                                                        System.out.print("Please enter the password for the account: ");
                                                        String pass = userInput.nextLine();
                                                        System.out.println(
                                                                        "Please select a role for the user: (eg., student or owner)");
                                                        String role = userInput.nextLine();

                                                        if (!role.equalsIgnoreCase("student")
                                                                        && (!role.equalsIgnoreCase("owner"))) {
                                                                System.out.println("Invalid role selected");
                                                        } else {
                                                                user newUser;
                                                                if (role.equalsIgnoreCase("student")) {
                                                                        System.out.println(
                                                                                        "What institution do they study at?");
                                                                        String uni = userInput.nextLine();
                                                                        newUser = new student(users.nextId(),
                                                                                        name,
                                                                                        userEmail, pass,
                                                                                        userRole.Student, true,
                                                                                        LocalDateTime.now(), uni);
                                                                        users.add(newUser);
                                                                } else if (role.equalsIgnoreCase("owner")) {
                                                                        System.out.println(
                                                                                        "Enter a business for payout details: ");
                                                                        String pay = userInput.nextLine();
                                                                        newUser = new owner(users.nextId(), name,
                                                                                        userEmail,
                                                                                        pass, userRole.Owner, true,
                                                                                        LocalDateTime.now(), pay,
                                                                                        new ArrayList<>());
                                                                        users.add(newUser);
                                                                }
                                                                System.out.println("New user Added");
                                                        }
                                                } else if (choice == 4) {
                                                        System.out.println(
                                                                        "Please input the ID of the user you wish to deactivate:");
                                                        int userId = Integer.parseInt(userInput.nextLine());
                                                        System.out.println(
                                                                        "To be sure you want to deactivate this user please enter your password: ");
                                                        String passAttempt = userInput.nextLine();
                                                        if (currentUser.authenticate(passAttempt)) {
                                                                users.deactivate(userId);
                                                        } else {
                                                                System.out.println("Incorrect password");
                                                        }

                                                } else if (choice == 5) {
                                                        System.out.println(
                                                                        "Please enter teh ID of the listing you would like to remove:");
                                                        int listingId = Integer.parseInt(userInput.nextLine());
                                                        rooms.remove(listingId);
                                                        System.out.println("Room Removed");
                                                } else if (choice == 6) {
                                                        System.out.println(
                                                                        "========== Generating a report for the system ==========");
                                                        System.out.println("All Current Users:");
                                                        System.out.println(users.findAll());

                                                        System.out.println("All Current Listings:");
                                                        System.out.println(rooms.findAll());

                                                        System.out.println("All Current Requests:");
                                                        System.out.println(requests.findAll());

                                                        System.out.println("========== End of report ==========");

                                                } else if (choice == 7) {
                                                        System.out.println("Logging out. Goodbye!");
                                                        adminSession = false;
                                                } else {
                                                        System.out.println("Invalid input");
                                                }
                                        }
                                } else {
                                        System.out.println("Authentication failed. Please check your password.");
                                        userInput.close();
                                        return;
                                }
                        }

                        userInput.close();

                }
        }
}
