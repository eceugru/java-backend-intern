package com.ecenisaugu.demo.Repository;

import com.ecenisaugu.demo.Entity.Customer;
import com.ecenisaugu.demo.Entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order,String> {
    Order findByCode(int code);

    List<Order> findAllByCustomer_Id(int customerİd);

    List<Order> findAllByCustomer(Customer customer);
}
