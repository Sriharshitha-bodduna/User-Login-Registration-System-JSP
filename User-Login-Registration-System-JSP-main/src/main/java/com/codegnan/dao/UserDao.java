package com.codegnan.dao;

import java.util.List;

import com.codegnan.model.User;

public interface UserDao {

    String save(User user);

    User findByUsername(String username);

    User validateUser(String username, String password);

    List<User> findAll();

    User findById(int id);

    String update(User user);

    String deleteById(int id);
}
