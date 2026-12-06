package com.enset.orderservice.query.dao;

import com.enset.orderservice.query.entity.Items;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemsRepo extends JpaRepository<Items, String> {
}
