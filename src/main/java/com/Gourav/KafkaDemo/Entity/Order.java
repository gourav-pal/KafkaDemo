package com.Gourav.KafkaDemo.Entity;

import jakarta.persistence.*;
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String product;
    private Double amount;

    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    // Many orders can belong to one user
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}
