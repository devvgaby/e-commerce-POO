package com.devvgaby.dao;

import com.devvgaby.models.Cart;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CartDAO {

    protected final Connection conn;

    public CartDAO(Connection conn) {
        this.conn = conn;
    }

    public void saveCart(Cart cart) throws SQLException {
        String sql = "INSERT INTO cart (total, description, created_in, finished_in) VALUES (?, ?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setDouble(1, cart.getTotal());
            stmt.setString(2, cart.getDescription());
            stmt.setTimestamp(3, Timestamp.valueOf(cart.getCreatedIn()));
            stmt.setTimestamp(4, cart.getFinishedIn() != null ? Timestamp.valueOf(cart.getFinishedIn()) : null);
            stmt.executeUpdate();
        }
    }

    public List<Cart> findAllCarts() throws SQLException {
        List<Cart> carts = new ArrayList<>();
        String sql = "SELECT * FROM cart";
        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Cart cart = new Cart(
                    rs.getDouble("total"),
                    rs.getString("description"),
                    rs.getTimestamp("created_in").toLocalDateTime(),
                    rs.getTimestamp("finished_in") != null ? rs.getTimestamp("finished_in").toLocalDateTime() : null
                );
                carts.add(cart);
            }
        }
        return carts;
    }

    public Cart findCartById(int id) throws SQLException {
        String sql = "SELECT * FROM cart WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Cart(
                        rs.getDouble("total"),
                        rs.getString("description"),
                        rs.getTimestamp("created_in").toLocalDateTime(),
                        rs.getTimestamp("finished_in") != null ? rs.getTimestamp("finished_in").toLocalDateTime() : null
                    );
                }
            }
        }
        return null;
    }

    public boolean updateCart(int id, Cart cart) throws SQLException {
        String sql = "UPDATE cart SET total = ?, description = ?, created_in = ?, finished_in = ? WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setDouble(1, cart.getTotal());
            stmt.setString(2, cart.getDescription());
            stmt.setTimestamp(3, Timestamp.valueOf(cart.getCreatedIn()));
            stmt.setTimestamp(4, cart.getFinishedIn() != null ? Timestamp.valueOf(cart.getFinishedIn()) : null);
            stmt.setInt(5, id);
            return stmt.executeUpdate() > 0;
        }
    }

    public boolean deleteCart(int id) throws SQLException {
        String sql = "DELETE FROM cart WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        }
    }
}
