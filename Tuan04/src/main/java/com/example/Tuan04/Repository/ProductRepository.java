package com.example.Tuan04.Repository;

import com.example.Tuan04.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Integer> {
}