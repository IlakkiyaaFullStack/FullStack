package com.kiya.ecommerce.controller;

import com.kiya.ecommerce.model.Products;
import com.kiya.ecommerce.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping("/products")
    public ResponseEntity<List<Products>> getProducts() {
        return new ResponseEntity<>(productService.getAllProducts(), HttpStatus.OK);
    }

    @GetMapping("/product/{id}")
    public ResponseEntity<Products> getProductById(@PathVariable int id) {
        Products product = productService.getProductById(id);
        if (product !=null) {
            return new ResponseEntity<>(product, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping("/product")
    public ResponseEntity<?> addProduct(@RequestPart Products product, @RequestPart MultipartFile imageFile) {
        Products savedProduct = null;
        try {
            savedProduct = productService.addOrUpdateProduct(product, imageFile);
            return new ResponseEntity<>(savedProduct, HttpStatus.CREATED);
        } catch (IOException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }

    @GetMapping("/product/{productId}/image")
    public ResponseEntity<byte[]> getProductImageById(@PathVariable int productId) {
        Products product = productService.getProductById(productId);;
        if(product.getId()>0) {
            return new ResponseEntity<>(product.getImageData(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("product/{productId}")
    public ResponseEntity<?> updateProductById(@PathVariable int productId, @RequestPart  Products product,@RequestPart MultipartFile imageFile){
        Products updatedProduct = null;
        try{
            updatedProduct = productService.addOrUpdateProduct(product, imageFile);
            return new ResponseEntity<>(updatedProduct,HttpStatus.OK);
        }
        catch(IOException e){
            return new ResponseEntity<>(e.getMessage(),HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("product/{productId}")
    public ResponseEntity<String> deleteProductById(@PathVariable int productId){
        Products product = productService.getProductById(productId);
        if(product!=null){
            productService.deleteProductById(productId);
            return new ResponseEntity<>("Deleted", HttpStatus.OK);
        }else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    @GetMapping("product/search")
    public ResponseEntity<List<Products>> searchProductByKeyword(@RequestParam String keyword){
        List<Products> searchProducts= productService.searchProductByKeyword(keyword);
        return new ResponseEntity<>(searchProducts, HttpStatus.OK);
    }
}