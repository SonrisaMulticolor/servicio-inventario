package com.ejemplo.inventario.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ejemplo.inventario.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
