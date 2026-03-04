package model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public abstract class Room implements Serializable {
    protected String customerName;
    protected String contact;
    protected String gender;
    protected List<Food> foodOrders = new ArrayList<>();
    public void addFood(Food food) {
        foodOrders.add(food);
    }
    public List<Food> getFoodOrders() {
        return foodOrders;
    }
    public abstract double getRoomPrice();
    public String getCustomerName() {
        return customerName;
    }
}
