package com.example.demo;

import org.springframework.stereotype.Component;

@Component
public class ProductDescription {
    private String color;
    private String price;

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public void showProductDetails(){
        System.out.println("Color: " + color+", Price: " + price);
    }
}
