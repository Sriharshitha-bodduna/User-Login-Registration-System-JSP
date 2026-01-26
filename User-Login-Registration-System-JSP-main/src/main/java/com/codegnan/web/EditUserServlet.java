package com.codegnan.web;

import java.io.IOException;

import com.codegnan.model.User;
import com.codegnan.service.UserService;
import com.codegnan.service.UserServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/edit-user")
public class EditUserServlet extends HttpServlet {

    private UserService service = new UserServiceImpl();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int id = Integer.parseInt(req.getParameter("id"));
        req.setAttribute("user", service.getUserById(id));
        req.getRequestDispatcher("edit-user.jsp").forward(req, resp);
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        User user = new User(
                Integer.parseInt(req.getParameter("id")),
                req.getParameter("username"),
                req.getParameter("password"),
                req.getParameter("email")
        );

        service.updateUser(user);
        resp.sendRedirect("users");
    }
}
