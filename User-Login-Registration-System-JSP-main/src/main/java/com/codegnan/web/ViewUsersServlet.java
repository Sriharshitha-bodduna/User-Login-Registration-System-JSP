package com.codegnan.web;

import java.io.IOException;

import com.codegnan.service.UserService;
import com.codegnan.service.UserServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/users")
public class ViewUsersServlet extends HttpServlet {

    private UserService service = new UserServiceImpl();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setAttribute("users", service.getAllUsers());
        req.getRequestDispatcher("users.jsp").forward(req, resp);
    }
}
