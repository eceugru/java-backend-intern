package com.ecenisaugu.demo.Repository;

import com.ecenisaugu.demo.Entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,String> {
    Product findById(int id);
}
