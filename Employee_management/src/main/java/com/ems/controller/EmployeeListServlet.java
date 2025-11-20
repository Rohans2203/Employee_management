package com.ems.controller;

import com.ems.dao.UserDAO;
import com.ems.model.User;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.ServletException;
import java.io.IOException;
import java.util.List;

@WebServlet("/manager/employees")
public class EmployeeListServlet extends jakarta.servlet.http.HttpServlet {
    private UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(jakarta.servlet.http.HttpServletRequest req, jakarta.servlet.http.HttpServletResponse resp) throws ServletException, IOException {
        HttpSession s = req.getSession(false);
        if (s == null || s.getAttribute("userId") == null || !"manager".equals(s.getAttribute("role"))) {
            resp.sendRedirect(req.getContextPath() + "/index.jsp");
            return;
        }
        int managerId = (int) s.getAttribute("userId");
        List<User> employees = userDAO.getEmployeesUnderManager(managerId);
        req.setAttribute("employees", employees);
        req.getRequestDispatcher("/manager/employee-list.jsp").forward(req, resp);
    }
}
