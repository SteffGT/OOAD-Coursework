package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.Scanner;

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

                                if (currentUser.getRole() == userRole.Student) {
                                        System.out.println("====== Student Menu ======");
                                        System.out.println("Please select an optionL");
                                        System.out.println("1. Search for Rooms");
                                        System.out.println("2. Create Booking Request");
                                        System.out.println("3. Rate a Room");
                                        System.out.println("4. Logout");
                                        int choice = Integer.parseInt(userInput.nextLine());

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
                                                                .SearchRoom(rooms, requests, location, startDate,
                                                                                endDate, maxOccupancy);
                                                System.out.println("Found Rooms:");
                                                for (room r : foundRooms) {
                                                        System.out.println(r);
                                                }

                                        } else if (choice == 2) {
                                                System.out.print("Enter Room ID to book: ");
                                                int roomId = Integer.parseInt(userInput.nextLine());
                                                System.out.print("Enter date range (e.g., 2024-07-01 to 2024-07-10): ");
                                                String dateRange = userInput.nextLine();

                                                ((model.user.student) currentUser).CreateBookingRequest(roomId,
                                                                dateRange);
                                                System.out.println("Booking request created successfully.");

                                        } else if (choice == 3) {
                                                System.out.print("Enter Room ID to rate: ");
                                                int roomId = Integer.parseInt(userInput.nextLine());
                                                System.out.print("Enter rating (1-5): ");
                                                int rating = Integer.parseInt(userInput.nextLine());
                                                System.out.print("Enter review: ");
                                                String review = userInput.nextLine();

                                                ((model.user.student) currentUser).rateRoom(roomId, rating, review);
                                                System.out.println("Thank you for your feedback!");

                                        } else {
                                                System.out.println("Logging out. Goodbye!");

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
