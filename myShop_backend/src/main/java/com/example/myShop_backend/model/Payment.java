package com.example.myShop_backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "payments")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long paymentId;

    @ManyToOne
    @JoinColumn(name = "order_id")
    private Order order;

    private String paymentMethod;
    private String paymentStatus;

    private LocalDateTime paymentDate;

    @PrePersist
    public void onCreate() {
        paymentDate = LocalDateTime.now();
    }
}
