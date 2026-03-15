package com.ecenisaugu.demo.Service.abstracts;

import com.ecenisaugu.demo.Entity.Cart;
import com.ecenisaugu.demo.Entity.Order;

import java.util.List;

public interface OrderService {
    void createOrderFromCart(Cart cart);
    Order getOrderForCode(int orderCode);
    List<Order> getAllOrdersForCustomer(int customerId);

}
