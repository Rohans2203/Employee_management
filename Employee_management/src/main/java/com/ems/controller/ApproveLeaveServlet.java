package com.ems.controller;

import com.ems.dao.LeaveDAO;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.ServletException;
import java.io.IOException;

@WebServlet("/manager/leave/approve")
public class ApproveLeaveServlet extends jakarta.servlet.http.HttpServlet {
    private LeaveDAO dao = new LeaveDAO();

    @Override
    protected void doPost(jakarta.servlet.http.HttpServletRequest req, jakarta.servlet.http.HttpServletResponse resp) throws ServletException, IOException {
        HttpSession s = req.getSession(false);
        if (s == null || s.getAttribute("userId") == null || !"manager".equals(s.getAttribute("role"))) {
            resp.sendError(403);
            return;
        }
        String leaveIdStr = req.getParameter("leaveId");
        if (leaveIdStr != null) {
            int leaveId = Integer.parseInt(leaveIdStr);
            dao.updateLeaveStatus(leaveId, "approved");
        }
        resp.sendRedirect(req.getContextPath() + "/manager/home");
    }
}
