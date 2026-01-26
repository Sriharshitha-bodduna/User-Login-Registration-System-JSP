package com.codegnan.service;

import java.util.List;

import com.codegnan.model.User;

public interface UserService {

    String registerUser(User user);

    User login(String username, String password);

    List<User> getAllUsers();

    User getUserById(int id);

    String updateUser(User user);

    String deleteUser(int id);
}
