package com.sales.savvy.entity;

import java.util.List;

public class CartResponse {

    private String username;
    private String role;
    private double overallTotalPrice;
    private List<CartItem> products;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public double getOverallTotalPrice() {
        return overallTotalPrice;
    }

    public void setOverallTotalPrice(double overallTotalPrice) {
        this.overallTotalPrice = overallTotalPrice;
    }

    public List<CartItem> getProducts() {
        return products;
    }

    public void setProducts(List<CartItem> products) {
        this.products = products;
    }
}