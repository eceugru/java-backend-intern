package com.ecenisaugu.demo.Repository;

import com.ecenisaugu.demo.Entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer,String> {
}
