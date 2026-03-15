package com.ecenisaugu.demo.Service.business;

import com.ecenisaugu.demo.Dto.Request.CreateProductDto;
import com.ecenisaugu.demo.Dto.Request.UpdateProductDto;
import com.ecenisaugu.demo.Dto.Response.GetProductDto;
import com.ecenisaugu.demo.Entity.Product;
import com.ecenisaugu.demo.Repository.ProductRepository;
import com.ecenisaugu.demo.Service.abstracts.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductBusiness implements ProductService {

    private final ProductRepository productRepository;

    @Override
    public void createProduct(CreateProductDto createProductDto) {
        Product newProduct = new Product();

        newProduct.setProductName(createProductDto.getProductName());
        newProduct.setPrice(createProductDto.getPrice());
        newProduct.setAmount(createProductDto.getAmount());
        productRepository.save(newProduct);
    }

    @Override
    public Product getProduct(int productId) {
        return productRepository.findById(productId);
    }

    @Override
    public void updateProduct(UpdateProductDto updateProductDto) {
        Product updateProduct = productRepository.findById(updateProductDto.getProductId());

        updateProduct.setProductName(updateProductDto.getProductName());
        updateProduct.setPrice(updateProductDto.getProductPrice());
        updateProduct.setAmount(updateProductDto.getProductAmount());

        productRepository.save(updateProduct);
    }

    @Override
    public void deleteProduct(int productId) {
        Product product = productRepository.findById(productId);
        productRepository.delete(product);
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }


}
