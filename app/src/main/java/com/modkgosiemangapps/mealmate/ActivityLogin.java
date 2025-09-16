package com.modkgosiemangapps.mealmate;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser ;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class ActivityLogin extends AppCompatActivity {

    private EditText EditTextEmail, EditTextPassword;
    private Button ButtonLogin;
    private TextView textViewAccount, textViewSignUp;

    private FirebaseAuth mAuth; // Firebase Auth instance
    private DatabaseReference dbRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.login_activity);

        // Initialize Firebase Auth
        mAuth = FirebaseAuth.getInstance();
        dbRef = FirebaseDatabase.getInstance().getReference("Users");

        EditTextEmail = findViewById(R.id.EditTextEmail);
        EditTextPassword = findViewById(R.id.EditTextPassword);
        ButtonLogin = findViewById(R.id.ButtonLogin);
        textViewAccount = findViewById(R.id.textViewAccount);
        textViewSignUp = findViewById(R.id.textView2);

        textViewSignUp.setOnClickListener(view -> {
            Intent intent = new Intent(ActivityLogin.this, ActivitySignUp.class);
            startActivity(intent);
        });

        ButtonLogin.setOnClickListener(view -> {
            String email = EditTextEmail.getText().toString().trim();
            String password = EditTextPassword.getText().toString().trim();

            if (TextUtils.isEmpty(email) || TextUtils.isEmpty(password)) {
                Toast.makeText(ActivityLogin.this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
            } else {
                loginUser (email, password);
            }
        });
    }

    private void loginUser (String email, String password) {
        mAuth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(this, task -> {
                    if (task.isSuccessful()) {
                        // Sign in success, get user information
                        FirebaseUser  user = mAuth.getCurrentUser ();
                        if (user != null) {
                            // Check if user exists in the database
                            dbRef.child(user.getUid()).addListenerForSingleValueEvent(new ValueEventListener() {
                                @Override
                                public void onDataChange(DataSnapshot dataSnapshot) {
                                    if (dataSnapshot.exists()) {
                                        Toast.makeText(ActivityLogin.this, "Login successful!", Toast.LENGTH_SHORT).show();
                                        Intent intent = new Intent(ActivityLogin.this, MainActivity.class);
                                        startActivity(intent);
                                        finish();
                                    } else {
                                        Toast.makeText(ActivityLogin.this, "User  data not found", Toast.LENGTH_SHORT).show();
                                    }
                                }

                                @Override
                                public void onCancelled(DatabaseError databaseError) {
                                    Log.e("LoginError", "Database error: " + databaseError.getMessage());
                                    Toast.makeText(ActivityLogin.this, "Database error: " + databaseError.getMessage(), Toast.LENGTH_LONG).show();
                                }
                            });
                        }
                    } else {
                        Toast.makeText(ActivityLogin.this, "Authentication failed: " + task.getException().getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });
    }
}