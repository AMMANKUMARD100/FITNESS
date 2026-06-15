package model;

import java.time.LocalDate;

public class CalorieEntry {
    private int id;
    private int userId;
    private String foodName;
    private double calories;
    private String mealType;
    private LocalDate entryDate;

    public CalorieEntry() {}

    public CalorieEntry(int id, int userId, String foodName, double calories,
                        String mealType, LocalDate entryDate) {
        this.id = id;
        this.userId = userId;
        this.foodName = foodName;
        this.calories = calories;
        this.mealType = mealType;
        this.entryDate = entryDate;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public String getFoodName() { return foodName; }
    public void setFoodName(String foodName) { this.foodName = foodName; }
    public double getCalories() { return calories; }
    public void setCalories(double calories) { this.calories = calories; }
    public String getMealType() { return mealType; }
    public void setMealType(String mealType) { this.mealType = mealType; }
    public LocalDate getEntryDate() { return entryDate; }
    public void setEntryDate(LocalDate entryDate) { this.entryDate = entryDate; }
}