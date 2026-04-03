package com.textile.women_service.repository;

import com.textile.women_service.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // Custom query method to find products by category
    List<Product> findByCategory(String category);
}
