package service;

import model.Food;
import model.Room;

import java.util.Scanner;

public class FoodService {
    private Scanner scanner = new Scanner(System.in);
    public void orderFood(Room room) {
        System.out.println("1. Pizza - 150");
        System.out.println("2. Biryani - 250");
        System.out.println("3. FishNChips - 300");
        System.out.println("4. Frankie - 90");
        System.out.print("Choice: ");
        int choice = scanner.nextInt();
        int qty = scanner.nextInt();
        switch (choice) {
            case 1 -> room.addFood(new Food("Pizza", qty, 150));
            case 2 -> room.addFood(new Food("Biryani", qty, 250));
            case 3 -> room.addFood(new Food("FishNChips", qty, 300));
            case 4 -> room.addFood(new Food("Frankie", qty, 90));
        }
    }
}
