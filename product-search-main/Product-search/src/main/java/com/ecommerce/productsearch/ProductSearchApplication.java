package com.ecommerce.productsearch;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.ecommerce.productsearch.entity.Product;
import com.ecommerce.productsearch.repository.ProductRepository;

@SpringBootApplication
public class ProductSearchApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProductSearchApplication.class, args);
    }

    @Bean
    public org.springframework.boot.CommandLineRunner run(ProductRepository repo) {
        return args -> {

            repo.save(new Product("iPhone 15", "Electronics", 80000));
            repo.save(new Product("Samsung TV", "Electronics", 50000));
            repo.save(new Product("Nike Shoes", "Fashion", 6000));
            repo.save(new Product("Laptop", "Electronics", 70000));
            repo.save(new Product("T-Shirt", "Fashion", 1200));

        };
    }
}
