package com.ems.controller;

import com.ems.dao.LeaveDAO;
import com.ems.model.Leave;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.ServletException;
import java.io.IOException;
import java.util.List;

@WebServlet("/employee/leaves")
public class ViewLeaveServlet extends jakarta.servlet.http.HttpServlet {
    private LeaveDAO dao = new LeaveDAO();

    @Override
    protected void doGet(jakarta.servlet.http.HttpServletRequest req, jakarta.servlet.http.HttpServletResponse resp) throws ServletException, IOException {
        HttpSession s = req.getSession(false);
        if (s == null || s.getAttribute("userId") == null) {
            resp.sendRedirect(req.getContextPath() + "/index.jsp");
            return;
        }
        int userId = (int) s.getAttribute("userId");
        List<Leave> list = dao.getLeavesByUser(userId);
        req.setAttribute("leaves", list);
        req.getRequestDispatcher("/employee/view-leaves.jsp").forward(req, resp);
    }
}
