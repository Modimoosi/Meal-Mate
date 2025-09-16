package com.modkgosiemangapps.mealmate;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MealDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_meal_detail);

        // Retrieve data passed from MealListActivity
        String mealName = getIntent().getStringExtra("mealName");
        int mealImage = getIntent().getIntExtra("mealImage", 0);
        String mealInstructions = getIntent().getStringExtra("mealInstructions");
        String mealGroceryList = getIntent().getStringExtra("mealGroceryList");

        // Find views
        TextView nameTextView = findViewById(R.id.mealNameTextView);
        ImageView mealImageView = findViewById(R.id.mealImageView);
        TextView instructionsTextView = findViewById(R.id.instructionsTextView);
        TextView groceryListTextView = findViewById(R.id.groceryListTextView);

        // Populate views with data
        nameTextView.setText(mealName);
        mealImageView.setImageResource(mealImage);
        instructionsTextView.setText(mealInstructions);
        groceryListTextView.setText(mealGroceryList);
    }
}
