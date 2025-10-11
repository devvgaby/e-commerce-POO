package com.devvgaby.models.abstracts;

public abstract class Payment {
    private Double value;
    private int id;

    public Double getValue() {
        return value;
    }

    public void setValue(Double value) {
        this.value = value;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public abstract void processPayment();
}
