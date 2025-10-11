package com.devvgaby.dao;

import com.devvgaby.models.Admin;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AdminDAO extends UserDAO {

    public AdminDAO(Connection conn) {
        super(conn);
    }

    public boolean saveAdmin(Admin admin) throws SQLException {
        super.saveUser(admin);
        String sql = "INSERT INTO admin (id, name, email) VALUES (?, ?, ?)";
        try (PreparedStatement stmt = super.conn.prepareStatement(sql)) {
            stmt.setInt(1, admin.getId());
            stmt.setString(2, admin.getName());
            stmt.setString(3, admin.getEmail());
            return stmt.executeUpdate() > 0;
        }
    }

    public List<Admin> findAllAdmins() throws SQLException {
        List<Admin> admins = new ArrayList<>();
        String sql = "SELECT * FROM admin";
        try (PreparedStatement stmt = super.conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                admins.add(new Admin(rs.getInt("id"), rs.getString("name"), rs.getString("email")));
            }
        }
        return admins;
    }

    public Admin findAdminById(int id) throws SQLException {
        String sql = "SELECT * FROM admin WHERE id = ?";
        try (PreparedStatement stmt = super.conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Admin(rs.getInt("id"), rs.getString("name"), rs.getString("email"));
                }
            }
        }
        return null;
    }

    public boolean updateAdmin(Admin admin) throws SQLException {
        boolean userUpdated = super.updateUser(admin);
        if (!userUpdated) return false;
        String sql = "UPDATE admin SET name = ?, email = ? WHERE id = ?";
        try (PreparedStatement stmt = super.conn.prepareStatement(sql)) {
            stmt.setString(1, admin.getName());
            stmt.setString(2, admin.getEmail());
            stmt.setInt(3, admin.getId());
            return stmt.executeUpdate() > 0;
        }
    }

    public boolean deleteAdmin(int id) throws SQLException {
        String sql = "DELETE a, u FROM admin a JOIN user u ON a.id = u.id WHERE a.id = ?";
        try (PreparedStatement stmt = super.conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        }
    }
}
