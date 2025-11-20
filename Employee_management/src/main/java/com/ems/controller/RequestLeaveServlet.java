package com.ems.controller;

import com.ems.dao.LeaveDAO;
import com.ems.model.Leave;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.ServletException;
import java.io.IOException;
import java.time.LocalDate;

@WebServlet("/employee/leave/request")
public class RequestLeaveServlet extends jakarta.servlet.http.HttpServlet {
    private LeaveDAO dao = new LeaveDAO();

    @Override
    protected void doGet(jakarta.servlet.http.HttpServletRequest req, jakarta.servlet.http.HttpServletResponse resp) throws ServletException, IOException {
        HttpSession s = req.getSession(false);
        if (s == null || s.getAttribute("userId") == null) {
            resp.sendRedirect(req.getContextPath() + "/index.jsp");
            return;
        }
        req.getRequestDispatcher("/employee/request-leave.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(jakarta.servlet.http.HttpServletRequest req, jakarta.servlet.http.HttpServletResponse resp) throws ServletException, IOException {
        HttpSession s = req.getSession(false);
        if (s == null || s.getAttribute("userId") == null) {
            resp.sendRedirect(req.getContextPath() + "/index.jsp");
            return;
        }
        int userId = (int) s.getAttribute("userId");
        try {
            LocalDate from = LocalDate.parse(req.getParameter("fromDate"));
            LocalDate to = LocalDate.parse(req.getParameter("toDate"));
            String reason = req.getParameter("reason");

            Leave l = new Leave();
            l.setUserId(userId);
            l.setFromDate(from);
            l.setToDate(to);
            l.setReason(reason);
            l.setStatus("pending");
            boolean ok = dao.requestLeave(l);
            if (!ok) {
                req.setAttribute("error", "Failed to request leave.");
                req.getRequestDispatcher("/employee/request-leave.jsp").forward(req, resp);
                return;
            }
            resp.sendRedirect(req.getContextPath() + "/employee/leaves");
        } catch (Exception e) {
            req.setAttribute("error", "Invalid date format.");
            req.getRequestDispatcher("/employee/request-leave.jsp").forward(req, resp);
        }
    }
}
