package com.ecenisaugu.demo.Repository;

import com.ecenisaugu.demo.Entity.Cart;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CartRepository extends JpaRepository<Cart,String> {
    Cart getCartByCustomerId(int customerId);
    void deleteProductByCustomerId(int customerId);
}
