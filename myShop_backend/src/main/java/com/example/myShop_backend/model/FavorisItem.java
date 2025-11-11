package com.example.myShop_backend.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "favoris_items")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FavorisItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long favorisId;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;
}