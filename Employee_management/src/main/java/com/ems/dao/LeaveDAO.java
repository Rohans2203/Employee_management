package com.ems.dao;

import com.ems.model.Leave;
import com.ems.util.DBUtil;
import com.ems.exception.DatabaseException;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class LeaveDAO {

    public boolean requestLeave(Leave leave) {
        String sql = "INSERT INTO leaves (user_id, from_date, to_date, reason, status) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, leave.getUserId());
            ps.setDate(2, Date.valueOf(leave.getFromDate()));
            ps.setDate(3, Date.valueOf(leave.getToDate()));
            ps.setString(4, leave.getReason());
            ps.setString(5, leave.getStatus() == null ? "pending" : leave.getStatus());
            int r = ps.executeUpdate();
            return r > 0;
        } catch (Exception e) {
            throw new DatabaseException("Error requesting leave", e);
        }
    }

    public List<Leave> getLeavesByUser(int userId) {
        String sql = "SELECT id, user_id, from_date, to_date, reason, status FROM leaves WHERE user_id = ? ORDER BY from_date DESC";
        List<Leave> list = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Leave l = new Leave();
                    l.setId(rs.getInt("id"));
                    l.setUserId(rs.getInt("user_id"));
                    l.setFromDate(rs.getDate("from_date").toLocalDate());
                    l.setToDate(rs.getDate("to_date").toLocalDate());
                    l.setReason(rs.getString("reason"));
                    l.setStatus(rs.getString("status"));
                    list.add(l);
                }
            }
            return list;
        } catch (Exception e) {
            throw new DatabaseException("Error fetching leaves", e);
        }
    }

    public List<Leave> getPendingLeavesForManager(int managerId) {
        String sql = "SELECT l.id, l.user_id, l.from_date, l.to_date, l.reason, l.status " +
                "FROM leaves l JOIN users u ON l.user_id = u.id WHERE u.manager_id = ? AND l.status = 'pending' ORDER BY l.from_date ASC";
        List<Leave> list = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, managerId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Leave l = new Leave();
                    l.setId(rs.getInt("id"));
                    l.setUserId(rs.getInt("user_id"));
                    l.setFromDate(rs.getDate("from_date").toLocalDate());
                    l.setToDate(rs.getDate("to_date").toLocalDate());
                    l.setReason(rs.getString("reason"));
                    l.setStatus(rs.getString("status"));
                    list.add(l);
                }
            }
            return list;
        } catch (Exception e) {
            throw new DatabaseException("Error fetching pending leaves for manager", e);
        }
    }

    public boolean updateLeaveStatus(int leaveId, String status) {
        String sql = "UPDATE leaves SET status = ? WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, leaveId);
            int r = ps.executeUpdate();
            return r > 0;
        } catch (Exception e) {
            throw new DatabaseException("Error updating leave status", e);
        }
    }
}
