package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        ApplicationContext context= SpringApplication.run(DemoApplication.class, args);
        Product product= context.getBean(Product.class);
        product.setProductName("Stanley");
        product.setProductId(10);
        product.showProduct();
    }

}
