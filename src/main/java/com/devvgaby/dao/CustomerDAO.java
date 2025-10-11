package com.devvgaby.dao;

import com.devvgaby.models.Customer;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CustomerDAO extends UserDAO {

    public CustomerDAO(Connection conn) {
        super(conn);
    }

    public boolean saveCustomer(Customer customer) throws SQLException {
        super.saveUser(customer);
        String sql = "INSERT INTO customer (id, name, email) VALUES (?, ?, ?)";
        try (PreparedStatement stmt = super.conn.prepareStatement(sql)) {
            stmt.setInt(1, customer.getId());
            stmt.setString(2, customer.getName());
            stmt.setString(3, customer.getEmail());
            return stmt.executeUpdate() > 0;
        }
    }

    public List<Customer> findAllCustomers() throws SQLException {
        List<Customer> customers = new ArrayList<>();
        String sql = "SELECT * FROM customer";
        try (PreparedStatement stmt = super.conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                customers.add(new Customer(rs.getInt("id"), rs.getString("name"), rs.getString("email")));
            }
        }
        return customers;
    }

    public Customer findCustomerById(int id) throws SQLException {
        String sql = "SELECT * FROM customer WHERE id = ?";
        try (PreparedStatement stmt = super.conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Customer(rs.getInt("id"), rs.getString("name"), rs.getString("email"));
                }
            }
        }
        return null;
    }

    public boolean updateCustomer(Customer customer) throws SQLException {
        boolean userUpdated = super.updateUser(customer);
        if (!userUpdated) return false;
        String sql = "UPDATE customer SET name = ?, email = ? WHERE id = ?";
        try (PreparedStatement stmt = super.conn.prepareStatement(sql)) {
            stmt.setString(1, customer.getName());
            stmt.setString(2, customer.getEmail());
            stmt.setInt(3, customer.getId());
            return stmt.executeUpdate() > 0;
        }
    }

    public boolean deleteCustomer(int id) throws SQLException {
        String sql = "DELETE c, u FROM customer c JOIN user u ON c.id = u.id WHERE c.id = ?";
        try (PreparedStatement stmt = super.conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        }
    }
}
