package com.devvgaby.repositories;

import java.sql.SQLException;
import java.util.List;

import com.devvgaby.dao.PaymentBankSlipDAO;
import com.devvgaby.interfaces.PaymentBankSlipRepository;
import com.devvgaby.models.PaymentBankSlip;

public class PaymentBankSlipRepositoryImpl implements PaymentBankSlipRepository {

    private PaymentBankSlipDAO paymentBankSlipDAO;

    public PaymentBankSlipRepositoryImpl(PaymentBankSlipDAO paymentBankSlipDAO) {
        this.paymentBankSlipDAO = paymentBankSlipDAO;
    }

    @Override
    public void savePaymentBankSlip(PaymentBankSlip slip) {
        try {
        paymentBankSlipDAO.savePaymentBankSlip(slip);
        } catch (SQLException e) {
            throw new RuntimeException("Error saving payment bank slip", e);
        }
    }

    @Override
    public boolean updatePaymentBankSlip(PaymentBankSlip slip) {
        try {
            return paymentBankSlipDAO.updatePaymentBankSlip(slip);
        } catch (SQLException e) {
            throw new RuntimeException("Error updating payment bank slip", e);
        }
    }

    @Override
    public boolean deletePaymentBankSlip(int id) {
        try {
            return paymentBankSlipDAO.deletePaymentBankSlip(id);
        } catch (SQLException e) {
            throw new RuntimeException("Error deleting payment bank slip", e);
        }
    }

    @Override
    public PaymentBankSlip findPaymentBankSlipById(int id) {
        try {
            return paymentBankSlipDAO.findPaymentBankSlipById(id);
        } catch (SQLException e) {
            throw new RuntimeException("Error finding payment bank slip", e);
        }
    }

    @Override
    public List<PaymentBankSlip> findAllPaymentBankSlips() {
        try {
            return paymentBankSlipDAO.findAllPaymentBankSlips();
        } catch (SQLException e) {
            throw new RuntimeException("Error finding all payment bank slips", e);
        }
    }
}
