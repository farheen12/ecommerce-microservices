package com.ecommerce.microservices.inventory_service.repository;

import com.ecommerce.microservices.inventory_service.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,Long>{
}
