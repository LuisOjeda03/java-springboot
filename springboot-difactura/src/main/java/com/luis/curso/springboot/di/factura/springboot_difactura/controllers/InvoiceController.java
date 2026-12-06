package com.luis.curso.springboot.di.factura.springboot_difactura.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.luis.curso.springboot.di.factura.springboot_difactura.models.Client;
import com.luis.curso.springboot.di.factura.springboot_difactura.models.Invoice;

@RestController 
@RequestMapping("/invoices")
public class InvoiceController {

    private final Invoice invoice;

    InvoiceController(Invoice invoice) {
        this.invoice = invoice;
    }

    @GetMapping("/show")
    public Invoice show(){
        Invoice inv = new Invoice(null);

        Client cli = new Client();
        cli.setLastname(invoice.getClient().getLastname());
        cli.setName(invoice.getClient().getName());

        inv.setClient(cli);
        inv.setDescription(invoice.getDescription());
        inv.setItems(invoice.getItems());
        // Ya no se pasa el proxy
        return inv;
    }
}
