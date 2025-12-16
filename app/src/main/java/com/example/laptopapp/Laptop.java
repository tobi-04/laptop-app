package com.example.laptopapp;

import java.io.Serializable;

public class Laptop implements Serializable {
    private int id;
    private String name;
    private String os;
    private String screenSize;
    private String color;
    private boolean isTouch;
    private double weight;
    private String manufacturer;

    public Laptop() {
    }

    public Laptop(int id, String name, String os, String screenSize, String color, boolean isTouch, double weight,
            String manufacturer) {
        this.id = id;
        this.name = name;
        this.os = os;
        this.screenSize = screenSize;
        this.color = color;
        this.isTouch = isTouch;
        this.weight = weight;
        this.manufacturer = manufacturer;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getOs() {
        return os;
    }

    public void setOs(String os) {
        this.os = os;
    }

    public String getScreenSize() {
        return screenSize;
    }

    public void setScreenSize(String screenSize) {
        this.screenSize = screenSize;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public boolean isTouch() {
        return isTouch;
    }

    public void setTouch(boolean touch) {
        isTouch = touch;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }
}
