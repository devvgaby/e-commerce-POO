package com.devvgaby.repositories;

import java.sql.SQLException;
import java.util.List;

import com.devvgaby.dao.CustomerDAO;
import com.devvgaby.interfaces.CustomerRepository;
import com.devvgaby.models.Customer;

public class CustomerRepositoryImpl implements CustomerRepository {

    private CustomerDAO customerDAO;

    public CustomerRepositoryImpl(CustomerDAO customerDAO) {
        this.customerDAO = customerDAO;
    }

    @Override
    public boolean saveCustomer(Customer customer) {
        try {
            return customerDAO.saveCustomer(customer);
        } catch (Exception e) {
            throw new RuntimeException("Error saving customer", e);
        }
    }

    @Override
    public boolean updateCustomer(Customer customer) {
        try {
            return customerDAO.updateCustomer(customer);
        } catch (SQLException e) {
            throw new RuntimeException("Error updating customer", e);
        }
    }

    @Override
    public boolean deleteCustomer(int id) {
        try {
            return customerDAO.deleteCustomer(id);
        } catch (SQLException e) {
            throw new RuntimeException("Error deleting customer", e);
        }
    }

    @Override
    public Customer findCustomerById(int id) {
        try {
            return customerDAO.findCustomerById(id);
        } catch (SQLException e) {
            throw new RuntimeException("Error finding customer", e);
        }
    }

    @Override
    public List<Customer> findAllCustomers() {
        try {
            return customerDAO.findAllCustomers();
        } catch (SQLException e) {
            throw new RuntimeException("Error finding all customers", e);
        }
    }
}
