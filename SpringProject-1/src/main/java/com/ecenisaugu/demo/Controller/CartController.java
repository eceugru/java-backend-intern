package com.ecenisaugu.demo.Controller;

import com.ecenisaugu.demo.Entity.Cart;
import com.ecenisaugu.demo.Facade.CartFacade;
import com.ecenisaugu.demo.Service.abstracts.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartFacade cartFacade;

    @GetMapping("/{customerId}/getCart")
    public Cart getCart(@PathVariable int customerId) {
        return cartFacade.getCart(customerId);
    }

    @DeleteMapping("/{customerId}/emptyCart")
    public String emptyCart(@PathVariable int customerId) {
        try {
            cartFacade.emptyCart(customerId);
            return "Cart empty successfully";
        }
        catch (Exception e) {
            return e.getMessage();
        }
    }

    @PostMapping("/{customerId}/addProductToCart/{productId}")
    public String addProductToCart(@PathVariable int customerId,@PathVariable int productId) {
        try {
            cartFacade.addProductToCart(customerId, productId);
            return "Product added to cart successfully";
        }
        catch (Exception e) {
            return e.getMessage();
        }
    }

    @PutMapping("/{customerId}/removeProductFromCart/{productId}")
    public String removeProductFromCart(@PathVariable int customerId,@PathVariable int productId) {
        try {
            cartFacade.removeProductFromCart(customerId, productId);
            return "Product removed from cart successfully";
        }
        catch (Exception e) {
            return e.getMessage();
        }
    }



}
