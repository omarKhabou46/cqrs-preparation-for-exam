package com.enset.orderservice.query.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter @Setter @AllArgsConstructor @NoArgsConstructor
public class Items {
    @Id
    private String id;
    private long productQuantity;
    private double unitPrice;
    private String productId;
    private double discount;
    @ManyToOne
    private Order order;
}
