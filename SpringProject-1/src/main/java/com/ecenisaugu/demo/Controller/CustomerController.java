package com.ecenisaugu.demo.Controller;

import com.ecenisaugu.demo.Dto.Request.CustomerDto;
import com.ecenisaugu.demo.Service.abstracts.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/customer")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping("/addCustomer")
    public String addCustomer(@RequestBody CustomerDto customerdto){
        try {
            customerService.addCustomer(customerdto);
            return "Customer added successfully";
        }catch (Exception e){
            return e.getMessage();
        }

    }

}
