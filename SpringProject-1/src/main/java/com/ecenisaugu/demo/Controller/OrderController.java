package com.ecenisaugu.demo.Controller;

import com.ecenisaugu.demo.Entity.Order;
import com.ecenisaugu.demo.Facade.OrderFacade;
import com.ecenisaugu.demo.Repository.OrderRepository;
import com.ecenisaugu.demo.Service.abstracts.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/order")
@RequiredArgsConstructor
public class OrderController {

    private final OrderFacade   orderFacade;

    @PostMapping("/{customerId}/placeOrder")
    public String placeOrder(@PathVariable int customerId) {
        try{
            orderFacade.placeOrder(customerId);
            return "Order placed successfully";
        }catch (Exception ex){
            return ex.getMessage();
        }
    }

    @GetMapping("/{orderCode}/getOrderForCode")
    public Order getOrderForCode(@PathVariable int orderCode) {
        return orderFacade.getOrderForCode(orderCode);
    }

    @GetMapping("/{customerId}/getAllOrdersForCustomer")
    public List<Order> getAllOrdersForCustomer(@PathVariable int customerId) {
        return orderFacade.getAllOrdersForCustomer(customerId);
    }
}
