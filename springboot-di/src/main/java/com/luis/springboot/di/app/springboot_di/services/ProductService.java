package com.luis.springboot.di.app.springboot_di.services;

import java.util.List;

import com.luis.springboot.di.app.springboot_di.models.Product;

public interface ProductService {
    
    public List<Product> findAll();
    public Product findById(Long id);
}
