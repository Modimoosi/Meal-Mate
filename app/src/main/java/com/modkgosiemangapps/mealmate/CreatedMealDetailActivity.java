package com.modkgosiemangapps.mealmate;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class CreatedMealDetailActivity extends AppCompatActivity {

    private TextView mealName, mealIngredients, mealInstructions;
    private ImageView mealImage, editMeal, deleteMeal, shareMeal;
    private String mealId;
    private DatabaseReference databaseReference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_meal_details);

        // Find views
        mealName = findViewById(R.id.meal_detail_name);
        mealIngredients = findViewById(R.id.meal_detail_ingredients);
        mealInstructions = findViewById(R.id.meal_detail_instructions);
        mealImage = findViewById(R.id.meal_detail_image);
        editMeal = findViewById(R.id.edit_meal);
        deleteMeal = findViewById(R.id.delete_meal);
        shareMeal = findViewById(R.id.share_meal);  // Share icon

        // Get mealId from Intent
        Intent intent = getIntent();
        mealId = intent.getStringExtra("mealId");

        // Check if mealId is valid
        if (mealId == null || mealId.isEmpty()) {
            Toast.makeText(this, "Invalid meal ID", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // Get current user ID
        String userId = FirebaseAuth.getInstance().getCurrentUser().getUid();

        // Create database reference
        databaseReference = FirebaseDatabase.getInstance()
                .getReference("Users").child(userId).child("meals").child(mealId);

        // Fetch meal details from Firebase
        databaseReference.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()) {
                    Meal meal = snapshot.getValue(Meal.class);

                    // Check if meal data is null
                    if (meal != null) {
                        // Set data to views
                        mealName.setText(meal.getName());
                        mealIngredients.setText(TextUtils.join(", ", meal.getIngredients()));
                        mealInstructions.setText(meal.getInstructions());

                        // Load image with Glide
                        String photoUrl = meal.getPhotoUrl();
                        if (photoUrl != null && !photoUrl.isEmpty()) {
                            Glide.with(CreatedMealDetailActivity.this)
                                    .load(photoUrl)
                                    .error(R.drawable.images)  // Placeholder error image
                                    .into(mealImage);
                        } else {
                            Glide.with(CreatedMealDetailActivity.this)
                                    .load(R.drawable.images)  // Placeholder image
                                    .into(mealImage);
                        }

                        // Handle edit button click
                        editMeal.setOnClickListener(v -> {
                            Log.d("MealDetails", "mealId: " + mealId);
                            Log.d("MealDetails", "mealName: " + meal.getName());
                            Log.d("MealDetails", "ingredients: " + TextUtils.join(", ", meal.getIngredients()));
                            Log.d("MealDetails", "instructions: " + meal.getInstructions());
                            Log.d("MealDetails", "photoUrl: " + meal.getPhotoUrl());

                            Intent editIntent = new Intent(CreatedMealDetailActivity.this, EditMealActivity.class);
                            editIntent.putExtra("mealId", mealId);
                            editIntent.putExtra("mealName", meal.getName());
                            editIntent.putExtra("ingredients", TextUtils.join(", ", meal.getIngredients()));
                            editIntent.putExtra("instructions", meal.getInstructions());
                            editIntent.putExtra("photoUrl", meal.getPhotoUrl());
                            startActivity(editIntent);
                        });

                        // Handle share button click
                        shareMeal.setOnClickListener(v -> shareMealViaSMS(meal));
                    } else {
                        Toast.makeText(CreatedMealDetailActivity.this, "Meal data is incomplete", Toast.LENGTH_SHORT).show();
                        finish();
                    }
                } else {
                    Toast.makeText(CreatedMealDetailActivity.this, "Meal not found", Toast.LENGTH_SHORT).show();
                    finish();
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(CreatedMealDetailActivity.this, "Failed to load meal data", Toast.LENGTH_SHORT).show();
                Log.e("MealDetails", "Database error: " + error.getMessage());
                finish();
            }
        });

        // Handle delete button click
        deleteMeal.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("Delete Meal")
                    .setMessage("Are you sure you want to delete this meal?")
                    .setPositiveButton("Yes", (dialog, which) -> {
                        databaseReference.removeValue().addOnCompleteListener(task -> {
                            if (task.isSuccessful()) {
                                Toast.makeText(this, "Meal deleted successfully", Toast.LENGTH_SHORT).show();
                                finish(); // Close the activity
                            } else {
                                Toast.makeText(this, "Failed to delete meal", Toast.LENGTH_SHORT).show();
                            }
                        });
                    })
                    .setNegativeButton("No", null)
                    .show();
        });
    }

    // Function to share meal details via SMS
    private void shareMealViaSMS(Meal meal) {
        String mealDetails = "grocery list!\n" +
                "Name: " + meal.getName() + "\n" +
                "Ingredients: " + TextUtils.join(", ", meal.getIngredients());

        Intent sendIntent = new Intent(Intent.ACTION_VIEW);
        sendIntent.setData(Uri.parse("sms:"));  // Initiates SMS app
        sendIntent.putExtra("sms_body", mealDetails);  // Passes the meal details as the body of the message
        startActivity(sendIntent);
    }
}
