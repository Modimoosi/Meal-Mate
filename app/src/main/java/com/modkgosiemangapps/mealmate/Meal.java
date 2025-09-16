package com.modkgosiemangapps.mealmate;

import java.util.List;
public class Meal {
    private String mealId;
    private String name;
    private List<String> ingredients;
    private String instructions;
    private String photoUrl;

    // Default constructor for Firebase
    public Meal() {
        // Required for Firebase
    }

    // Constructor with parameters
    public Meal(String mealId, String name, List<String> ingredients, String instructions, String photoUrl) {
        this.mealId = mealId;
        this.name = name;
        this.ingredients = ingredients;
        this.instructions = instructions;
        this.photoUrl = photoUrl;
    }

    // Getters and setters
    public String getMealId() {
        return mealId;
    }

    public void setMealId(String mealId) {
        this.mealId = mealId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<String> getIngredients() {
        return ingredients;
    }

    public void setIngredients(List<String> ingredients) {
        this.ingredients = ingredients;
    }

    public String getInstructions() {
        return instructions;
    }

    public void setInstructions(String instructions) {
        this.instructions = instructions;
    }

    public String getPhotoUrl() {
        return photoUrl;
    }

    public void setPhotoUrl(String photoUrl) {
        this.photoUrl = photoUrl;
    }
}
