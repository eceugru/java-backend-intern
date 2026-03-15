package com.ecenisaugu.demo.Facade;

import com.ecenisaugu.demo.Entity.Cart;

public interface CartFacade {
    void addProductToCart(int customerId,int productId);
    void removeProductFromCart(int customerId,int productId);
    Cart getCart(int customerId);
    void emptyCart(int customerId);
}
