package com.example.lab05.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.lab05.model.Product;

public interface ProductRepository extends JpaRepository<Product, Integer> {
}

