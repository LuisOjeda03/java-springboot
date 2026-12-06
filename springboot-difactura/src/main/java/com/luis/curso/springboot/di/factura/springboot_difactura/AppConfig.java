package com.luis.curso.springboot.di.factura.springboot_difactura;

import java.util.Arrays;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

import com.luis.curso.springboot.di.factura.springboot_difactura.models.Item;
import com.luis.curso.springboot.di.factura.springboot_difactura.models.Product;

@Configuration
@PropertySource(value = "classpath:data.properties", encoding = "UTF-8")

public class AppConfig {
    
    //@Primary
    @Bean
    List<Item> itemsInvoice(){
        Product p1 = new Product("Camara Sony", 799.9);
        Product p2 = new Product("Bicicleta", 1199.9);
        return Arrays.asList(new Item(p1, 2), new Item(p2,4));
    }


    @Bean("default")
    List<Item> itemsInvoiceOffice(){
        Product p1 = new Product("Monitor Asus 24", 299.9);
        Product p2 = new Product("Notebook Razen", 399.9);
        Product p3 = new Product("Impresora HP", 199.9);
        Product p4 = new Product("Escritorio", 599.9);
        return Arrays.asList(
            new Item(p1, 2), 
            new Item(p2,4),
            new Item(p3, 5),
            new Item(p4, 7));
    }
}
