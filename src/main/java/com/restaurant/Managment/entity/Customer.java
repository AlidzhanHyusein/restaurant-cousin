package com.restaurant.Managment.entity;

import jakarta.persistence.*;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Table(name = "customers")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Сесията на масата е задължитела")
    @ManyToOne
    @JoinColumn(name = "table_session_id")
    private TableSession tableSession;

    @NotBlank(message = "Името не може да бъде празно")
    @Column(nullable = false)
    private String name;

    @Column(name = "total_amount",nullable = false)
    private BigDecimal totalAmount;

    @NotNull(message = "Статуса на плащане трябва да е въведена")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false,name = "payment_status")
    private PaymentStatus paymentStatus;

}
