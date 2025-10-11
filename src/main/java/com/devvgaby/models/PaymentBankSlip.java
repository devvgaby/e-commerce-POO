package com.devvgaby.models;

import com.devvgaby.models.abstracts.Payment;

public class PaymentBankSlip extends Payment {

     public PaymentBankSlip(int id, double value) {
        this.setId(id);
        this.setValue(value);
    }
    @Override
    public void processPayment() {
        System.out.println("Pagando com boleto");
    }
}
