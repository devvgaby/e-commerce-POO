package com.devvgaby.models;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class Cart {
    private ArrayList<Product> products;
    private Double total;
    private String description;
    private LocalDateTime createdIn;
    private LocalDateTime finishedIn;

    public Cart(Double total, String description, LocalDateTime createdIn, LocalDateTime finishedIn) {
        this.products = new ArrayList<>();
        this.total = total;
        this.description = description;
        this.createdIn = createdIn;
        this.finishedIn = finishedIn;
    }
    

    public Cart(LocalDateTime createdIn) {
        this.products = new ArrayList<>();
        this.total = 0.0;
        this.description = "PEDING";
    }

    public Cart() {
    }

    public ArrayList<Product> getProducts(){
        return this.products;
    }

    @Override
    public String toString() {
        return this.products + "\n" 
        + this.total + "\n" 
        + this.description + "\n"
        + this.createdIn + "\n"
        + this.finishedIn;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getCreatedIn() {
        return createdIn;
    }

    public void setCreatedIn(LocalDateTime createdIn) {
        this.createdIn = createdIn;
    }

    public LocalDateTime getFinishedIn() {
        return finishedIn;
    }

    public void setFinishedIn(LocalDateTime finishedIn) {
        this.finishedIn = finishedIn;
    }
}
