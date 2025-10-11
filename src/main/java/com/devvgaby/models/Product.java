package com.devvgaby.models;

public class Product {

    private int id;
    private String name;
    private String title;
    private String singer;
    private Double price;
    private String category;

    public Product(int id, String name, String title, String singer, Double price, String category) {
        this.id = id;
        this.name = name;
        this.title = title;
        this.singer = singer;
        this.price = price;
        this.category = category;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getTitle() {
        return title;
    }

    public String getSinger() {
        return singer;
    }

    public Double getPrice() {
        return price;
    }

    public String getCategory() {
        return category;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setSinger(String singer) {
        this.singer = singer;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return name + " - " + title + " - " + singer + " - " + price + " - " + category;
    }

    
}
