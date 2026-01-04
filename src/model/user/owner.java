package model.user;

import java.util.List;
import model.listing.room;

public class owner extends user {

    private String PayoutDetails;
    public List<room> ownerListings;
    
    public owner(int userId, String username, String email, String hashedPassword, 
        userRole role, boolean isActive, java.time.LocalDateTime createdAt,
        String PayoutDetails, List<room> ownerListings) {
        
        super(userId, username, email, hashedPassword, role, isActive, createdAt);
        
        this.PayoutDetails = PayoutDetails;
        this.ownerListings = ownerListings;
    }

    public void editListing(int roomId, int weeklyPrice){
        //Implementation for editing a listing
    }

    public void respondToBooking(int bookingId, boolean accepted){
        //Implementation for responding to a booking request
    }
}
