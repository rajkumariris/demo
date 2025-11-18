package com.example.demo.Controllers;

import com.example.demo.Dtos.ProductDto;
import com.example.demo.Dtos.getSingleProductDto;
import com.example.demo.Models.Product;
import com.example.demo.Services.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/products")
public class ProductController {

    ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }
    @GetMapping("")
    public List<ProductDto> getAllProducts() {
        return productService.getAllProducts();

    }
    @GetMapping("/{productId}")
    public ResponseEntity<getSingleProductDto> getSingleProduct(@PathVariable("productId") Long producturi) {
        getSingleProductDto getSingleProductDto = new getSingleProductDto();
        getSingleProductDto.setProductDto(productService.getsingleProduct(producturi));
        MultiValueMap<String, String> headers = new LinkedMultiValueMap<>();
               headers.add("auth", "nopassXXX123");
        ResponseEntity<getSingleProductDto> responseEntity = new ResponseEntity<>(

                getSingleProductDto,
                headers,
                HttpStatus.OK


        );


                return responseEntity;


    }

    @PostMapping("")
    public Product createProduct(@RequestBody ProductDto product) {
       return productService.addProduct(product);

    }

    @PutMapping("/{productId}")
    public String updateProduct(@PathVariable("productId") Long productId, @RequestBody Product product) {
        return "Update an existing product";
    }
    @PatchMapping("/{productId}")
    public String patchProduct(@PathVariable("productId") Long productId, @RequestBody Product product) {
        return "Partially update an existing product";
    }

    @DeleteMapping("/{productId}")
    public String deleteProduct(@PathVariable("productId") Long productId) {
        return "Delete a product";
    }
}
