package com.devvgaby.models;

public class Customer extends User {

    private Cart cart;

    public Customer(int id, String name, String email) {
        super(id,name, email);
    }

    public void setCart(Cart car) {
        this.cart = cart;
    }

    public boolean addProductCart(Product newProduct) {
        if (newProduct == null) 
            return false;
            
           return this.cart.getProducts().add(newProduct);
    }

    @Override
    public String toString() {
        return super.toString(); 
    }

}
