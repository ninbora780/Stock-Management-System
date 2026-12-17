package org.istad.stockms.repository;

import org.istad.stockms.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CustomerRepository extends JpaRepository<Customer , UUID> {
}
