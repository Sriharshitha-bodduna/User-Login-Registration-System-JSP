package com.codegnan.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.codegnan.factories.ConnectionFactory;
import com.codegnan.model.User;

public class UserDaoImpl implements UserDao {

    // REGISTER
    @Override
    public String save(User user) {
        String status = "failure";
        try {
            if (findByUsername(user.getUsername()) == null) {

                Connection con = ConnectionFactory.getConnection();
                PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO users(username,password,email) VALUES(?,?,?)");

                ps.setString(1, user.getUsername());
                ps.setString(2, user.getPassword());
                ps.setString(3, user.getEmail());

                int count = ps.executeUpdate();
                if (count == 1) status = "success";

                con.close();
            } else {
                status = "existed";
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }

    // FIND USERNAME
    @Override
    public User findByUsername(String username) {
        User user = null;
        try {
            Connection con = ConnectionFactory.getConnection();
            PreparedStatement ps =
                    con.prepareStatement("SELECT * FROM users WHERE username=?");
            ps.setString(1, username);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                user = new User(
                        rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("email")
                );
            }
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return user;
    }

    // LOGIN VALIDATION
    @Override
    public User validateUser(String username, String password) {
        User user = null;
        try {
            Connection con = ConnectionFactory.getConnection();
            PreparedStatement ps =
                    con.prepareStatement("SELECT * FROM users WHERE username=? AND password=?");
            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                user = new User(
                        rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("email")
                );
            }
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return user;
    }

    // LIST ALL
    @Override
    public List<User> findAll() {
        List<User> list = new ArrayList<>();
        try {
            Connection con = ConnectionFactory.getConnection();
            PreparedStatement ps =
                    con.prepareStatement("SELECT * FROM users");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new User(
                        rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("email")
                ));
            }
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // FIND BY ID
    @Override
    public User findById(int id) {
        User user = null;
        try {
            Connection con = ConnectionFactory.getConnection();
            PreparedStatement ps =
                    con.prepareStatement("SELECT * FROM users WHERE id=?");
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                user = new User(
                        rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("email")
                );
            }
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return user;
    }

    // UPDATE USER
    @Override
    public String update(User user) {
        String status = "failure";
        try {
            Connection con = ConnectionFactory.getConnection();
            PreparedStatement ps = con.prepareStatement(
                    "UPDATE users SET username=?, password=?, email=? WHERE id=?");

            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPassword());
            ps.setString(3, user.getEmail());
            ps.setInt(4, user.getId());

            int count = ps.executeUpdate();
            if (count == 1) status = "success";

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }

    // DELETE USER
    @Override
    public String deleteById(int id) {
        String status = "failure";
        try {
            Connection con = ConnectionFactory.getConnection();
            PreparedStatement ps =
                    con.prepareStatement("DELETE FROM users WHERE id=?");
            ps.setInt(1, id);

            int count = ps.executeUpdate();
            if (count == 1) status = "success";

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }
}
