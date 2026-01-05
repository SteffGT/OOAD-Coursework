package model.repositories;

import model.listing.*;


public interface roomRepository{
    void add(room bookingRequest);
    int nextId();
    room getRoomId(int id);
    room findByFeature(String feature);
    room findByOwner(room Owner);
    java.util.List<room> findAll();
    void remove(int bookingId);
}