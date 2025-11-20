package com.ems.controller;

import com.ems.dao.TimesheetDAO;
import com.ems.dao.LeaveDAO;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.ServletException;
import java.io.IOException;
import java.util.List;
import com.ems.model.Timesheet;
import com.ems.model.Leave;

@WebServlet("/manager/home")
public class ManagerHomeServlet extends jakarta.servlet.http.HttpServlet {
    private TimesheetDAO timesheetDAO = new TimesheetDAO();
    private LeaveDAO leaveDAO = new LeaveDAO();

    @Override
    protected void doGet(jakarta.servlet.http.HttpServletRequest req, jakarta.servlet.http.HttpServletResponse resp) throws ServletException, IOException {
        HttpSession s = req.getSession(false);
        if (s == null || s.getAttribute("userId") == null || !"manager".equals(s.getAttribute("role"))) {
            resp.sendRedirect(req.getContextPath() + "/index.jsp");
            return;
        }
        int managerId = (int) s.getAttribute("userId");
        List<Timesheet> timesheets = timesheetDAO.getAllTimesheetsForManager(managerId);
        List<Leave> leaves = leaveDAO.getPendingLeavesForManager(managerId);
        req.setAttribute("timesheets", timesheets);
        req.setAttribute("leaves", leaves);
        req.getRequestDispatcher("/manager/home.jsp").forward(req, resp);
    }
}
