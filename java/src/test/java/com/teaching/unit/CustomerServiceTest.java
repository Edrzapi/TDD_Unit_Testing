// ============================================================
// CustomerServiceTest: Mockito with @Mock and @InjectMocks
// ============================================================
// Covers: @Mock, @InjectMocks, Mockito.when(), Mockito.verify()
// Pattern: GIVEN-WHEN-THEN comments, one verify per interaction
// ============================================================
package com.teaching.unit;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import com.teaching.dao.CustomerDao;
import com.teaching.model.Customer;
import com.teaching.service.CustomerService;

@ExtendWith(MockitoExtension.class)
public class CustomerServiceTest {

    @Mock
    private CustomerDao dao;

    @InjectMocks
    private CustomerService service;

    // ------------------------------------------------------------
    // Create
    // ------------------------------------------------------------

    @Test
    void testCreate() {
        // GIVEN
        final Customer newCustomer = new Customer("barry", "scott");
        final Customer saved = new Customer(1L, "barry", "scott");

        // WHEN
        Mockito.when(dao.create(newCustomer)).thenReturn(saved);

        // THEN
        assertThat(service.createCustomer(newCustomer)).isEqualTo(saved);

        Mockito.verify(dao, Mockito.times(1)).create(newCustomer);
    }

    // ------------------------------------------------------------
    // Read all
    // ------------------------------------------------------------

    @Test
    void testGetAllCustomers() {
        // GIVEN
        List<Customer> customers = new ArrayList<>();
        customers.add(new Customer(1L, "jordan", "harrison"));

        // WHEN
        Mockito.when(dao.readAll()).thenReturn(customers);

        // THEN
        assertThat(service.getAllCustomers()).isEqualTo(customers);

        Mockito.verify(dao, Mockito.times(1)).readAll();
    }

    // ------------------------------------------------------------
    // Update
    // ------------------------------------------------------------

    @Test
    void testUpdate() {
        // GIVEN
        final Customer updated = new Customer(1L, "chris", "perrins");

        // WHEN
        Mockito.when(dao.update(updated)).thenReturn(updated);

        // THEN
        assertThat(service.updateCustomer(updated)).isEqualTo(updated);

        Mockito.verify(dao, Mockito.times(1)).update(updated);
    }

    // ------------------------------------------------------------
    // Delete
    // ------------------------------------------------------------

    @Test
    void testDeleteSuccess() {
        // GIVEN
        final Long id = 1L;

        // WHEN
        when(dao.delete(id)).thenReturn(1);

        // THEN
        assertThat(service.deleteCustomer(id)).isTrue();

        verify(dao, times(1)).delete(id);
    }

    @Test
    void testDeleteNotFound() {
        // GIVEN
        final Long id = 999L;

        // WHEN
        when(dao.delete(id)).thenReturn(0);

        // THEN
        assertThat(service.deleteCustomer(id)).isFalse();

        verify(dao, times(1)).delete(id);
    }
}
