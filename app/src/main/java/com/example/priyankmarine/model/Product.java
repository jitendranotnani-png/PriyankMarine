package com.example.priyankmarine.model;

public class Product {
    private String id;          // Document ID in Firestore
    private String name;        // e.g., "Product X" [cite: 93]
    private double price;       // e.g., 500.0 [cite: 94]
    private String category;    // e.g., "XYZ" [cite: 87]
    private String imageUri;    // URL to the image

    // Empty constructor required for Firestore
    public Product() { }

    public Product(String id, String name, double price, String category, String imageUri) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.category = category;
        this.imageUri = imageUri;
    }

    // 3. GETTERS AND SETTERS (These fix the "Cannot resolve method" errors)
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getImageUri() { return imageUri; }
    public void setImageUri(String imageUri) { this.imageUri = imageUri; }}