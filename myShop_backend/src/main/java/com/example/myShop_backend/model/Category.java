package com.example.myShop_backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "categories")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long categoryId;

    @Column(unique = true)
    private String categoryName;

    private String description;
    private LocalDateTime createdAt;

    @JsonIgnore
    @OneToMany(mappedBy = "category")
    private List<Product> products;

    @PrePersist
    public void onCreate() {
        createdAt = LocalDateTime.now();
    }
}
