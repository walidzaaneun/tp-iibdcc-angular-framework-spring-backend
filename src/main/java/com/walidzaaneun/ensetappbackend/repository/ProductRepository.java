package com.walidzaaneun.ensetappbackend.repository;


import com.walidzaaneun.ensetappbackend.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {

}
