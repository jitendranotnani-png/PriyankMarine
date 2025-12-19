package com.example.priyankmarine.model;

public class User {
    private String uid;      // The unique ID from Firebase Auth
    private String name;
    private String email;
    private String mobile;
    private String state;    // As seen on Page 5 [cite: 71]
    private String dob;      // "dd/mm/yyyy" [cite: 74]
    private String role;     // "admin" or "customer"

    // Empty constructor is REQUIRED for Firestore to convert data back to Java objects
    public User() { }

    public User(String uid, String name, String email, String mobile, String state, String dob, String role) {
        this.uid = uid;
        this.name = name;
        this.email = email;
        this.mobile = mobile;
        this.state = state;
        this.dob = dob;
        this.role = role;
    }

    // Getters and Setters
    public String getUid() { return uid; }
    public void setUid(String uid) { this.uid = uid; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getMobile() { return mobile; }
    public void setMobile(String mobile) { this.mobile = mobile; }

    public String getState() { return state; }
    public void setState(String state) { this.state = state; }

    public String getDob() { return dob; }
    public void setDob(String dob) { this.dob = dob; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}