package com.Project.WarehouseTracking.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Project.WarehouseTracking.entity.Product;
import com.Project.WarehouseTracking.repo.ProductRepository;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repo;

    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    public Product saveProduct(Product product) {
        return repo.save(product);
    }

    public void deleteProduct(Long id) {
        repo.deleteById(id);
    }

    public Product updateProduct(Long id, Product product) {
        Product p = repo.findById(id).get();
        p.setName(product.getName());
        p.setCategory(product.getCategory());
        p.setQuantity(product.getQuantity());
        p.setLocation(product.getLocation());
        return repo.save(p);
    }
}