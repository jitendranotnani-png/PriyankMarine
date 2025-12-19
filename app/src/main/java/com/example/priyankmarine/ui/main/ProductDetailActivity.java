package com.example.priyankmarine.ui.main;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.bumptech.glide.Glide;
import com.example.priyankmarine.R;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.HashMap;
import java.util.Map;

public class ProductDetailActivity extends AppCompatActivity {

    private String productId, name, imageUri;
    private double price;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_detail);

        // Get Data from Intent
        productId = getIntent().getStringExtra("product_id");
        name = getIntent().getStringExtra("name");
        price = getIntent().getDoubleExtra("price", 0);
        imageUri = getIntent().getStringExtra("image");

        // Set Views
        ((TextView) findViewById(R.id.tvDetailName)).setText(name);
        ((TextView) findViewById(R.id.tvDetailPrice)).setText("Rs. " + price);
        ImageView img = findViewById(R.id.imgDetail);
        if (imageUri != null) Glide.with(this).load(imageUri).into(img);

        // Add to Cart Logic
        findViewById(R.id.btnAddCart).setOnClickListener(v -> addToCart());
    }

    private void addToCart() {
        String uid = FirebaseAuth.getInstance().getCurrentUser().getUid();
        FirebaseFirestore db = FirebaseFirestore.getInstance();

        Map<String, Object> cartItem = new HashMap<>();
        cartItem.put("userId", uid);
        cartItem.put("productId", productId);
        cartItem.put("productName", name); // Storing name here simplifies the Cart list
        cartItem.put("price", price);
        cartItem.put("quantity", 1);

        db.collection("cartItems").add(cartItem)
                .addOnSuccessListener(doc -> Toast.makeText(this, "Added to Cart!", Toast.LENGTH_SHORT).show())
                .addOnFailureListener(e -> Toast.makeText(this, "Error", Toast.LENGTH_SHORT).show());
    }
}