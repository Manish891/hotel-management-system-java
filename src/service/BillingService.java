package service;

import model.Food;
import model.Room;

public class BillingService {
    public void generateBill(Room room) {
        double total = room.getRoomPrice();
        System.out.println("\n---BILL---");
        System.out.println("Room Change: " +room.getRoomPrice());
        System.out.println("Food Changes:");
        for (Food food : room.getFoodOrders()) {
            System.out.println(food.getItemName() +
                    " x " + food.getQuantity() +
                    " = " + food.getPrice());
            total += food.getPrice();
        }
        System.out.println("Total: " + total);
    }
}
