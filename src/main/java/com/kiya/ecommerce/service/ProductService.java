package com.kiya.ecommerce.service;


import com.kiya.ecommerce.model.Products;
import com.kiya.ecommerce.repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepo productRepo;

    public List<Products> getAllProducts() {
        return productRepo.findAll();
    }

    public Products getProductById(int id) {
        return productRepo.findById(id).orElse(new Products(-1));
    }

    public Products addOrUpdateProduct(Products product, MultipartFile image) throws IOException {
        product.setImageName(image.getOriginalFilename());
        product.setImageType(image.getContentType());
        product.setImageData(image.getBytes());

        return productRepo.save(product);
    }

    public void deleteProductById(int productId) {
        productRepo.deleteById(productId);
    }

    public List<Products> searchProductByKeyword(String keyword) {
       return productRepo.searchProductByKeyword(keyword);
    }
}