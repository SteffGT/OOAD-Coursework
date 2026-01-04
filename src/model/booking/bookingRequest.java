package model.booking;

import java.time.LocalDate;
import model.user.student;

public class bookingRequest {
    private int bookingId;
    private student user;
    private int bookedRoom;
    public LocalDate startDate;
    public LocalDate endDate;
    public status bookingStatus;
    private LocalDate dateOfRequest;
    private LocalDate lastUpdated; 

    protected bookingRequest(int bookingId, student user, int bookedRoom, LocalDate startDate,
        LocalDate endDate, status bookingStatus, LocalDate dateOfRequest, LocalDate lastUpdated){

        this.bookingId = bookingId;
        this.user = user;
        this.bookedRoom = bookedRoom;
        this.startDate = startDate;
        this.endDate = endDate;
        this.bookingStatus = bookingStatus;
        this.dateOfRequest = dateOfRequest;
        this.lastUpdated = lastUpdated;
    }

    //Behaviours of the bookingRequest
    public void cancelRequest(){
        this.bookingStatus = status.CANCELLED;
    }

    public void acceptRequest(){
        this.bookingStatus = status.ACCEPTED;
    }

    public void rejectRequest(){
        this.bookingStatus = status.REJECTED;
    }

    public void requestExpired(){
        this.bookingStatus = status.REJECTED;
    }

    //Getters
    public int getBookingId() {
        return bookingId;
    }

    public student getUser() {
        return user;
    }

    public int getBookedRoom() {
        return bookedRoom;
    }

    public status getBookingStatus() {
        return bookingStatus;
    }

    public LocalDate getDateOfRequest() {
        return dateOfRequest;
    }

    public LocalDate getLastUpdated() {
        return lastUpdated;
    }
}
