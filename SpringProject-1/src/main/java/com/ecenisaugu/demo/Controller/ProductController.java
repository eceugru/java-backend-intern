package com.ecenisaugu.demo.Controller;

import com.ecenisaugu.demo.Dto.Request.CreateProductDto;
import com.ecenisaugu.demo.Dto.Request.UpdateProductDto;
import com.ecenisaugu.demo.Dto.Response.GetProductDto;
import com.ecenisaugu.demo.Entity.Product;
import com.ecenisaugu.demo.Service.abstracts.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping("/allProduct")
    public List<Product> getAllProduct() {
        return productService.getAllProducts();
    }

    @GetMapping("/{productId}/getProduct")
    public Product getProduct(@PathVariable("productId") int productId) {
        try{
            Product product = productService.getProduct(productId);
            return product;
        }catch(Exception e){
            e.getMessage();
            return null;
        }

    }

    @PostMapping("/createProduct")
    public String createProduct(@RequestBody CreateProductDto createProductDto) {
        try {
            productService.createProduct(createProductDto);
            return "Product created successfully";
        }
        catch (Exception e) {
            return e.getMessage();
        }
    }

    @PutMapping("/updateProduct")
    public String updateProduct(@RequestBody UpdateProductDto updateProductDto) {
        try {
            productService.updateProduct(updateProductDto);
            return "Product updated successfully";
        }
        catch (Exception e) {
            return e.getMessage();
        }
    }

    @DeleteMapping("/{productId}/deleteProduct")
    public String deleteProduct(@PathVariable("productId") int productId) {
        try {
            productService.deleteProduct(productId);
            return "Product deleted successfully";
        }
        catch (Exception e) {
            return e.getMessage();
        }
    }



}
