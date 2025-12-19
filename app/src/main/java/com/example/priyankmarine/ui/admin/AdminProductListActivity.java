package com.example.priyankmarine.ui.admin;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.priyankmarine.R;
import com.example.priyankmarine.model.Product;
import com.example.priyankmarine.ui.adapters.ProductAdapter;
import com.example.priyankmarine.ui.auth.LoginActivity;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.ArrayList;
import java.util.List;

public class AdminProductListActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ProductAdapter adapter;
    private List<Product> productList;
    private FirebaseFirestore db;
    private FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_product_list);

        // Setup Toolbar
        Toolbar toolbar = findViewById(R.id.adminToolbar);
        setSupportActionBar(toolbar);

        auth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        // Setup RecyclerView
        recyclerView = findViewById(R.id.recyclerAdminProducts);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        productList = new ArrayList<>();
        adapter = new ProductAdapter(productList); // We reuse the adapter from Day 3!
        recyclerView.setAdapter(adapter);

        // Setup Add Button
        FloatingActionButton fab = findViewById(R.id.fabAddProduct);
        fab.setOnClickListener(v -> showAddProductDialog());

        loadProducts();
    }

    private void loadProducts() {
        db.collection("products").addSnapshotListener((value, error) -> {
            if (error != null) return;

            productList.clear();
            for (DocumentSnapshot doc : value) {
                Product p = doc.toObject(Product.class);
                p.setId(doc.getId());
                productList.add(p);
            }
            adapter.notifyDataSetChanged();
        });
    }

    private void showAddProductDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View view = LayoutInflater.from(this).inflate(R.layout.dialog_add_product, null);
        builder.setView(view);

        final EditText etName = view.findViewById(R.id.etProdName);
        final EditText etPrice = view.findViewById(R.id.etProdPrice);
        final EditText etCategory = view.findViewById(R.id.etProdCategory);
        final EditText etImage = view.findViewById(R.id.etProdImage);

        builder.setPositiveButton("Add", (dialog, which) -> {
            String name = etName.getText().toString().trim();
            String priceStr = etPrice.getText().toString().trim();
            String category = etCategory.getText().toString().trim();
            String imageUri = etImage.getText().toString().trim();

            if (name.isEmpty() || priceStr.isEmpty()) {
                Toast.makeText(this, "Name and Price are required", Toast.LENGTH_SHORT).show();
                return;
            }

            double price = Double.parseDouble(priceStr);
            saveProductToFirestore(name, price, category, imageUri);
        });

        builder.setNegativeButton("Cancel", null);
        builder.show();
    }

    private void saveProductToFirestore(String name, double price, String category, String imageUri) {
        // Create a new Product object (ID is null initially)
        Product newProduct = new Product(null, name, price, category, imageUri);

        db.collection("products").add(newProduct)
                .addOnSuccessListener(documentReference -> {
                    Toast.makeText(this, "Product Added!", Toast.LENGTH_SHORT).show();
                    // The snapshot listener in loadProducts() will automatically refresh the list
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
    }

    // Add Logout Menu for Admin
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.activity_main_drawer, menu);
        // Note: You might want to create a simpler menu_admin.xml with just "Logout" later
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.nav_logout) {
            auth.signOut();
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}