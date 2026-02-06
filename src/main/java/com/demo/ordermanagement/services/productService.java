package com.demo.ordermanagement.services;

import com.demo.ordermanagement.entities.product;
import com.demo.ordermanagement.repositories.productRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class productService {
    @Autowired
    productRepo productRepo;

    public List<product> getAllProducts() {
        return productRepo.findAll();
    }

    public product getProductById(Long id) {
        return productRepo.findById(id).get();
    }

    public void addProduct(product p) {
        productRepo.save(p);

    }

    public String deleteProductById(Long id) {
        if(productRepo.findById(id).isPresent()) {
            productRepo.deleteById(id);
            return "Deleted";
        }
        return "product not found";
    }

    public product updateProduct(long id, String productName, double productPrice) {
        product existingProduct = getProductById(id);
System.out.println(existingProduct+" "+existingProduct.getProductId());
        existingProduct.setProductName(productName);
        existingProduct.setProductPrice(productPrice);
        productRepo.save(existingProduct);
        return existingProduct;
    }
}
