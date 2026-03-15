package com.ecenisaugu.demo.Dto.Response;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class GetProductDto {
    private int productId;
    private String productName;
    private double price;
    private int amount;
}
