package com.restaurant.Managment.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Entity
@jakarta.persistence.Table(name = "tables")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Table {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Трябва да се въведе номера на масата")
    @Column(name = "table_number", nullable = false, unique = true)
    private Integer tableNumber;

    @NotNull(message = "Трябва да се въведе локацията")
    @Enumerated(EnumType.STRING)
    @Column(name = "location", nullable = false)
    private Location location;
}