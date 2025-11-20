package com.ems.controller;

import com.ems.dao.UserDAO;
import com.ems.dao.TimesheetDAO;
import com.ems.dao.LeaveDAO;
import com.ems.model.User;
import com.ems.model.Timesheet;
import com.ems.model.Leave;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.ServletException;
import java.io.IOException;
import java.util.List;

@WebServlet("/manager/employee/report")
public class EmployeeReportServlet extends jakarta.servlet.http.HttpServlet {
    private UserDAO userDAO = new UserDAO();
    private TimesheetDAO timesheetDAO = new TimesheetDAO();
    private LeaveDAO leaveDAO = new LeaveDAO();

    @Override
    protected void doGet(jakarta.servlet.http.HttpServletRequest req, jakarta.servlet.http.HttpServletResponse resp) throws ServletException, IOException {
        HttpSession s = req.getSession(false);
        if (s == null || s.getAttribute("userId") == null || !"manager".equals(s.getAttribute("role"))) {
            resp.sendRedirect(req.getContextPath() + "/index.jsp");
            return;
        }
        String userIdStr = req.getParameter("userId");
        if (userIdStr == null) {
            resp.sendRedirect(req.getContextPath() + "/manager/employees");
            return;
        }
        int userId = Integer.parseInt(userIdStr);
        User u = userDAO.getUserById(userId);
        List<Timesheet> timesheets = timesheetDAO.getTimesheetsByUser(userId);
        List<Leave> leaves = leaveDAO.getLeavesByUser(userId);

        req.setAttribute("employee", u);
        req.setAttribute("timesheets", timesheets);
        req.setAttribute("leaves", leaves);
        req.getRequestDispatcher("/manager/employee-report.jsp").forward(req, resp);
    }
}
