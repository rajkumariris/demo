package com.example.demo.Services;

import com.example.demo.Dtos.ProductDto;
import com.example.demo.Models.Product;
import org.springframework.stereotype.Service;

import java.util.List;


public interface ProductService {

    public List<ProductDto> getAllProducts();
    public Product  addProduct(ProductDto product);
    public Product getsingleProduct(Long productId);
    public String updateProduct(Long ProductId, Product product);
    public boolean deleteProduct(Long productId);
}
