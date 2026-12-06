package com.luis.curso.springboot.di.factura.springboot_difactura.models;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.RequestScope;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component
@RequestScope
// @JsonIgnoreProperties({"targetSource", "advisors"})
public class Invoice {

    private Client client;

    @Value("${invoice.description.office}")
    private String description;

    @Autowired
    @Qualifier("default")
    private List<Item> items;

    public Invoice(Client client){
        this.client = client;
    }

    /*
        PostConstruct es una anotacion utilizada para ejecutar
        un metodo luego de construir un bean.

        Al momento de crear un bean, los atributos son nulos, posteriormente
        toman un valor.
    */
    @PostConstruct 
    public void init(){
        System.out.println("Creando el componente de la factura");
        client.setName(client.getName() + " " + client.getLastname());
    }

    /*
        PreDetroy es una anotacion utilizada para ejecutar un metodo
        antes de destruir el componente.

        Se puede utilizar para cerrar recursos abiertos, limpiar algun
        recurso, etc.
    */
   @PreDestroy
    public void destroy(){
        System.out.println("Destruyendo el componente Invoice");
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<Item> getItems() {
        return items;
    }

    public void setItems(List<Item> items) {
        this.items = items;
    }

    public double getTotal(){
        return items.stream().mapToDouble(Item::getImporte).sum();
    }
}
