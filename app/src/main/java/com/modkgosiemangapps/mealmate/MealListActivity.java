package com.modkgosiemangapps.mealmate;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MealListActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_meal_list);

        RecyclerView mealRecyclerView = findViewById(R.id.mealRecyclerView);
        mealRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Retrieve the selected category name
        String category = getIntent().getStringExtra("category");

        // Example data for meals
        List<MealCategory> meals = new ArrayList<>();
        if (category.equals("Breakfast")) {
            meals.add(new MealCategory("Pancakes", R.drawable.images, "Mix flour and eggs...", "Flour, Eggs, Milk"));
            meals.add(new MealCategory("Omelette", R.drawable.images, "Beat eggs and fry...", "Eggs, Cheese, Ham"));
        } else if (category.equals("Lunch")) {
            meals.add(new MealCategory("Burger", R.drawable.images, "Grill patty and assemble...", "Beef, Lettuce, Bun"));
            meals.add(new MealCategory("Salad", R.drawable.images, "Chop vegetables...", "Lettuce, Tomato, Cucumber"));
        }

        // Use adapter with click listener
        MealCategoryAdapter adapter = new MealCategoryAdapter(meals, meal -> {
            // Open MealDetailActivity and pass meal data
            Intent intent = new Intent(MealListActivity.this, MealDetailActivity.class);
            intent.putExtra("mealName", meal.getName());
            intent.putExtra("mealImage", meal.getImageResId());
            intent.putExtra("mealInstructions", meal.getInstructions());
            intent.putExtra("mealGroceryList", meal.getGroceryList());
            startActivity(intent);
        });
        mealRecyclerView.setAdapter(adapter);
    }
}
