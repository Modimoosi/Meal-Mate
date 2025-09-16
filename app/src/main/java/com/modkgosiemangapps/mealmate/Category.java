package com.modkgosiemangapps.mealmate;


public class Category {
    private String name;
    private int imageResId;

    public Category(String name, int imageResId) {
        this.name = name;
        this.imageResId = imageResId;
    }

    public String getName() {
        return name;
    }

    public int getImageResId() {
        return imageResId;
    }

    public static class MealCategory {
        private String name;
        private int imageResId;
        private String instructions;
        private String groceryList;

        // Constructor
        public MealCategory(String name, int imageResId, String instructions, String groceryList) {
            this.name = name;
            this.imageResId = imageResId;
            this.instructions = instructions;
            this.groceryList = groceryList;
        }

        // Getters
        public String getName() {
            return name;
        }

        public int getImageResId() {
            return imageResId;
        }

        public String getInstructions() {
            return instructions;
        }

        public String getGroceryList() {
            return groceryList;
        }
    }
}

