package com.example.priyankmarine.model;

public class CartItem {
    String documentId; // Firestore ID for deletion
    String productName;
    double price;
    int quantity;

    public CartItem() {} // Required empty constructor

    // Getters and setters...
    public String getProductName() { return productName; }
    public double getPrice() { return price; }
    public void setDocumentId(String id) { this.documentId = id; }
    public String getDocumentId() { return documentId; }
}