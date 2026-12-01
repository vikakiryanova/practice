package com.example.plant_shop_practice;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

public class CartManager {
    public static List<Plant> cartItems = new ArrayList<>();

    public static List<Plant> getCart(Context context) {
        return cartItems;
    }

    public static void saveCart(Context context, List<Plant> cart) {
        cartItems = cart;
    }
    public static void addToCart(Plant plant) {
        cartItems.add(plant);
    }
}