package com.walidzaaneun.ensetappbackend;

import com.walidzaaneun.ensetappbackend.entities.Product;
import com.walidzaaneun.ensetappbackend.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class EnsetAppBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(EnsetAppBackendApplication.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(ProductRepository productRepository){
        return args -> {
            Product product = Product.builder()
                    .name("Computer").price(5400).quantity(11).selected(true)
                    .build();
            productRepository.save(product);
            productRepository.save(Product.builder().name("Printer").price(1299).quantity(11).selected(false).build());
            productRepository.save(Product.builder().name("Smart Phone").price(12000).quantity(33).selected(true).build());
            productRepository.findAll().forEach(p->{
                System.out.println(p);
            });
        } ;
    }

}
