package com.enset.inventoryservice.query.entite;

import com.enset.inventoryservice.enumeration.ProductStatus;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter @AllArgsConstructor @NoArgsConstructor @Builder
public class Product {
    @Id
    private String id;
    private String name;
    private double price;
    private long quantity;
    @Enumerated(value = EnumType.STRING)
    private ProductStatus status;
    @ManyToOne
    private Category category;
}
