package com.devvgaby.interfaces;

import java.sql.SQLException;
import java.util.List;

import com.devvgaby.models.Cart;

public interface CartRepository {
    void saveCart(Cart cart) throws SQLException;
    List<Cart> findAllCarts() throws SQLException;
    Cart findCartById(int id) throws SQLException;
    boolean updateCart(int id, Cart cart) throws SQLException;
    boolean deleteCart(int id) throws SQLException;
}

