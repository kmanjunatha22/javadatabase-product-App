package com.RIS.MVC.example.Controller;

import com.RIS.MVC.example.Model.Product;
import com.RIS.MVC.example.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {

    @Autowired
    ProductService service;
    @GetMapping("/products")
    public List<Product>getProduct(){
        return service.getProducts();
    }

    @GetMapping("/products/{proId}")
    public Product getProductById(int proId){
        return service.getProductById(proId);
    }

    @PostMapping("/products")
    public void addProduct(@RequestBody Product prod){
        //System.out.println(prod);
        service.addProduct(prod);
    }
    @PutMapping("/products")
    public void updateProduct(@RequestBody Product prod){
        service.updateProduct(prod);
    }


    @DeleteMapping("/products/{prodId}")
    public void delectProduct(@PathVariable int prodId){

        service.deleteProduct(prodId);
    }
}
