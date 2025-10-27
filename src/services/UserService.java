package services;

import models.*;

public class UserService {
    private User[] users = new User[100];
    private int userCount = 0;

    public void register(String username, String password, String role) {
        if (findUserByUsername(username) != null) {
            System.out.println("Username already exists");
            return;
        }

        if (role.equals("student")) {
            users[userCount++] = new Student(username, password);
        } else if (role.equals("instructor")) {
            users[userCount++] = new Instructor(username, password);
        }
        System.out.println("User registered successfully");
    }

    public User login(String username, String password) {
        for (int i = 0; i < userCount; i++) {
            if (users[i].username.equals(username) && users[i].password.equals(password)) {
                return users[i];
            }
        }
        return null;
    }

    public User findUserByUsername(String username) {
        for (int i = 0; i < userCount; i++) {
            if (users[i].username.equals(username)) return users[i];
        }
        return null;
    }

    public User[] getAllUsers() {
        return users;
    }
}
