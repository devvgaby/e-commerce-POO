package com.devvgaby.interfaces;

import java.sql.SQLException;
import java.util.List;

import com.devvgaby.models.Product;

public interface ProductRepository {
    void saveProduct(Product product) throws SQLException;
    boolean updateProduct(Product product) throws SQLException;
    boolean deleteProduct(int id) throws SQLException;
    List<Product> findAllProducts() throws SQLException;
    Product findProductById(int id) throws SQLException;
}
