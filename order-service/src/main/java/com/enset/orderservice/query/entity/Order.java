package com.enset.orderservice.query.entity;

import com.enset.orderservice.enumiration.OrderStatus;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Getter @Setter @AllArgsConstructor @NoArgsConstructor @Builder
public class Order {
    @Id
    private String id;
    private String clientId;
    @CreationTimestamp
    private LocalDateTime orderDate;
    private LocalDateTime deliveryDate;
    private String addressDelivery;
    @Transient
    private int itemsLength;
    @Enumerated(value = EnumType.STRING)
    private OrderStatus statut;
    @OneToMany(mappedBy = "order")
    private Set<Items> itemsSet = new HashSet<>();
}
