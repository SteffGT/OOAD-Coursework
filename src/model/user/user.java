package model.user;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

//Abstract User class
public abstract class user {
    private final int userId;
    private String username;
    private String email;
    private String hashedPassword;
    private userRole role;
    private boolean isActive;
    private final LocalDateTime createdAt;

    // User Contructor
    protected user(int userId, String username, String email, String hashedPassword,
            userRole role, boolean isActive, LocalDateTime createdAt) {

        this.userId = userId;
        this.username = Objects.requireNonNull(username);
        this.email = Objects.requireNonNull(email);
        this.hashedPassword = Objects.requireNonNull(hash(hashedPassword));
        this.role = Objects.requireNonNull(role);
        this.isActive = true;
        this.createdAt = java.time.LocalDateTime.now();
    }

    // Behaviours of the user
    public boolean authenticate(String rawPassword) {
        return isActive && hash(rawPassword).equals(this.hashedPassword);
    }

    public void deactivate() {
        this.isActive = false;
    }

    public void changeEmail(String newEmail) {
        this.email = Objects.requireNonNull(newEmail);
    }

    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        return "User: userId=" + userId +
                ", username=" + username +
                ", email=" + email +
                ", hashedPassword=" + hashedPassword +
                ", role=" + role +
                ", isActive=" + isActive +
                ", createdAt=" + createdAt.format(formatter);
    }

    // Getters
    public int getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public userRole getRole() {
        return role;
    }

    public boolean isActive() {
        return isActive;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    protected String hash(String input) {
        return Integer.toHexString(input.hashCode());
    }
}
