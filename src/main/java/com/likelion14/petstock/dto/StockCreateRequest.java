package com.likelion14.petstock.dto;

import com.likelion14.petstock.domain.FoodType;
import com.likelion14.petstock.domain.Unit;

import java.time.LocalDate;

public class StockCreateRequest {
    private String name;
    private FoodType foodType;
    private LocalDate expiryDate;
    private int quantity;
    private Unit unit;
    private String nutritionImage;
    private boolean snack;

    public String getName() { return name; }
    public FoodType getFoodType() { return foodType; }
    public LocalDate getExpiryDate() { return expiryDate; }
    public int getQuantity() { return quantity; }
    public Unit getUnit() { return unit; }
    public String getNutritionImage() { return nutritionImage; }
    public boolean isSnack() { return snack; }
}