package com.rk.bt3.dto.request;

public class ItemRequest {

    private String name;
    private double price;

    public ItemRequest() {
    }

    public ItemRequest(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public ItemRequest setName(String name) {
        this.name = name;
        return this;
    }

    public double getPrice() {
        return price;
    }

    public ItemRequest setPrice(double price) {
        this.price = price;
        return this;
    }
}