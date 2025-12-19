package com.example.priyankmarine.ui.auth;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.example.priyankmarine.R;
import com.example.priyankmarine.model.User;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

public class RegisterActivity extends AppCompatActivity {

    private FirebaseAuth auth;
    private FirebaseFirestore db;

    // UI Elements
    private EditText etName, etEmail, etPassword, etMobile, etState, etDob;
    private RadioGroup radioGroupRole;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        auth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        // Bind Views
        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        etMobile = findViewById(R.id.etMobile);
        etState = findViewById(R.id.etState);
        etDob = findViewById(R.id.etDob);
        radioGroupRole = findViewById(R.id.radioGroupRole);
        Button btnRegister = findViewById(R.id.btnRegister);

        btnRegister.setOnClickListener(v -> registerUser());
    }

    private void registerUser() {
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
        String name = etName.getText().toString().trim();
        // ... (Add basic validation here to ensure fields aren't empty)

        // 1. Create User in Firebase Authentication
        auth.createUserWithEmailAndPassword(email, password)
                .addOnSuccessListener(authResult -> {
                    // Auth success! Now save details to Firestore.
                    String uid = authResult.getUser().getUid();
                    saveUserToFirestore(uid);
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
    }

    private void saveUserToFirestore(String uid) {
        String role = ((RadioButton)findViewById(radioGroupRole.getCheckedRadioButtonId())).getText().toString().toLowerCase(); // "admin" or "customer"

        User newUser = new User(
                uid,
                etName.getText().toString(),
                etEmail.getText().toString(),
                etMobile.getText().toString(),
                etState.getText().toString(),
                etDob.getText().toString(),
                role
        );

        // 2. Save User Object to "users" collection
        db.collection("users").document(uid).set(newUser)
                .addOnSuccessListener(aVoid -> {
                    Toast.makeText(this, "Registration Successful!", Toast.LENGTH_SHORT).show();
                    finish(); // Close screen, go back to Welcome/Login
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this, "Failed to save data: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
    }
}