package com.product.tienda.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.product.tienda.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}