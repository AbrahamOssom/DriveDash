package com.example.car_r;

/**
 * DO NOT add any Activity code (onCreate, etc.) here.
 * This class is only for holding car data.
 */
public class Car {
    private String name;
    private String price;
    private int imageResource;

    public Car(String name, String price, int imageResource) {
        this.name = name;
        this.price = price;
        this.imageResource = imageResource;
    }

    public String getName() {
        return name;
    }

    public String getPrice() {
        return price;
    }

    public int getImageResource() {
        return imageResource;
    }
}