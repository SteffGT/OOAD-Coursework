package model.listing;

import java.util.HashSet;
import java.util.Set;

public class room {
    private int roomId;
    private int OwnerId;
    private String Title;
    private String Description;
    public String Address;
    public String City;
    public String Postcode;
    public double PricePerNight;
    private Set<feature> Feature;
    public int MaxOccupancy;
    public String Photo;
    public availabilityCalendar Availability;
    public double rating;

    public  room(int roomId, int OwnerId, String Title, String Description, String Address,
        String City, String Postcode, double PricePerNight, Set<feature> Features, int MaxOccupancy,
        String Photo, availabilityCalendar Availability, double rating){

        this.roomId = roomId;
        this.OwnerId = OwnerId;
        this.Title = Title;
        this.Description = Description;
        this.Address = Address;
        this.City = City;
        this.Postcode = Postcode;
        this.PricePerNight = PricePerNight;
        this.Feature = new HashSet<>(Features);
        this.MaxOccupancy = MaxOccupancy;
        this.Photo = Photo;
        this.Availability = Availability;
        this.rating = rating;
    }

    //Behaviours of the room
    public void isAvailable(){
        //To be implemented
    }

    public void reserve(){
        //To be implemented
    }

    public void addFeature(feature newFeature){
        this.Feature.add(newFeature);
    }

    private void updateRating(double newRating){
        this.rating = newRating;
    }
    
    public String toString() {
        return "Room{" +
                "roomId=" + roomId +
                ", OwnerId=" + OwnerId +
                ", Title='" + Title + '\'' +
                ", Description='" + Description + '\'' +
                ", Address='" + Address + '\'' +
                ", City='" + City + '\'' +
                ", Postcode='" + Postcode + '\'' +
                ", PricePerNight=" + PricePerNight +
                ", Feature=" + Feature +
                ", MaxOccupancy=" + MaxOccupancy +
                ", Photo='" + Photo + '\'' +
                ", Availability=" + Availability +
                ", rating=" + rating +
                '}';
    }

    //Getters
    public int getRoomId(){
        return this.roomId;
    }

    public int getOwnerId(){
        return this.OwnerId;
    }
    
    public String getTitle(){
        return this.Title;
    }
    
    public String getDescription(){
        return this.Description;
    }
    
    public String getAddress(){
        return this.Address;
    }
    
    public String getCity(){
        return this.City;
    }
    
    public String getPostcode(){
        return this.Postcode;
    }
    
    public double getPricePerNight(){
        return this.PricePerNight;
    }

    public Set<feature> getFeatures(){
        return new HashSet<>(Feature);
    }

    public int getMaxOccupancy(){
        return this.MaxOccupancy;
    }

    public String getPhoto(){
        return this.Photo;
    }
    
}
