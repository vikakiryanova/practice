package com.example.plant_shop_practice;

public class Plant {
    private String name;
    private String type;
    private String description;
    private String price;
    private int imageResId;
    private float rating;
    private int quantity;

    public Plant() {
    }
    public Plant(String name, String type, String description,String price, int imageResId, float rating) {
        this.name = name;
        this.type = type;
        this.price = price;
        this.imageResId = imageResId;
        this.rating = rating;
        this.description = description;
        this.quantity = 1;
    }

    public String getName() { return name; }
    public String getType() { return type; }
    public String getDescription() { return description; }
    public String getPrice() { return price; }
    public int getImageResId() { return imageResId; }
    public float getRating() { return rating; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
