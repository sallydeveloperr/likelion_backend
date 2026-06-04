package com.likelion14.petstock.dto;

import com.likelion14.petstock.domain.Stock;

import java.time.LocalDate;

public class StockResponse {
    private Long id;
    private String name;
    private String foodType;
    private LocalDate expiryDate;
    private int quantity;
    private String unit;
    private String nutritionImage;
    private boolean snack;

    public StockResponse(Long id, String name, String foodType, LocalDate expiryDate,
                         int quantity, String unit, String nutritionImage, boolean snack) {
        this.id = id;
        this.name = name;
        this.foodType = foodType;
        this.expiryDate = expiryDate;
        this.quantity = quantity;
        this.unit = unit;
        this.nutritionImage = nutritionImage;
        this.snack = snack;
    }

    public static StockResponse from(Stock stock) {
        return new StockResponse(
                stock.getId(),
                stock.getName(),
                stock.getFoodType().getDisplayName(),
                stock.getExpiryDate(),
                stock.getQuantity(),
                stock.getUnit().getDisplayName(),
                stock.getNutritionImage(),
                stock.isSnack()
        );
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getFoodType() { return foodType; }
    public LocalDate getExpiryDate() { return expiryDate; }
    public int getQuantity() { return quantity; }
    public String getUnit() { return unit; }
    public String getNutritionImage() { return nutritionImage; }
    public boolean isSnack() { return snack; }
}