package com.restaurant.Managment.entity;

import jakarta.persistence.*;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "menu_items")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MenuItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Името не може да бъде празно")
    @Column(nullable = false)
    private String name;

    @NotNull(message = "Цената е задължителна")
    @DecimalMin(value = "0.01", message = "Цената трябва да бъде поне 0.01")
    @Column(nullable = false)
    private BigDecimal price;

    @NotNull(message = "Категорията е задължителна")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Category category;
}
