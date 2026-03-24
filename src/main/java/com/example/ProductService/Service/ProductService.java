package com.example.ProductService.Service;

import com.example.ProductService.Model.Product;
import com.example.ProductService.Repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepo repo;

    public Product addProduct(Product product){
        return repo.save(product);
    }

    public List<Product> getAllProducts(){
        return repo.findAll();
    }

    public Product getproductbyid(int productid){
        return repo.findById(productid).orElse(null);
    }

    public void Deleteproductbyid(int id){
        repo.deleteById( id);
    }
}
