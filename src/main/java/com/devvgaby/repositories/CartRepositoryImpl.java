package com.devvgaby.repositories;

import java.sql.SQLException;
import java.util.List;

import com.devvgaby.dao.CartDAO;
import com.devvgaby.interfaces.CartRepository;
import com.devvgaby.models.Cart;

public class CartRepositoryImpl implements CartRepository {

    private final CartDAO cartDAO;

    public CartRepositoryImpl(CartDAO cartDAO) {
        this.cartDAO = cartDAO;
    }

    @Override
    public void saveCart(Cart cart) throws SQLException {
        cartDAO.saveCart(cart);
    }

    @Override
    public List<Cart> findAllCarts() throws SQLException {
        return cartDAO.findAllCarts();
    }

    @Override
    public Cart findCartById(int id) throws SQLException {
        return cartDAO.findCartById(id);
    }

    @Override
    public boolean updateCart(int id, Cart cart) throws SQLException {
        return cartDAO.updateCart(id, cart);
    }

    @Override
    public boolean deleteCart(int id) throws SQLException {
        return cartDAO.deleteCart(id);
    }
}
