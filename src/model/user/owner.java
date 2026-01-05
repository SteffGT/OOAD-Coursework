package model.user;

import java.util.ArrayList;
import java.util.List;

public class owner extends user {

    private String PayoutDetails;
    private List<Integer> ownerListings = new ArrayList<>();
    
    public owner(int userId, String username, String email, String hashedPassword, 
        userRole role, boolean isActive, java.time.LocalDateTime createdAt,
        String PayoutDetails, List<Integer> ownerListings) {
        super(userId, username, email, hashedPassword, role, isActive, createdAt);
        
        this.PayoutDetails = PayoutDetails;
        this.ownerListings = ownerListings;
    }

    public void addRooms(int roomId){
        ownerListings.add(roomId);
    }

    public void editListing(int roomId, int weeklyPrice){
        //Implementation for editing a listing
    }

    public void respondToBooking(int bookingId, boolean accepted){
        //Implementation for responding to a booking request
    }

    @Override
    public String toString() {
        return "Owner{" +
                super.toString() +
                ", PayoutDetails='" + PayoutDetails + '\'' +
                ", ownerListings=" + ownerListings +
                '}';
    }

    //getters
    public List<Integer> getRoomIds(){
        return ownerListings;
    }

}
