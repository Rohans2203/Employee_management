package com.ems.dao;

import com.ems.model.User;
import com.ems.util.DBUtil;
import com.ems.exception.DatabaseException;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {

    public User authenticate(String email, String password) {
        String sql = "SELECT id, name, email, role, age, manager_id, avatar FROM users WHERE email = ? AND password = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    User u = new User();
                    u.setId(rs.getInt("id"));
                    u.setName(rs.getString("name"));
                    u.setEmail(rs.getString("email"));
                    u.setRole(rs.getString("role"));
                    int age = rs.getInt("age");
                    if (!rs.wasNull()) u.setAge(age);
                    int mid = rs.getInt("manager_id");
                    if (!rs.wasNull()) u.setManagerId(mid);
                    u.setAvatar(rs.getString("avatar"));
                    return u;
                }
            }
        } catch (Exception e) {
            throw new DatabaseException("Error authenticating user", e);
        }
        return null;
    }

    public User getUserById(int id) {
        String sql = "SELECT id, name, email, role, age, manager_id, avatar FROM users WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    User u = new User();
                    u.setId(rs.getInt("id"));
                    u.setName(rs.getString("name"));
                    u.setEmail(rs.getString("email"));
                    u.setRole(rs.getString("role"));
                    int age = rs.getInt("age");
                    if (!rs.wasNull()) u.setAge(age);
                    int mid = rs.getInt("manager_id");
                    if (!rs.wasNull()) u.setManagerId(mid);
                    u.setAvatar(rs.getString("avatar"));
                    return u;
                }
            }
        } catch (Exception e) {
            throw new DatabaseException("Error fetching user", e);
        }
        return null;
    }

    public boolean updateUser(User user) {
        String sql = "UPDATE users SET name = ?, email = ?, age = ?, manager_id = ?, avatar = ? WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            if (user.getAge() != null) ps.setInt(3, user.getAge()); else ps.setNull(3, Types.INTEGER);
            if (user.getManagerId() != null) ps.setInt(4, user.getManagerId()); else ps.setNull(4, Types.INTEGER);
            ps.setString(5, user.getAvatar());
            ps.setInt(6, user.getId());
            int updated = ps.executeUpdate();
            return updated > 0;
        } catch (Exception e) {
            throw new DatabaseException("Error updating user", e);
        }
    }

    public List<User> getEmployeesUnderManager(int managerId) {
        String sql = "SELECT id, name, email, role, age, manager_id, avatar FROM users WHERE manager_id = ?";
        List<User> list = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, managerId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    User u = new User();
                    u.setId(rs.getInt("id"));
                    u.setName(rs.getString("name"));
                    u.setEmail(rs.getString("email"));
                    u.setRole(rs.getString("role"));
                    int age = rs.getInt("age");
                    if (!rs.wasNull()) u.setAge(age);
                    int mid = rs.getInt("manager_id");
                    if (!rs.wasNull()) u.setManagerId(mid);
                    u.setAvatar(rs.getString("avatar"));
                    list.add(u);
                }
            }
            return list;
        } catch (Exception e) {
            throw new DatabaseException("Error fetching employees under manager", e);
        }
    }

    public List<User> getAllUsers() {
        String sql = "SELECT id, name, email, role, age, manager_id, avatar FROM users";
        List<User> list = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                User u = new User();
                u.setId(rs.getInt("id"));
                u.setName(rs.getString("name"));
                u.setEmail(rs.getString("email"));
                u.setRole(rs.getString("role"));
                int age = rs.getInt("age");
                if (!rs.wasNull()) u.setAge(age);
                int mid = rs.getInt("manager_id");
                if (!rs.wasNull()) u.setManagerId(mid);
                u.setAvatar(rs.getString("avatar"));
                list.add(u);
            }
            return list;
        } catch (Exception e) {
            throw new DatabaseException("Error fetching all users", e);
        }
    }
}
