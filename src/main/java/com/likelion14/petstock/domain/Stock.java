package com.likelion14.petstock.domain;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "stock")
public class Stock {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private FoodType foodType;

    @Column(nullable = false)
    private LocalDate expiryDate;

    @Column(nullable = false)
    private int quantity;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Unit unit = Unit.G;

    private String nutritionImage;

    @Column(nullable = false)
    private boolean snack = false;

    @CreationTimestamp
    private LocalDateTime createdAt;

    protected Stock() {}

    public Stock(String name, FoodType foodType, LocalDate expiryDate,
                 int quantity, Unit unit, String nutritionImage, boolean snack) {
        this.name = name;
        this.foodType = foodType;
        this.expiryDate = expiryDate;
        this.quantity = quantity;
        this.unit = (unit != null) ? unit : Unit.G;
        this.nutritionImage = nutritionImage;
        this.snack = snack;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public FoodType getFoodType() { return foodType; }
    public LocalDate getExpiryDate() { return expiryDate; }
    public int getQuantity() { return quantity; }
    public Unit getUnit() { return unit; }
    public String getNutritionImage() { return nutritionImage; }
    public boolean isSnack() { return snack; }
}