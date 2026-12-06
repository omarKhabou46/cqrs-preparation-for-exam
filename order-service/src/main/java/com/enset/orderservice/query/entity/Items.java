package com.enset.orderservice.query.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.*;

@Entity
@Getter @Setter @AllArgsConstructor @NoArgsConstructor @Builder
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
