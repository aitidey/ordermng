package com.demo.ordermanagement.controllers;

import com.demo.ordermanagement.entities.product;
import com.demo.ordermanagement.services.productService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
public class productController {
    @Autowired
    productService productService;

    @GetMapping("/")
    public ResponseEntity<String> gethomepage() {
        List<product> products = productService.getAllProducts();
        return new ResponseEntity<>("this is the home", HttpStatus.OK);
    }
    @GetMapping("/products")
    public ResponseEntity<List<product>> getAllProducts() {
       List<product> products = productService.getAllProducts();
       return new ResponseEntity<>(products, HttpStatus.OK);
    }
    @GetMapping("/products/{id}")
    public ResponseEntity<product> getProductById(@PathVariable Long id) {
        product p = productService.getProductById(id);
        return new ResponseEntity<>(p, HttpStatus.OK);
    }
    @PostMapping("/addproduct")
    public ResponseEntity<product> addProduct(@RequestBody product p) {
        productService.addProduct(p);
        return new ResponseEntity<>(p, HttpStatus.OK);
    }
    @DeleteMapping("/product/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable Long id) {

        return new ResponseEntity<>(productService.deleteProductById(id), HttpStatus.OK);
    }
    @PutMapping("/product/{id}")
    public ResponseEntity<product> updateProduct(@PathVariable long id, @RequestParam String productName, @RequestParam double productPrice) {
        product p = productService.updateProduct(id, productName, productPrice);
        return new ResponseEntity<>(p, HttpStatus.OK);
    }

}
