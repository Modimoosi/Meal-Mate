package com.modkgosiemangapps.mealmate;

import android.app.ProgressDialog;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.modkgosiemangapps.mealmate.Listinar.RecipeDetailslistener;
import com.modkgosiemangapps.mealmate.Models.RecipeDetailsResponse;
import com.squareup.picasso.Picasso;

public class RecipeDetailsActivity extends AppCompatActivity {
    int id;
    TextView textView_meal, getTextView_meal_source, textView_meal_summary;
    ImageView ImageView_meal_image;
    RecyclerView recyclerView_meal_ingredients;
    RequestManager manager;
    ProgressDialog dialog;
    IngridientsAdapter ingridientsAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recipe_details);

        // Initialize views
        findViews();

        // Get the recipe ID from the Intent
        String recipeId = getIntent().getStringExtra("id");
        if (recipeId != null) {
            id = Integer.parseInt(recipeId);
        } else {
            // Handle the case where no ID is passed
            Toast.makeText(this, "No Recipe ID found", Toast.LENGTH_SHORT).show();
            return;
        }

        // Initialize RequestManager
        manager = new RequestManager(this);
        manager.getRecipeDetails(new RecipeClickListenerAdapter(recipeDetailslistener), id);

        // Show loading dialog
        dialog = new ProgressDialog(this);
        dialog.setTitle("Loading Details");
        dialog.show();
    }

    private void findViews() {
        textView_meal = findViewById(R.id.textView_meal_name);
        getTextView_meal_source = findViewById(R.id.textView_meal_source);
        textView_meal_summary = findViewById(R.id.textView_meal_summary);
        ImageView_meal_image = findViewById(R.id.ImageView_meal_image);
        recyclerView_meal_ingredients = findViewById(R.id.recycler_meal_ingredients);
    }

    private final RecipeDetailslistener recipeDetailslistener = new RecipeDetailslistener() {
        @Override
        public void didFetch(RecipeDetailsResponse response, String message) {
            dialog.dismiss(); // Dismiss loading dialog once data is fetched
            textView_meal.setText(response.title);
            getTextView_meal_source.setText(response.sourceName);
            textView_meal_summary.setText(response.summary);

            // Load image using Picasso
            Picasso.get().load(response.image).into(ImageView_meal_image);

            // Set up RecyclerView for ingredients
            recyclerView_meal_ingredients.setHasFixedSize(true);
            recyclerView_meal_ingredients.setLayoutManager(new LinearLayoutManager(RecipeDetailsActivity.this, LinearLayoutManager.HORIZONTAL, false));
            ingridientsAdapter = new IngridientsAdapter(RecipeDetailsActivity.this, response.extendedIngredients);
            recyclerView_meal_ingredients.setAdapter(ingridientsAdapter);
        }

        @Override
        public void didError(String message) {
            dialog.dismiss(); // Dismiss the dialog if there's an error
            Toast.makeText(RecipeDetailsActivity.this, message, Toast.LENGTH_LONG).show();
        }
    };
}
