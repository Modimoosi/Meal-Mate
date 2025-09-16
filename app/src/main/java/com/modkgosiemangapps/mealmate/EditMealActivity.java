package com.modkgosiemangapps.mealmate;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.Arrays;
import java.util.List;

public class EditMealActivity extends AppCompatActivity {

    private EditText editMealName, editMealIngredients, editMealInstructions;
    private ImageView editMealImage;
    private Button saveChangesButton;
    private String mealId, photoUrl;
    private DatabaseReference dbRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_meal);

        // Find views
        editMealName = findViewById(R.id.edit_meal_name);
        editMealIngredients = findViewById(R.id.edit_meal_ingredients);
        editMealInstructions = findViewById(R.id.edit_meal_instructions);
        editMealImage = findViewById(R.id.edit_meal_image);
        saveChangesButton = findViewById(R.id.save_changes_button);

        // Get meal data from intent
        Intent intent = getIntent();
        mealId = intent.getStringExtra("mealId");
        String mealName = intent.getStringExtra("mealName");
        String ingredients = intent.getStringExtra("ingredients");
        String instructions = intent.getStringExtra("instructions");
        photoUrl = intent.getStringExtra("photoUrl");

        // Log received intent data for debugging
        Log.d("EditMealActivity", "mealId: " + mealId);
        Log.d("EditMealActivity", "mealName: " + mealName);
        Log.d("EditMealActivity", "ingredients: " + ingredients);
        Log.d("EditMealActivity", "instructions: " + instructions);
        Log.d("EditMealActivity", "photoUrl: " + photoUrl);

        // Validate received data
        if (mealId == null || mealName == null || ingredients == null || instructions == null || photoUrl == null) {
            Toast.makeText(this, "Error loading meal data!", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // Set initial values
        editMealName.setText(mealName);
        editMealIngredients.setText(ingredients);
        editMealInstructions.setText(instructions);

        // Load image with error handling
        Glide.with(this)
                .load(photoUrl)
                .error(R.drawable.images)  // Placeholder error image
                .into(editMealImage);

        // Initialize Firebase reference
        String userId = FirebaseAuth.getInstance().getCurrentUser().getUid();
        dbRef = FirebaseDatabase.getInstance().getReference("Users").child(userId).child("meals").child(mealId);

        // Save changes button listener
        saveChangesButton.setOnClickListener(v -> saveMealChanges());
    }

    private void saveMealChanges() {
        String updatedName = editMealName.getText().toString().trim();
        String updatedIngredients = editMealIngredients.getText().toString().trim();
        String updatedInstructions = editMealInstructions.getText().toString().trim();

        if (TextUtils.isEmpty(updatedName) || TextUtils.isEmpty(updatedIngredients) || TextUtils.isEmpty(updatedInstructions)) {
            Toast.makeText(this, "All fields are required!", Toast.LENGTH_SHORT).show();
            return;
        }

        // Convert ingredients to a list
        List<String> ingredientsList = Arrays.asList(updatedIngredients.split(","));

        // Create updated meal object
        Meal updatedMeal = new Meal(mealId, updatedName, ingredientsList, updatedInstructions, photoUrl);

        // Update the meal in Firebase
        dbRef.setValue(updatedMeal).addOnCompleteListener(task -> {
            if (task.isSuccessful()) {
                Toast.makeText(EditMealActivity.this, "Meal updated successfully!", Toast.LENGTH_SHORT).show();
                finish(); // Close the activity
            } else {
                Toast.makeText(EditMealActivity.this, "Failed to update meal!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
