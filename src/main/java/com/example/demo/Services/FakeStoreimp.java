package com.example.demo.Services;

import com.example.demo.Dtos.ProductDto;
import com.example.demo.Models.Category;
import com.example.demo.Models.Product;
import jdk.jfr.RecordingState;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;


import java.util.List;

@Service
public class FakeStoreimp implements ProductService{

    private final RestTemplateBuilder restTemplate;

    public FakeStoreimp(RestTemplateBuilder restTemplate) {
        this.restTemplate = restTemplate;

    }


    @Override
    public List<ProductDto> getAllProducts() {
        RestTemplate restTemplate1 =            restTemplate.build();
        ResponseEntity<ProductDto[]> products=   restTemplate1.getForEntity("https://fakestoreapi.com/products", ProductDto[].class);
         List<ProductDto> productList = List.of(products.getBody());
         for(ProductDto product : products.getBody()){

         }

        return productList;
    }


    public Product getsingleProduct(Long productId) {
            RestTemplate restTemplate1 =            restTemplate.build();
         ResponseEntity<ProductDto> productDto=   restTemplate1.getForEntity("https://fakestoreapi.com/products/{productId}", ProductDto.class , productId);
        System.out.println("DEBUG: " + productDto);
        return getProduct(productDto);
    }

    @Override
    public Product addProduct(ProductDto product) {
        RestTemplate restTemplate1 =            restTemplate.build();
        ResponseEntity<ProductDto> productDto =   restTemplate1.postForEntity("https://fakestoreapi.com/products", product, ProductDto.class);
        return getProduct(productDto);
    }

    private Product getProduct(ResponseEntity<ProductDto> productDto) {
        Product createdProduct = new Product();
        if(productDto.getStatusCode().is2xxSuccessful()){
            ProductDto productdata =   productDto.getBody();
            createdProduct.setTitle(productdata.getTitle());
            createdProduct.setPrice(productdata.getPrice());
            createdProduct.setDescription(productdata.getDescription());
            Category category = new Category();
            category.setName( productdata.getCategory());
            createdProduct.setCategory(category);
            createdProduct.setImageUrl(productdata.getImage());
        }
        return createdProduct;
    }


    @Override
    public String updateProduct(Long ProductId, Product product) {
        return null;
    }
    @Override
    public boolean deleteProduct(Long productId) {
    return false;
    }
}
