package model.repositories.inMemory;

import java.util.ArrayList;
import java.util.List;
import model.repositories.userRepository;
import model.user.user;

public class inMemoryUserRepository implements userRepository {

    private final List<user> users = new ArrayList<>();

    @Override
    public void add(user user) {
        users.add(user);
    }

    @Override
    public int nextId() {
        return users.size() + 1;
    }

    @Override
    public user findById(int id) {
        for (user u : users) {
            if (u.getUserId() == id) {
                return u;
            }
        }
        return null;
    }

    @Override
    public user findByEmail(String email) {
        for (user u : users) {
            if (u.getEmail().equals(email)) {
                return u;
            }
        }
        return null;
    }

    @Override
    public List<user> findAll() {
        return new ArrayList<>(users);
    }

    @Override
    public void deactivate(int id) {
        user user = findById(id);

        if (user == null) {
            System.out.println("User not found");
        } else {
            user.deactivate();
        }
    }
}