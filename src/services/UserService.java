package services;

import models.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class UserService {
    private Map<String, User> users = new HashMap<>();

    public boolean registerStudent(String username, String password, String fullName) {
        if (users.containsKey(username)) return false;
        users.put(username, new Student(username, password, fullName));
        return true;
    }

    public boolean registerInstructor(String username, String password, String fullName) {
        if (users.containsKey(username)) return false;
        users.put(username, new Instructor(username, password, fullName));
        return true;
    }

    public Optional<User> login(String username, String password) {
        User u = users.get(username);
        if (u != null && u.getPassword().equals(password)) return Optional.of(u);
        return Optional.empty();
    }

    public Optional<User> findByUsername(String username) {
        return Optional.ofNullable(users.get(username));
    }
}
