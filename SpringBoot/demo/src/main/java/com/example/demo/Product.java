package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Product {
    int productId;
    String productName;

    @Autowired
    ProductDescription productDescription;

    public void setProductId(int productId) {
        this.productId = productId;
    }
    public void setProductName(String productName) {
        this.productName = productName;
    }
    public int getProductId() {
        return productId;
    }
    public String getProductName() {
        return productName;
    }
    public void showProduct(){
        System.out.println("Product Name: " + productName);
        productDescription.setColor("blue");
        productDescription.setPrice("100");
        productDescription.showProductDetails();
    }


}
