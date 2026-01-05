package model;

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

                        } else {
                                System.out.println("Authentication failed. Please check your password.");
                                userInput.close();
                                return;
                        }
                }

                userInput.close();

        }
}
