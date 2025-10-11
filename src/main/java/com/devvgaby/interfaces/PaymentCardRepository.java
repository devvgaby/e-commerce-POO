package com.devvgaby.interfaces;

import java.sql.SQLException;
import java.util.List;

import com.devvgaby.models.PaymentCard;

public interface PaymentCardRepository {
    void savePaymentCard(PaymentCard card) throws SQLException;
    boolean updatePaymentCard(PaymentCard card) throws SQLException;
    boolean deletePaymentCard(int id) throws SQLException;
    List<PaymentCard> findAllPaymentCards() throws SQLException;
    PaymentCard findPaymentCardById(int id) throws SQLException;
}
