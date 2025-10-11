package com.devvgaby.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.devvgaby.models.PaymentCard;

public class PaymentCardDAO {

    private final Connection conn;

    public PaymentCardDAO(Connection conn) {
        this.conn = conn;
    }

    public void savePaymentCard(PaymentCard card) throws SQLException {
        String sql = "INSERT INTO payment_card (value) VALUES (?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setDouble(1, card.getValue());
            stmt.executeUpdate();
        }
    }

    public List<PaymentCard> findAllPaymentCards() throws SQLException {
        List<PaymentCard> cards = new ArrayList<>();
        String sql = "SELECT * FROM payment_card";
        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                cards.add(new PaymentCard(rs.getInt("id"), rs.getDouble("value")));
            }
        }
        return cards;
    }

    public PaymentCard findPaymentCardById(int id) throws SQLException {
        String sql = "SELECT * FROM payment_card WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new PaymentCard(rs.getInt("id"), rs.getDouble("value"));
                }
            }
        }
        return null;
    }

    public boolean updatePaymentCard(PaymentCard card) throws SQLException {
        String sql = "UPDATE payment_card SET value = ? WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setDouble(1, card.getValue());
            stmt.setInt(2, card.getId());
            return stmt.executeUpdate() > 0;
        }
    }

    public boolean deletePaymentCard(int id) throws SQLException {
        String sql = "DELETE FROM payment_card WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        }
    }
}
