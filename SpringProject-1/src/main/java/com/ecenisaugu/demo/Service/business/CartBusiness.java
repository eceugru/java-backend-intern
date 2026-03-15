package com.ecenisaugu.demo.Service.business;

import com.ecenisaugu.demo.Entity.Cart;
import com.ecenisaugu.demo.Entity.Customer;
import com.ecenisaugu.demo.Entity.Product;
import com.ecenisaugu.demo.Repository.CartRepository;
import com.ecenisaugu.demo.Repository.CustomerRepository;
import com.ecenisaugu.demo.Repository.ProductRepository;
import com.ecenisaugu.demo.Service.abstracts.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CartBusiness implements CartService {

    private final CartRepository cartRepository;
    private final CustomerRepository customerRepository;

    @Override
    public Cart getCart(int customerId) {
        return cartRepository.getCartByCustomerId(customerId);
    }

    // Sepetin toplam fiyatını hesaplayan metot
    private void recalcCartTotal(Cart cart) {
        double total = cart.getProducts().stream()
                .mapToDouble(Product::getPrice)
                .sum();
        cart.setTotalPrice(total);
        System.out.println("Total price is " + total);
    }

    // Sepetin fiyatını hesaplar ve kaydeder
    @Override
    public void updateCart(Cart cart) {
        recalcCartTotal(cart);
        cartRepository.save(cart);
    }


    @Override
    public void emptyCart(int customerId) {
        // Customer ait cart bilgisi alınır
        Cart cart = cartRepository.getCartByCustomerId(customerId);

        Optional<Customer> customer = customerRepository.findById(String.valueOf(customerId));

        // cart içindeki products temizlenir
        cart.getProducts().clear();

        customer.get().setCart(cart);

        customerRepository.save(customer.get());
        updateCart(cart); // totalprice hesaplanır ve cart kaydedilir
    }

}
