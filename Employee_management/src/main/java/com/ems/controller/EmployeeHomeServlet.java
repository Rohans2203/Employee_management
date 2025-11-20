package com.ems.controller;

import com.ems.dao.TimesheetDAO;
import com.ems.dao.LeaveDAO;
import com.ems.dao.UserDAO;
import com.ems.model.Timesheet;
import com.ems.model.Leave;
import com.ems.model.User;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.ServletException;
import java.io.IOException;
import java.util.List;

@WebServlet("/employee/home")
public class EmployeeHomeServlet extends jakarta.servlet.http.HttpServlet {
    private TimesheetDAO timesheetDAO = new TimesheetDAO();
    private LeaveDAO leaveDAO = new LeaveDAO();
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
        List<Timesheet> recentTimesheets = timesheetDAO.getTimesheetsByUser(userId);
        List<Leave> leaves = leaveDAO.getLeavesByUser(userId);

        req.setAttribute("user", user);
        req.setAttribute("timesheets", recentTimesheets);
        req.setAttribute("leaves", leaves);

        req.getRequestDispatcher("/employee/home.jsp").forward(req, resp);
    }
}
