package com.ems.controller;

import com.ems.dao.UserDAO;
import com.ems.model.User;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.ServletException;
import java.io.IOException;

@WebServlet("/employee/profile")
public class ProfileServlet extends jakarta.servlet.http.HttpServlet {
    private UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(jakarta.servlet.http.HttpServletRequest req, jakarta.servlet.http.HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("userId") == null) {
            resp.sendRedirect(req.getContextPath() + "/index.jsp");
            return;
        }
        int userId = (int) session.getAttribute("userId");
        User user = userDAO.getUserById(userId);
        req.setAttribute("user", user);
        req.getRequestDispatcher("/employee/profile.jsp").forward(req, resp);
    }
}
