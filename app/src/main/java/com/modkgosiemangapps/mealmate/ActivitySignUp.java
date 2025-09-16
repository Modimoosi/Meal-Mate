package com.modkgosiemangapps.mealmate;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class ActivitySignUp extends AppCompatActivity {

    private FirebaseAuth mAuth;  // Firebase Auth instance
    private DatabaseReference dbRef;  // Firebase Database reference

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.signup_activity);

        mAuth = FirebaseAuth.getInstance();
        dbRef = FirebaseDatabase.getInstance().getReference("Users");

        // Bind EditText and Button from the layout XML
        EditText edtFirstName = findViewById(R.id.EnterFirstName);
        EditText edtLastName = findViewById(R.id.EnterLastName);
        EditText edtEmail = findViewById(R.id.EnterEmail);
        EditText edtPassword = findViewById(R.id.editTextTextPassword);
        EditText edtConfirmPassword = findViewById(R.id.editTextConfirmPassword);
        Button btnRegister = findViewById(R.id.ButtonRegister);

        // Set up the register button on click listener
        btnRegister.setOnClickListener(view -> {
            // Collect the input values from the user
            String firstName = edtFirstName.getText().toString();
            String lastName = edtLastName.getText().toString();
            String email = edtEmail.getText().toString();
            String password = edtPassword.getText().toString();
            String confirmPassword = edtConfirmPassword.getText().toString();

            // Check if any required field is empty
            if (TextUtils.isEmpty(firstName) || TextUtils.isEmpty(lastName) ||
                    TextUtils.isEmpty(email) || TextUtils.isEmpty(password) || TextUtils.isEmpty(confirmPassword)) {
                Toast.makeText(ActivitySignUp.this, "Please fill all fields", Toast.LENGTH_LONG).show();
                return;
            }

            // Check if passwords match
            if (!password.equals(confirmPassword)) {
                Toast.makeText(ActivitySignUp.this, "Passwords do not match", Toast.LENGTH_LONG).show();
                return;
            }

            // Create user with Firebase Auth
            mAuth.createUserWithEmailAndPassword(email, password)
                    .addOnCompleteListener(this, task -> {
                        if (task.isSuccessful()) {
                            // User registration successful
                            FirebaseUser firebaseUser = mAuth.getCurrentUser();
                            if (firebaseUser != null) {
                                String userId = firebaseUser.getUid(); // Get the user ID from Firebase Auth

                                // Create a User object to store details
                                User newUser = new User(userId, firstName, lastName, email);

                                // Store the user data in Firebase Realtime Database
                                dbRef.child(userId).setValue(newUser)
                                        .addOnCompleteListener(databaseTask -> {
                                            if (databaseTask.isSuccessful()) {
                                                // Registration and data storage successful
                                                Toast.makeText(ActivitySignUp.this, "User registered successfully!", Toast.LENGTH_SHORT).show();

                                                // Redirect to the main activity after successful registration
                                                startActivity(new Intent(ActivitySignUp.this, ActivityLogin.class));
                                                finish();  // Close the sign-up screen
                                            } else {
                                                // Handle failure
                                                Toast.makeText(ActivitySignUp.this, "Registration failed: " + databaseTask.getException().getMessage(), Toast.LENGTH_LONG).show();
                                            }
                                        });
                            }
                        } else {
                            // Handle failure
                            Toast.makeText(ActivitySignUp.this, "Registration failed: " + task.getException().getMessage(), Toast.LENGTH_LONG).show();
                        }
                    });
        });
    }
}
