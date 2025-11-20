package com.ems.controller;

import com.ems.dao.TimesheetDAO;
import com.ems.model.Timesheet;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.ServletException;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Duration;

@WebServlet("/employee/timesheet/add")
public class AddTimesheetServlet extends jakarta.servlet.http.HttpServlet {
    private TimesheetDAO dao = new TimesheetDAO();

    @Override
    protected void doGet(jakarta.servlet.http.HttpServletRequest req, jakarta.servlet.http.HttpServletResponse resp) throws ServletException, IOException {
        HttpSession s = req.getSession(false);
        if (s == null || s.getAttribute("userId") == null) {
            resp.sendRedirect(req.getContextPath() + "/index.jsp");
            return;
        }
        req.getRequestDispatcher("/employee/add-timesheet.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(jakarta.servlet.http.HttpServletRequest req, jakarta.servlet.http.HttpServletResponse resp) throws ServletException, IOException {
        HttpSession s = req.getSession(false);
        if (s == null || s.getAttribute("userId") == null) {
            resp.sendRedirect(req.getContextPath() + "/index.jsp");
            return;
        }
        int userId = (int) s.getAttribute("userId");
        String dateStr = req.getParameter("date");
        String startStr = req.getParameter("startTime");
        String endStr = req.getParameter("endTime");

        try {
            LocalDate date = LocalDate.parse(dateStr);
            LocalTime start = LocalTime.parse(startStr);
            LocalTime end = LocalTime.parse(endStr);
            double hours = Duration.between(start, end).toMinutes() / 60.0;
            if (hours < 0) hours = 0;
            Timesheet t = new Timesheet();
            t.setUserId(userId);
            t.setDate(date);
            t.setStartTime(start);
            t.setEndTime(end);
            t.setTotalHours(Math.round(hours * 100.0) / 100.0);
            t.setStatus("submitted");

            boolean ok = dao.addTimesheet(t);
            if (!ok) {
                req.setAttribute("error", "Failed to add timesheet.");
                req.getRequestDispatcher("/employee/add-timesheet.jsp").forward(req, resp);
                return;
            }
            resp.sendRedirect(req.getContextPath() + "/employee/timesheets");
        } catch (Exception e) {
            req.setAttribute("error", "Invalid date/time format.");
            req.getRequestDispatcher("/employee/add-timesheet.jsp").forward(req, resp);
        }
    }
}
