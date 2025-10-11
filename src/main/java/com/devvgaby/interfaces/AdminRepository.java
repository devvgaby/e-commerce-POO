package com.devvgaby.interfaces;

import java.sql.SQLException;
import java.util.List;

import com.devvgaby.models.Admin;

public interface AdminRepository {
    boolean saveAdmin(Admin Admin) throws SQLException;
    boolean updateAdmin(Admin Admin) throws SQLException;
    boolean deleteAdmin(int id) throws SQLException;
    List<Admin> findAllAdmins() throws SQLException;
    Admin findAdminById(int id) throws SQLException;
}
