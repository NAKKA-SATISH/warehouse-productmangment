package com.Project.WarehouseTracking.repo;



import org.springframework.data.jpa.repository.JpaRepository;

import com.Project.WarehouseTracking.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
