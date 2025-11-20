package com.ems.dao;

import com.ems.model.Timesheet;
import com.ems.util.DBUtil;
import com.ems.exception.DatabaseException;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class TimesheetDAO {

    public boolean addTimesheet(Timesheet t) {
        String sql = "INSERT INTO timesheets (user_id, date, start_time, end_time, total_hours, status) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, t.getUserId());
            ps.setDate(2, Date.valueOf(t.getDate()));
            ps.setTime(3, Time.valueOf(t.getStartTime()));
            ps.setTime(4, Time.valueOf(t.getEndTime()));
            ps.setDouble(5, t.getTotalHours());
            ps.setString(6, t.getStatus() == null ? "submitted" : t.getStatus());
            int r = ps.executeUpdate();
            return r > 0;
        } catch (Exception e) {
            throw new DatabaseException("Error adding timesheet", e);
        }
    }

    public List<Timesheet> getTimesheetsByUser(int userId) {
        String sql = "SELECT id, user_id, date, start_time, end_time, total_hours, status FROM timesheets WHERE user_id = ? ORDER BY date DESC";
        List<Timesheet> list = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Timesheet t = new Timesheet();
                    t.setId(rs.getInt("id"));
                    t.setUserId(rs.getInt("user_id"));
                    t.setDate(rs.getDate("date").toLocalDate());
                    t.setStartTime(rs.getTime("start_time").toLocalTime());
                    t.setEndTime(rs.getTime("end_time").toLocalTime());
                    t.setTotalHours(rs.getDouble("total_hours"));
                    t.setStatus(rs.getString("status"));
                    list.add(t);
                }
            }
            return list;
        } catch (Exception e) {
            throw new DatabaseException("Error fetching timesheets", e);
        }
    }

    public List<Timesheet> getAllTimesheetsForManager(int managerId) {
        String sql = "SELECT t.id, t.user_id, t.date, t.start_time, t.end_time, t.total_hours, t.status " +
                "FROM timesheets t JOIN users u ON t.user_id = u.id WHERE u.manager_id = ? ORDER BY t.date DESC";
        List<Timesheet> list = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, managerId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Timesheet t = new Timesheet();
                    t.setId(rs.getInt("id"));
                    t.setUserId(rs.getInt("user_id"));
                    t.setDate(rs.getDate("date").toLocalDate());
                    t.setStartTime(rs.getTime("start_time").toLocalTime());
                    t.setEndTime(rs.getTime("end_time").toLocalTime());
                    t.setTotalHours(rs.getDouble("total_hours"));
                    t.setStatus(rs.getString("status"));
                    list.add(t);
                }
            }
            return list;
        } catch (Exception e) {
            throw new DatabaseException("Error fetching manager timesheets", e);
        }
    }

    public boolean updateTimesheetStatus(int timesheetId, String status) {
        String sql = "UPDATE timesheets SET status = ? WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, timesheetId);
            int r = ps.executeUpdate();
            return r > 0;
        } catch (Exception e) {
            throw new DatabaseException("Error updating timesheet status", e);
        }
    }
}
