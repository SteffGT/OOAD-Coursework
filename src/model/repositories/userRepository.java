package model.repositories;

import java.util.List;
import model.user.user;

public interface userRepository {
    void add(user user);

    int nextId();

    user findById(int id);

    user findByEmail(String email);

    List<user> findAll();

    void deactivate(int id);
}
