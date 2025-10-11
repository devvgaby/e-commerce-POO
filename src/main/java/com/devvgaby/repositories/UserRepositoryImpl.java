package com.devvgaby.repositories;

import java.sql.SQLException;
import java.util.List;

import com.devvgaby.dao.UserDAO;
import com.devvgaby.interfaces.UserRepository;
import com.devvgaby.models.User;

public class UserRepositoryImpl implements UserRepository {

    private UserDAO userDAO;

    public UserRepositoryImpl(UserDAO userDAO) {
        this.userDAO = userDAO;
    }

    @Override
    public void saveUser(User user) {
        try {
            userDAO.saveUser(user);
        } catch (SQLException e) {
            throw new RuntimeException("Error saving user", e);
        }
    }

    @Override
    public boolean updateUser(User user) {
        try {
            return userDAO.updateUser(user);
        } catch (SQLException e) {
            throw new RuntimeException("Error updating user", e);
        }
    }

    @Override
    public boolean deleteUser(int id) {
        try {
            return userDAO.deleteUser(id);
        } catch (SQLException e) {
            throw new RuntimeException("Error deleting user", e);
        }
    }

    @Override
    public User findUserById(int id) {
        try {
            return userDAO.findUserById(id);
        } catch (SQLException e) {
            throw new RuntimeException("Error finding user", e);
        }
    }

    @Override
    public List<User> findAllUsers() {
        try {
            return userDAO.findAllUsers();
        } catch (SQLException e) {
            throw new RuntimeException("Error finding all users", e);
        }
    }
}
