package com.devvgaby.models;

import com.devvgaby.App;

public class Admin extends User {

    public Admin(int id, String name, String email) {
        super(id, name, email);
    }

    public boolean addProduct(Product newProduct) { 
        if (newProduct == null) 
            return false;
        
        App.dbProducts.add(newProduct);
        return true;
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
