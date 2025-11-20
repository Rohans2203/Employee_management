package com.ems.controller;

import com.ems.dao.TimesheetDAO;
import com.ems.model.Timesheet;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.ServletException;

import java.io.IOException;
import java.util.List;

@WebServlet("/employee/timesheets")
public class ViewTimesheetsServlet extends jakarta.servlet.http.HttpServlet {
    private TimesheetDAO dao = new TimesheetDAO();

    @Override
    protected void doGet(jakarta.servlet.http.HttpServletRequest req, jakarta.servlet.http.HttpServletResponse resp) throws ServletException, IOException {
        HttpSession s = req.getSession(false);
        if (s == null || s.getAttribute("userId") == null) {
            resp.sendRedirect(req.getContextPath() + "/index.jsp");
            return;
        }
        int userId = (int) s.getAttribute("userId");
        List<Timesheet> list = dao.getTimesheetsByUser(userId);
        req.setAttribute("timesheets", list);
        req.getRequestDispatcher("/employee/view-timesheets.jsp").forward(req, resp);
    }
}
