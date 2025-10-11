package com.devvgaby.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.devvgaby.models.PaymentBankSlip;

public class PaymentBankSlipDAO {

    private final Connection conn;

    public PaymentBankSlipDAO(Connection conn) {
        this.conn = conn;
    }

    public void savePaymentBankSlip(PaymentBankSlip slip) throws SQLException {
        String sql = "INSERT INTO payment_bank_slip (value) VALUES (?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setDouble(1, slip.getValue());
            stmt.executeUpdate();
        }
    }

    public List<PaymentBankSlip> findAllPaymentBankSlips() throws SQLException {
        List<PaymentBankSlip> slips = new ArrayList<>();
        String sql = "SELECT * FROM payment_bank_slip";
        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                slips.add(new PaymentBankSlip(rs.getInt("id"), rs.getDouble("value")));
            }
        }
        return slips;
    }

    public PaymentBankSlip findPaymentBankSlipById(int id) throws SQLException {
        String sql = "SELECT * FROM payment_bank_slip WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new PaymentBankSlip(rs.getInt("id"), rs.getDouble("value"));
                }
            }
        }
        return null;
    }

    public boolean updatePaymentBankSlip(PaymentBankSlip slip) throws SQLException {
        String sql = "UPDATE payment_bank_slip SET value = ? WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setDouble(1, slip.getValue());
            stmt.setInt(2, slip.getId());
            return stmt.executeUpdate() > 0;
        }
    }

    public boolean deletePaymentBankSlip(int id) throws SQLException {
        String sql = "DELETE FROM payment_bank_slip WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        }
    }
}
