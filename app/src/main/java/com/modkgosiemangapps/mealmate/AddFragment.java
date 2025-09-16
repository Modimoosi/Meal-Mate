package com.modkgosiemangapps.mealmate;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import java.util.Map;
import java.util.HashMap;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.ValueEventListener;

import java.util.Arrays;
import java.util.List;

public class AddFragment extends Fragment {

    private DatabaseReference dbRef;
    private EditText mealNameInput, ingredientsInput, instructionsInput;
    private ImageView mealImageView;
    private Uri imageUri;

    private Button uploadImageButton, saveMealButton;
    private static final int PICK_IMAGE_REQUEST = 1;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_add, container, false);

        // Initialize Firebase reference
        String userId = FirebaseAuth.getInstance().getCurrentUser().getUid();
        dbRef = FirebaseDatabase.getInstance().getReference("Users").child(userId);


        // Initialize views from XML
        mealNameInput = view.findViewById(R.id.meal_name_input);
        ingredientsInput = view.findViewById(R.id.ingredients_input);
        instructionsInput = view.findViewById(R.id.instructions_input);
        mealImageView = view.findViewById(R.id.meal_image_view);
        uploadImageButton = view.findViewById(R.id.upload_image_button);
        saveMealButton = view.findViewById(R.id.save_meal_button);

        // Set up the image upload button click listener
        uploadImageButton.setOnClickListener(v -> openFileChooser());

        // Set up the save meal button click listener
        saveMealButton.setOnClickListener(v -> saveMeal());

        return view;
    }

    private void openFileChooser() {
        Intent intent = new Intent();
        intent.setType("image/*");
        intent.setAction(Intent.ACTION_GET_CONTENT);
        startActivityForResult(intent, PICK_IMAGE_REQUEST);
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == PICK_IMAGE_REQUEST && resultCode == getActivity().RESULT_OK && data != null && data.getData() != null) {
            imageUri = data.getData();
            mealImageView.setImageURI(imageUri);  // Display the selected image
        }
    }

    private void saveMeal() {
        String mealName = mealNameInput.getText().toString();
        String ingredientsText = ingredientsInput.getText().toString();
        String instructions = instructionsInput.getText().toString();

        if (TextUtils.isEmpty(mealName) || TextUtils.isEmpty(ingredientsText) || TextUtils.isEmpty(instructions)) {
            Toast.makeText(getContext(), "Please fill in all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        List<String> ingredients = Arrays.asList(ingredientsText.split(","));
        String mealId = dbRef.child("meals").push().getKey();
        String photoUrl = imageUri != null ? imageUri.toString() : "https://placeholder.com/photo.jpg";
        Meal meal = new Meal(mealId, mealName, ingredients, instructions, photoUrl);

        // Save the meal under the user's meals node
        dbRef.child("meals").child(mealId).setValue(meal).addOnCompleteListener(task -> {
            if (task.isSuccessful()) {
                Toast.makeText(getContext(), "Meal saved successfully!", Toast.LENGTH_SHORT).show();
                clearFields();
            } else {
                Toast.makeText(getContext(), "Failed to save meal", Toast.LENGTH_SHORT).show();
            }
        });
    }


    private void clearFields() {
        mealNameInput.setText("");
        ingredientsInput.setText("");
        instructionsInput.setText("");
        mealImageView.setImageURI(null);
    }
}
