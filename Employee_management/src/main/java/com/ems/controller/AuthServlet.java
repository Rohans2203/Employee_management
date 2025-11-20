package com.ems.controller;

import com.ems.dao.UserDAO;
import com.ems.model.User;
import com.ems.util.ValidationUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/login")
public class AuthServlet extends HttpServlet {
    private UserDAO userDAO = new UserDAO();

    @Override
    protected void doPost(jakarta.servlet.http.HttpServletRequest req, jakarta.servlet.http.HttpServletResponse resp) throws ServletException, IOException {
        String email = req.getParameter("email");
        String password = req.getParameter("password");

        if (ValidationUtil.isNullOrEmpty(email) || ValidationUtil.isNullOrEmpty(password)) {
            req.setAttribute("error", "Email and password required.");
            req.getRequestDispatcher("index.jsp").forward(req, resp);
            return;
        }

        User u = userDAO.authenticate(email, password);
        if (u == null) {
            req.setAttribute("error", "Invalid credentials.");
            req.getRequestDispatcher("index.jsp").forward(req, resp);
            return;
        }

        HttpSession session = req.getSession(true);
        session.setAttribute("userId", u.getId());
        session.setAttribute("name", u.getName());
        session.setAttribute("role", u.getRole());
        session.setAttribute("managerId", u.getManagerId());

        if ("manager".equalsIgnoreCase(u.getRole())) {
            resp.sendRedirect(req.getContextPath() + "/manager/home");
        } else {
            resp.sendRedirect(req.getContextPath() + "/employee/home");
        }
    }

    @Override
    protected void doGet(jakarta.servlet.http.HttpServletRequest req, jakarta.servlet.http.HttpServletResponse resp) throws ServletException, IOException {
        resp.sendRedirect(req.getContextPath() + "/index.jsp");
    }
}
