package com.devvgaby.interfaces;

import java.sql.SQLException;
import java.util.List;

import com.devvgaby.models.User;

public interface UserRepository {
    void saveUser(User user) throws SQLException;  
    boolean updateUser(User user) throws SQLException;
    boolean deleteUser(int id) throws SQLException;
    List<User> findAllUsers() throws SQLException;
    User findUserById(int id) throws SQLException;
}
