package com.devvgaby.interfaces;

import java.sql.SQLException;
import java.util.List;

import com.devvgaby.models.Customer;

public interface CustomerRepository {
    boolean saveCustomer(Customer Customer) throws SQLException;
    boolean updateCustomer(Customer Customer) throws SQLException;
    boolean deleteCustomer(int id) throws SQLException;
    List<Customer> findAllCustomers() throws SQLException;
    Customer findCustomerById(int id) throws SQLException;
}
