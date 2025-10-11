package com.devvgaby.repositories;

import java.sql.SQLException;
import java.util.List;

import com.devvgaby.dao.PaymentCardDAO;
import com.devvgaby.interfaces.PaymentCardRepository;
import com.devvgaby.models.PaymentCard;

public class PaymentCardRepositoryImpl implements PaymentCardRepository {

    private PaymentCardDAO paymentCardDAO;

    public PaymentCardRepositoryImpl(PaymentCardDAO paymentCardDAO) {
        this.paymentCardDAO = paymentCardDAO;
    }

    @Override
    public void savePaymentCard(PaymentCard card) {
        try {
        paymentCardDAO.savePaymentCard(card);
        } catch (SQLException e) {
            throw new RuntimeException("Error saving payment card", e);
        }
    }

    @Override
    public boolean updatePaymentCard(PaymentCard card) {
        try {
            return paymentCardDAO.updatePaymentCard(card);
        } catch (SQLException e) {
            throw new RuntimeException("Error updating payment card", e);
        }
    }

    @Override
    public boolean deletePaymentCard(int id) {
        try {
            return paymentCardDAO.deletePaymentCard(id);
        } catch (SQLException e) {
            throw new RuntimeException("Error deleting payment card", e);
        }
    }

    @Override
    public PaymentCard findPaymentCardById(int id) {
        try {
            return paymentCardDAO.findPaymentCardById(id);
        } catch (SQLException e) {
            throw new RuntimeException("Error finding payment card", e);
        }
    }

    @Override
    public List<PaymentCard> findAllPaymentCards() {
        try {
            return paymentCardDAO.findAllPaymentCards();
        } catch (SQLException e) {
            throw new RuntimeException("Error finding all payment cards", e);
        }
    }
}
