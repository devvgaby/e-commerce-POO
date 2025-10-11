package com.devvgaby.interfaces;

import java.sql.SQLException;
import java.util.List;

import com.devvgaby.models.PaymentBankSlip;

public interface PaymentBankSlipRepository {
    void savePaymentBankSlip(PaymentBankSlip slip) throws SQLException;
    boolean updatePaymentBankSlip(PaymentBankSlip slip) throws SQLException;
    boolean deletePaymentBankSlip(int id) throws SQLException;
    List<PaymentBankSlip> findAllPaymentBankSlips() throws SQLException;
    PaymentBankSlip findPaymentBankSlipById(int id) throws SQLException;
}
