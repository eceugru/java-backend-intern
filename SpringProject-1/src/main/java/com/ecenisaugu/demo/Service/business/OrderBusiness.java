package com.ecenisaugu.demo.Service.business;

import com.ecenisaugu.demo.Entity.*;
import com.ecenisaugu.demo.Repository.CartRepository;
import com.ecenisaugu.demo.Repository.CustomerRepository;
import com.ecenisaugu.demo.Repository.OrderItemRepository;
import com.ecenisaugu.demo.Repository.OrderRepository;
import com.ecenisaugu.demo.Service.abstracts.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class OrderBusiness implements OrderService {

    private final CustomerRepository customerRepository;
    private final OrderRepository orderRepository;


    @Override
    public void createOrderFromCart(Cart cart) {
        if(cart.getProducts().isEmpty()){
            throw new RuntimeException("Cart is empty! Please add products first!");
        }
        // Order code oluşturulur
        Random random = new Random();
        int number = 100000 + random.nextInt(900000);

        // Order oluşturulur
        Order order = new Order();
        order.setCustomer(cart.getCustomer());
        order.setCode(number);

        double totalPrice = 0;

        for (Product product : cart.getProducts()) {

            // Ürünün yeterli miktarda olup olmamasına bakılıyor
            if (product.getAmount() <= 0){
                throw new RuntimeException("Product is not enough");
            }

            // Ürün için stoktan düşüm yapılır
            product.setAmount(product.getAmount()-1);

            // OrderItem oluşturulur
            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setPrice(product.getPrice());
            orderItem.setProductName(product.getProductName());

            // Order'ın içindeki orderItems list'e eklenir
            order.getOrderItems().add(orderItem);

            // Orderin toplam fiyatı hesaplanır
            totalPrice += product.getPrice();

        }
        order.setTotalPrice(totalPrice);
        orderRepository.save(order);

    }


    @Override
    public Order getOrderForCode(int orderCode) {
        return orderRepository.findByCode(orderCode);
    }

    @Override
    public List<Order> getAllOrdersForCustomer(int customerId) {
        return orderRepository.findAllByCustomer(customerRepository.findById(String.valueOf(customerId)).get());
    }


}
