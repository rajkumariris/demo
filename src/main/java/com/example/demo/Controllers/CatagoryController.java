package com.example.demo.Controllers;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CatagoryController {


    public String getAllCatagories() {
        return "List of all catagories";
    }
    public String getProductInCatagory() {
        return "List of products in a catagory";
    }
}
