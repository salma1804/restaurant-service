package com.fooddelivery.restaurant_service.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "menu_items")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder

public class MenuItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long restaurantId; // which restaurant this dish belongs to

    private String name;       // dish name

    private String description;

    private Double price;

    private Boolean available; // is it currently available?
}
