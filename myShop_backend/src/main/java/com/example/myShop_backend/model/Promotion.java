package com.example.myShop_backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "promotions")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Promotion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long promId;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;

    private Double discount;
    private LocalDateTime startAt;
    private LocalDateTime endAt;
}