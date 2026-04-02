// ============================================================
// CustomerDao: interface for CRUD operations
// ============================================================
package com.teaching.dao;

import java.util.List;

import com.teaching.model.Customer;

public interface CustomerDao {

    Customer create(Customer customer);

    List<Customer> readAll();

    Customer update(Customer customer);

    int delete(Long id);
}
