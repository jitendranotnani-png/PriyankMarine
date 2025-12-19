package com.example.priyankmarine.ui.main;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.priyankmarine.R;
import com.example.priyankmarine.model.CartItem;
import com.example.priyankmarine.ui.adapters.CartAdapter; // You need to create this similar to ProductAdapter
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CartActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private CartAdapter adapter;
    private List<CartItem> cartList;
    private TextView tvTotal;
    private double totalAmount = 0;
    private FirebaseFirestore db;
    private String userId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        db = FirebaseFirestore.getInstance();

        // ✅ Fix: Null check before using getUid()
        if (FirebaseAuth.getInstance().getCurrentUser() != null) {
        userId = FirebaseAuth.getInstance().getCurrentUser().getUid();
        } else {
        // Handle case where user isn't logged in (shouldn't happen here usually)
        Toast.makeText(this, "User not logged in!", Toast.LENGTH_SHORT).show();
        finish();
        return; }

        tvTotal = findViewById(R.id.tvTotal);
        recyclerView = findViewById(R.id.recyclerCart);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        cartList = new ArrayList<>();
        // Note: You must implement CartAdapter separately, similar to ProductAdapter
        adapter = new CartAdapter(cartList);
        recyclerView.setAdapter(adapter);

        loadCart();

        findViewById(R.id.btnCheckout).setOnClickListener(v -> placeOrder());
    }

    private void loadCart() {
        db.collection("cartItems").whereEqualTo("userId", userId)
                .get().addOnSuccessListener(snapshots -> {
                    cartList.clear();
                    totalAmount = 0;
                    for (DocumentSnapshot doc : snapshots) {
                        CartItem item = doc.toObject(CartItem.class);
                        item.setDocumentId(doc.getId());
                        cartList.add(item);
                        totalAmount += item.getPrice(); // Simplified calculation
                    }
                    adapter.notifyDataSetChanged();
                    tvTotal.setText(getString(R.string.total_price, String.valueOf(totalAmount)));
                });
    }

    private void placeOrder() {
        if (cartList.isEmpty()) return;

        Map<String, Object> order = new HashMap<>();
        order.put("userId", userId);
        order.put("totalAmount", totalAmount);
        order.put("status", "Placed");
        order.put("timestamp", System.currentTimeMillis());

        // 1. Save Order
        db.collection("orders").add(order).addOnSuccessListener(doc -> {
            Toast.makeText(this, "Order Placed Successfully!", Toast.LENGTH_LONG).show();
            clearCart();
        });
    }

    private void clearCart() {
        // 2. Delete all items from cartItems collection for this user
        // (For a real app, use a Batch write. For simple project, we loop)
        for (CartItem item : cartList) {
            db.collection("cartItems").document(item.getDocumentId()).delete();
        }
        cartList.clear();
        adapter.notifyDataSetChanged();
        tvTotal.setText("Total: Rs. 0");
    }
}