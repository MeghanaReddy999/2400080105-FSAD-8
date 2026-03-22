package com.klu.workbook.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klu.workbook.model.Product;
import com.klu.workbook.service.ProductService;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService service;

    // category search
    @GetMapping("/category/{category}")
    public List<Product> getByCategory(@PathVariable String category){
        return service.getByCategory(category);
    }

    // price filter
    @GetMapping("/filter")
    public List<Product> getByPriceRange(@RequestParam double min,
                                         @RequestParam double max){
        return service.getByPriceRange(min,max);
    }

    // sorting
    @GetMapping("/sorted")
    public List<Product> getSortedProducts(){
        return service.getSortedProducts();
    }

    // expensive products
    @GetMapping("/expensive/{price}")
    public List<Product> getExpensiveProducts(@PathVariable double price){
        return service.getExpensiveProducts(price);
    }

}