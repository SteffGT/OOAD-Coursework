package model.repositories;

import java.util.List;

import model.user.user;

public interface userRepository{
    void add(user user);
    user findById(int id);
    user findByEmail(String email);
    List<user> findAll();
    void remove(int id);
}
