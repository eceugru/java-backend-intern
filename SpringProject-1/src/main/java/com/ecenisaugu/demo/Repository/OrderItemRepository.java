package com.ecenisaugu.demo.Repository;

import com.ecenisaugu.demo.Entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;


public interface OrderItemRepository extends JpaRepository<OrderItem,String> {
}
