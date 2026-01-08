package com.bs.service;

import java.util.Collection;
import com.bs.entity.Customer;

public interface CustomerService {
    void addCustomer(Customer customer);
    Customer findCustomerById(int id);
    Collection<Customer> getAllCustomers();
}
