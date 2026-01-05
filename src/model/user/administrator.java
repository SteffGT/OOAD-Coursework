package model.user;

public class administrator extends user {

    public administrator(int userId, String username, String email, String hashedPassword,
            userRole role, boolean isActive, java.time.LocalDateTime createdAt) {
        super(userId, username, email, hashedPassword, role, isActive, createdAt);
    }

    public void deactiveteUser(int userId) {
        // Implementation for deactivating a user
    }

    public void removeListing(int roomId) {
        // Implementation for removing a listing
    }

    public void generateReport(String reportType) {
        // Implementation for generating reports
    }
}
