// ============================================================
// CustomerService: business logic backed by CustomerDao
// ============================================================
package com.teaching.service;

import java.util.List;

import com.teaching.dao.CustomerDao;
import com.teaching.model.Customer;

public class CustomerService {

    private CustomerDao dao;

    public CustomerService(CustomerDao dao) {
        this.dao = dao;
    }

    public Customer createCustomer(Customer customer) {
        return dao.create(customer);
    }

    public List<Customer> getAllCustomers() {
        return dao.readAll();
    }

    public Customer updateCustomer(Customer customer) {
        return dao.update(customer);
    }

    public boolean deleteCustomer(Long id) {
        return dao.delete(id) > 0;
    }
}
