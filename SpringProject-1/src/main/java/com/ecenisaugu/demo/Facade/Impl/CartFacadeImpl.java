package com.ecenisaugu.demo.Facade.Impl;

import com.ecenisaugu.demo.Entity.Cart;
import com.ecenisaugu.demo.Entity.Product;
import com.ecenisaugu.demo.Facade.CartFacade;
import com.ecenisaugu.demo.Service.abstracts.CartService;
import com.ecenisaugu.demo.Service.abstracts.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CartFacadeImpl implements CartFacade {

    private final CartService cartService;
    private final ProductService  productService;

    @Override
    public void addProductToCart(int customerId, int productId) {
        // Customer ait cart bulunur
        Cart cart = cartService.getCart(customerId);
        if (cart ==  null) {
            throw new RuntimeException("Cart is null");
        }

        // sepete eklenmek istenen ürün bulunur
        Product product = productService.getProduct(productId);

        // Ürünün null kontrolü ve stok kontrolü yapılır
        if (product == null) {
            throw new RuntimeException("Product not found");
        } else if (product.getAmount() < 0) {
            throw new RuntimeException("Product is out of stock!");
        }

        // ürün sepete eklenir
        cart.getProducts().add(product);

        // sepet totalPrice güncellenip kaydediliyor
        cartService.updateCart(cart);
    }

    @Override
    public void removeProductFromCart(int customerId, int productId) {
        // Customer ait cart bilgileri getirilir
        Cart cart = cartService.getCart(customerId);
        if (cart ==  null) {
            throw new RuntimeException("Cart is null");
        }

        // Silinecek ürünün bilgileri getirilir
        Product product = productService.getProduct(productId);
        if (product == null) {
            throw new RuntimeException("Product not found");
        }

        //Sepeten o product silinir
        cart.getProducts().remove(product);

        // sepet totalPrice güncellenip kaydediliyor
        cartService.updateCart(cart);
    }

    @Override
    public Cart getCart(int customerId) {
        return cartService.getCart(customerId);
    }

    @Override
    public void emptyCart(int customerId) {
        cartService.emptyCart(customerId);
    }
}
