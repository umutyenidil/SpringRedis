package com.umutyenidil.springredis.repositories;

import com.umutyenidil.springredis.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, String> {
}