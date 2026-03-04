package model;

import java.io.Serializable;

public class Food implements Serializable {
    private String itemName;
    private int quantity;
    private double price;
    public Food(String itemName, int quantity, double pricePerUnit) {
        this.itemName = itemName;
        this.quantity = quantity;
        this.price = quantity * pricePerUnit;
    }
    public double getPrice() {
        return price;
    }
    public String getItemName() {
        return itemName;
    }
    public int getQuantity() {
        return quantity;
    }
}
