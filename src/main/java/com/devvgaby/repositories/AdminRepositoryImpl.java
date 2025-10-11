package com.devvgaby.repositories;

import java.sql.SQLException;
import java.util.List;

import com.devvgaby.dao.AdminDAO;
import com.devvgaby.interfaces.AdminRepository;
import com.devvgaby.models.Admin;


public class AdminRepositoryImpl implements AdminRepository {
    private AdminDAO adminDAO;

    public AdminRepositoryImpl(AdminDAO adminDAO) {
        this.adminDAO = adminDAO;
    }

    @Override
    public boolean saveAdmin(Admin admin) {
        try {
            return adminDAO.saveAdmin(admin);
        } catch (Exception e) {
            throw new RuntimeException("Error saving admin", e);
        }
    }

    @Override
    public boolean updateAdmin(Admin admin) {
        try {
            return adminDAO.updateAdmin(admin);
        } catch (SQLException e) {
            throw new RuntimeException("Error updating admin", e);
        }
    }

    @Override
    public boolean deleteAdmin(int id) {
        try {
            return adminDAO.deleteAdmin(id);
        } catch (SQLException e) {
            throw new RuntimeException("Error deleting admin", e);
        }
    }

    @Override
    public Admin findAdminById(int id) {
        try {
            return adminDAO.findAdminById(id);
        } catch (SQLException e) {
            throw new RuntimeException("Error finding admin", e);
        }
    }

    @Override
    public List<Admin> findAllAdmins() {
        try {
            return adminDAO.findAllAdmins();
        } catch (SQLException e) {
            throw new RuntimeException("Error finding all admins", e);
        }
    }


}
