package com.ecenisaugu.demo.Facade.Impl;

import com.ecenisaugu.demo.Entity.Cart;
import com.ecenisaugu.demo.Entity.Order;
import com.ecenisaugu.demo.Facade.OrderFacade;
import com.ecenisaugu.demo.Service.abstracts.CartService;
import com.ecenisaugu.demo.Service.abstracts.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderFacadeImpl implements OrderFacade {

    private final OrderService orderService;
    private final CartService cartService;


    @Override
    public void placeOrder(int customerId) {
        // Müşteriye ait sepet getirilir
        Cart cart = cartService.getCart(customerId);

        // Sepetteki ürünler için sipariş oluşturulur
        orderService.createOrderFromCart(cart);

        // Müşterinin sepeti temizlenir
        cartService.emptyCart(customerId);
    }

    @Override
    public Order getOrderForCode(int orderCode) {
        return orderService.getOrderForCode(orderCode);
    }

    @Override
    public List<Order> getAllOrdersForCustomer(int customerId) {
        return orderService.getAllOrdersForCustomer(customerId);
    }
}
