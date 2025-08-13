package com.example.demo;

import com.example.demo.repositories.UserRepository;
import com.example.demo.entities.User;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        UserRepository repo = new UserRepository();
        List<User> users = repo.findAll();

        if (users.isEmpty()) {
            System.out.println("No users found in the database.");
        } else {
            for (User user : users) {
                System.out.println(user);
            }
        }
    }
}
