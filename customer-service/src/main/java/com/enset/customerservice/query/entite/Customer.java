package com.enset.customerservice.query.entite;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Customer {
    @Id
    private String id;
    private String name;
    private String adresse;
    private String email;
    private String tel;
}
