package com.fooddelivery.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collation = "foods")
public class FoodEntity {
    @Id
    private String id;
    private String name;
    private String imageUrl;
    private String description;
    private String category;
    private double price;
}
