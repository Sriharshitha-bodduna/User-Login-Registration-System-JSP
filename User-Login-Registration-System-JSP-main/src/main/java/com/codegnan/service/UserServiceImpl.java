package com.codegnan.service;

import java.util.List;

import com.codegnan.dao.UserDao;
import com.codegnan.dao.UserDaoImpl;
import com.codegnan.model.User;

public class UserServiceImpl implements UserService {

    private UserDao dao = new UserDaoImpl();

    @Override
    public String registerUser(User user) {
        return dao.save(user);
    }

    @Override
    public User login(String username, String password) {
        return dao.validateUser(username, password);
    }

    @Override
    public List<User> getAllUsers() {
        return dao.findAll();
    }

    @Override
    public User getUserById(int id) {
        return dao.findById(id);
    }

    @Override
    public String updateUser(User user) {
        return dao.update(user);
    }

    @Override
    public String deleteUser(int id) {
        return dao.deleteById(id);
    }
}
