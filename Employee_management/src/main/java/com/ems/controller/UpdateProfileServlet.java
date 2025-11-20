package com.ems.controller;

import com.ems.dao.UserDAO;
import com.ems.model.User;
import com.ems.util.ValidationUtil;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.ServletException;
import java.io.IOException;

@WebServlet("/employee/profile/update")
public class UpdateProfileServlet extends jakarta.servlet.http.HttpServlet {
    private UserDAO userDAO = new UserDAO();

    @Override
    protected void doPost(jakarta.servlet.http.HttpServletRequest req, jakarta.servlet.http.HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("userId") == null) {
            resp.sendRedirect(req.getContextPath() + "/index.jsp");
            return;
        }
        int userId = (int) session.getAttribute("userId");

        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String ageStr = req.getParameter("age");
        String avatar = req.getParameter("avatar");

        if (ValidationUtil.isNullOrEmpty(name) || ValidationUtil.isNullOrEmpty(email)) {
            req.setAttribute("error", "Name and email required.");
            req.getRequestDispatcher("/employee/profile.jsp").forward(req, resp);
            return;
        }

        User u = new User();
        u.setId(userId);
        u.setName(name);
        u.setEmail(email);
        if (ageStr != null && !ageStr.trim().isEmpty()) {
            try {
                u.setAge(Integer.parseInt(ageStr));
            } catch (NumberFormatException ex) {
                u.setAge(null);
            }
        }
        u.setAvatar(avatar);

        boolean ok = userDAO.updateUser(u);
        if (!ok) {
            req.setAttribute("error", "Failed to update profile.");
            req.getRequestDispatcher("/employee/profile.jsp").forward(req, resp);
            return;
        }
        session.setAttribute("name", u.getName());
        resp.sendRedirect(req.getContextPath() + "/employee/profile");
    }
}
