package com.ecenisaugu.demo.Facade;

import com.ecenisaugu.demo.Entity.Cart;
import com.ecenisaugu.demo.Entity.Order;

import java.util.List;

public interface OrderFacade {
    void placeOrder(int customerId);
    Order getOrderForCode(int orderCode);
    List<Order> getAllOrdersForCustomer(int customerId);
}
