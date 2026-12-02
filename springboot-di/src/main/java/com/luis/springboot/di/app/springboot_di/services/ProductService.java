package com.luis.springboot.di.app.springboot_di.services;

import java.util.List;
import java.util.stream.Collectors;

import com.luis.springboot.di.app.springboot_di.models.Product;
import com.luis.springboot.di.app.springboot_di.repositories.ProductRepository;

public class ProductService {

    private ProductRepository repository = new ProductRepository();

    public List<Product> findAll(){
        return repository.findAll().stream().map(p -> {
            Double priceImp = p.getPrice() * 1.16d;
            // Principio de inmutabilidad
            Product newProd = new  Product(p.getId(), p.getName(), priceImp.longValue());
            return newProd;
        }).collect(Collectors.toList());
    }

    public Product findById(Long id){
        return repository.findById(id);
    }
}
