package com.enset.inventoryservice.query.dao;

import com.enset.inventoryservice.query.entite.Category;
import com.enset.inventoryservice.query.entite.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepo extends JpaRepository<Product, String> {
}
