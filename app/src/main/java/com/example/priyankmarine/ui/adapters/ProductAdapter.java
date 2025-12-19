package com.example.priyankmarine.ui.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.example.priyankmarine.R;
import com.example.priyankmarine.model.Product;
import java.util.List;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ProductViewHolder> {

    private List<Product> productList;
    private OnProductClickListener listener; // The listener variable

    // 1. The Interface (This tells the activity what to expect)
    public interface OnProductClickListener {
        void onProductClick(Product product);
    }

    // 2. Updated Constructor (Now accepts the listener)
    public ProductAdapter(List<Product> productList, OnProductClickListener listener) {
        this.productList = productList;
        this.listener = listener;
    }

    // Constructor for Admin (Optional, if you use it without listener somewhere)
    public ProductAdapter(List<Product> productList) {
        this.productList = productList;
        this.listener = null;
    }

    @NonNull
    @Override
    public ProductViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_product, parent, false);
        return new ProductViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProductViewHolder holder, int position) {
        Product product = productList.get(position);
        holder.name.setText(product.getName());
        holder.price.setText("Rs. " + product.getPrice());

        // Load image
        if (product.getImageUri() != null && !product.getImageUri().isEmpty()) {
            Glide.with(holder.itemView.getContext())
                    .load(product.getImageUri())
                    .placeholder(android.R.drawable.ic_menu_gallery)
                    .into(holder.image);
        }

        // 3. Handle the Click
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onProductClick(product);
            }
        });
    }

    @Override
    public int getItemCount() {
        return productList.size();
    }

    // Helper for Swipe functionality
    public Product getProductAt(int position) {
        return productList.get(position);
    }

    static class ProductViewHolder extends RecyclerView.ViewHolder {
        TextView name, price;
        ImageView image;

        public ProductViewHolder(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.tvProductName);
            price = itemView.findViewById(R.id.tvProductPrice);
            image = itemView.findViewById(R.id.imgProduct);
        }
    }
}