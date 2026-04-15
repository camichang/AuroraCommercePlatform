package com.example.auroracommerceplatform.model;

import jakarta.persistence.GeneratedValue;

import java.util.UUID;

public class Order {

    @GeneratedValue(strategy = jakarta.persistence.GenerationType.UUID)
    private UUID id;
    private String customerName;
    private String product;
    private int quantity;

    public Order() {
    }

    public Order(UUID id, String customerName, String product, int quantity) {
        this.id = id;
        this.customerName = customerName;
        this.product = product;
        this.quantity = quantity;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getProduct() {
        return product;
    }

    public void setProduct(String product) {
        this.product = product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
