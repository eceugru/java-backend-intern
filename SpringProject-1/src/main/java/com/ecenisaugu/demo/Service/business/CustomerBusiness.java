package com.ecenisaugu.demo.Service.business;

import com.ecenisaugu.demo.Dto.Request.CustomerDto;
import com.ecenisaugu.demo.Entity.Cart;
import com.ecenisaugu.demo.Entity.Customer;
import com.ecenisaugu.demo.Repository.CartRepository;
import com.ecenisaugu.demo.Repository.CustomerRepository;
import com.ecenisaugu.demo.Service.abstracts.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomerBusiness implements CustomerService {

    private final CustomerRepository customerRepository;
    private final CartRepository cartRepository;


    @Override
    public void addCustomer(CustomerDto customerDto) {

        Customer customer = new Customer();
        customer.setFullName(customerDto.getFullName());

        //Customer için sepet oluşturulur
        Cart cart = new Cart();
        customer.setCart(cart);
        cart.setCustomer(customer);

        cart.setTotalPrice(0.0);

        customerRepository.save(customer);
        cartRepository.save(cart);

    }
}
