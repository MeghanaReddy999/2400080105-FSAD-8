package com.klu.workbook.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.klu.workbook.model.Product;

public interface ProductRepository extends JpaRepository<Product,Integer>{

    // Derived Query
    List<Product> findByCategory(String category);

    List<Product> findByPriceBetween(double min,double max);

    // JPQL Queries

    @Query("SELECT p FROM Product p ORDER BY p.price")
    List<Product> sortByPrice();

    @Query("SELECT p FROM Product p WHERE p.price > ?1")
    List<Product> expensiveProducts(double price);

}