package com.devvgaby.repositories;

import java.sql.SQLException;
import java.util.List;

import com.devvgaby.dao.ProductDAO;
import com.devvgaby.interfaces.ProductRepository;
import com.devvgaby.models.Product;

public class ProductRepositoryImpl implements ProductRepository {

    private ProductDAO productDAO;
    
    public ProductRepositoryImpl(ProductDAO productDAO) {
        this.productDAO = productDAO;
    }

    @Override
    public void saveProduct(Product product) {
        try {
            productDAO.saveProduct(product);
        } catch (SQLException e) {
            throw new RuntimeException("Error saving product", e);
        }
    }

    @Override
    public boolean updateProduct(Product product) {
        try {
            return productDAO.updateProduct(product);
        } catch (SQLException e) {
            throw new RuntimeException("Error updating product", e);
        }
    }

    @Override
    public boolean deleteProduct(int id) {
        try {
            return productDAO.deleteProduct(id);
        } catch (SQLException e) {
            throw new RuntimeException("Error deleting product", e);
        }
    }

    @Override
    public Product findProductById(int id) {
        try {
            return productDAO.findProductById(id);
        } catch (SQLException e) {
            throw new RuntimeException("Error finding product", e);
        }
    }

    @Override
    public List<Product> findAllProducts() {
        try {
            return productDAO.findAllProducts();
        } catch (SQLException e) {
            throw new RuntimeException("Error finding all products", e);
        }
    }
}
