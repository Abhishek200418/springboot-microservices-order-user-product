package com.example.ProductService.Controller;

import com.example.ProductService.Model.Product;
import com.example.ProductService.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {
    @Autowired
    private ProductService service;

    @PostMapping("Products")
    public Product addProducts(@RequestBody Product product){
        return service.addProduct(product);
    }

    @GetMapping("Products")
    public List<Product> getAllProducts(){
        return service.getAllProducts();
    }

    @GetMapping("Products/{productid}")
    public Product getproductbyid(@PathVariable int productid){
        return service.getproductbyid(productid);
    }

    @DeleteMapping("Products/{id}")
    public void deletebyid(@PathVariable int id){
     service.Deleteproductbyid(id);
    }

}
