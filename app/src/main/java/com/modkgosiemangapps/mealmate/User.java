package com.modkgosiemangapps.mealmate;

import java.util.Map;

public class User {
    private String userId;
    private String firstName;
    private String lastName;
    private String email;
    private Map<String, Meal> meals; // Use a Map for meals

    // Default constructor required for Firebase
    public User() {}

    // Constructor to initialize the User object
    public User(String userId, String firstName, String lastName, String email) {
        this.userId = userId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    // Getter and setter methods for userId, firstName, lastName, email
    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // Getter and setter methods for meals
    public Map<String, Meal> getMeals() {
        return meals;
    }

    public void setMeals(Map<String, Meal> meals) {
        this.meals = meals;
    }
}
