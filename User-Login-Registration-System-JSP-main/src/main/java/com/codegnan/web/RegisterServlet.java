package com.codegnan.web;

import java.io.IOException;

import com.codegnan.model.User;
import com.codegnan.service.UserService;
import com.codegnan.service.UserServiceImpl;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private UserService service = new UserServiceImpl();

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        User user = new User(
                req.getParameter("username"),
                req.getParameter("password"),
                req.getParameter("email")
        );

        String status = service.registerUser(user);

        if ("success".equals(status)) {
            resp.sendRedirect("login.jsp");
        } else {
            resp.sendRedirect("register.jsp?error=true");
        }
    }
}
