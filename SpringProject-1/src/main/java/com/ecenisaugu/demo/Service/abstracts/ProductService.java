package com.ecenisaugu.demo.Service.abstracts;

import com.ecenisaugu.demo.Dto.Request.CreateProductDto;
import com.ecenisaugu.demo.Dto.Request.UpdateProductDto;
import com.ecenisaugu.demo.Dto.Response.GetProductDto;
import com.ecenisaugu.demo.Entity.Product;

import java.util.List;

public interface ProductService {
    void createProduct(CreateProductDto createProductDto);
    Product getProduct(int productId);
    void updateProduct(UpdateProductDto updateProductDto);
    void deleteProduct(int productId);
    List<Product>  getAllProducts();

}
