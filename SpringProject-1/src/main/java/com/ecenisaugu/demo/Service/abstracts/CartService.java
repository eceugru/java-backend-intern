package com.ecenisaugu.demo.Service.abstracts;

import com.ecenisaugu.demo.Entity.Cart;

public interface CartService {
    Cart getCart(int customerId);
    void updateCart(Cart cart);
    void emptyCart(int customerId);

}
