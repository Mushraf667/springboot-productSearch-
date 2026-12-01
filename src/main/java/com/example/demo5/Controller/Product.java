package com.example.demo5.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class Product{
    @GetMapping("/product/search")
    public String search(@RequestParam String name)
    {
        return "Product name:"+name;
    }
}