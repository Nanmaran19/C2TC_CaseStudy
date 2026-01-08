package com.bs.serviceimpl;

import java.util.*;
import com.bs.entity.Customer;
import com.bs.service.CustomerService;

public class CustomerServiceImpl implements CustomerService {

    private Map<Integer, Customer> customers = new HashMap<>();

    @Override
    public void addCustomer(Customer customer) {
        customers.put(customer.getCustomerID(), customer);
    }

    @Override
    public Customer findCustomerById(int id) {
        return customers.get(id);
    }

    @Override
    public Collection<Customer> getAllCustomers() {
        return customers.values();
    }
}
