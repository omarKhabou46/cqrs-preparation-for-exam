package com.enset.inventoryservice.query.entite;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;

@Entity
@Getter @Setter @AllArgsConstructor @NoArgsConstructor @Builder
public class Category {
    @Id
    private String id;
    private String name;
    private String desc;
}
