package com.ejemplo.inventario.service;

import java.util.List;

import com.ejemplo.inventario.model.Product;

public interface ProductService {
    List<Product> findAll();
    Product findById(Long id);
    Product save(Product product);
    void deleteById(Long id);
    Product update(Long id, Product product);
}
