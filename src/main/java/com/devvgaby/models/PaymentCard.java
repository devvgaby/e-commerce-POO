package com.devvgaby.models;

import com.devvgaby.models.abstracts.Payment;

public class PaymentCard extends Payment {

    public PaymentCard(int id, double value) {
        this.setId(id);
        this.setValue(value);
    }

    @Override
    public void processPayment() {
        System.out.println("Pagando com cartão");
    }
}
