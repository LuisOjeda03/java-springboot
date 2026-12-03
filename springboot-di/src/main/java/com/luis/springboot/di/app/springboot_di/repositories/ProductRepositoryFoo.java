package com.luis.springboot.di.app.springboot_di.repositories;

import java.util.Collections;
import java.util.List;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import com.luis.springboot.di.app.springboot_di.models.Product;

//@Primary // Notacion utilizada para indicar que esta clase será utilizada para la inyección de Dependencias
@Repository("productFoo")
public class ProductRepositoryFoo implements ProductRepository {

    @Override
    public List<Product> findAll() {
        // Solo es un ejemplo
        return Collections.singletonList(new Product(1L, "Monitor Asus 27", 600L));
    }

    @Override
    public Product findById(Long id) {
        // Solo es un ejemplo
        return new Product(id, "Monitor Asus 27", 600L);
    }
    
}
