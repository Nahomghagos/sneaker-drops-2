package com.pluralsight.sneakerdrops2.model;

import java.math.BigDecimal;

public class Sneaker {
    private int sneakerID;
    private String brand;
    private String model;
    private BigDecimal price;

public Sneaker () {
}

    public int getSneakerID() {
        return sneakerID;
    }

    public void setSneakerID(int sneakerID) {
        this.sneakerID = sneakerID;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Sneaker(int sneakerID, String brand, String model, BigDecimal price) {
        this.sneakerID = sneakerID;
        this.brand = brand;
        this.model = model;
        this.price = price;
    }

}
