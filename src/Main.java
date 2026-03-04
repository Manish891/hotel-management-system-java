import data.HotelData;
import model.Room;
import service.BillingService;
import service.BookingService;
import service.FoodService;
import util.FileUtil;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        HotelData data = FileUtil.load();
        BookingService bookingService = new BookingService(data);
        FoodService foodService = new FoodService();
        BillingService billingService = new BillingService();
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n1 View Availability");
            System.out.println("2 Book Room");
            System.out.println("3 Order Food");
            System.out.println("4 Checkout");
            System.out.println("5 Exit");
            choice = sc.nextInt();
            switch (choice) {
                case 1 -> bookingService.displayAvailability(data.luxurySingle);
                case 2 -> {
                    System.out.println("Choose Room Type");
                    System.out.println("1 Luxury Double");
                    System.out.println("2 Deluxe Double");
                    System.out.println("3 Luxury Single");
                    System.out.println("4 Deluxe Single");
                    int type = sc.nextInt();
                    switch (type) {
                        case 1 -> bookingService.bookDouble(data.luxuryDouble, 5000);
                        case 2 -> bookingService.bookDouble(data.deluxeDouble, 4000);
                        case 3 -> bookingService.bookSingle(data.luxurySingle, 2500);
                        case 4 -> bookingService.bookSingle(data.deluxeSingle, 2200);
                    }
                }

                case 3 -> {
                    System.out.println("Room Type?");
                    int type = sc.nextInt();
                    System.out.println("Room index: ");
                    int r = sc.nextInt() - 1;
                    Room room = null;
                    switch (type) {
                        case 1 -> room = bookingService.getRoom(data.luxuryDouble, r);
                        case 2 -> room = bookingService.getRoom(data.deluxeDouble, r);
                        case 3 -> room = bookingService.getRoom(data.luxurySingle, r);
                        case 4 -> room = bookingService.getRoom(data.deluxeSingle, r);
                    }
                    foodService.orderFood(room);
                }
                case 4 -> {
                    System.out.println("Room Type?");
                    int type = sc.nextInt();
                    System.out.print("Room index: ");
                    int r = sc.nextInt() - 1;
                    Room room = null;
                    switch (type) {
                        case 1 -> bookingService.getRoom(data.luxuryDouble, r);
                        case 2 -> bookingService.getRoom(data.deluxeDouble, r);
                        case 3 -> bookingService.getRoom(data.luxurySingle, r);
                        case 4 -> bookingService.getRoom(data.deluxeSingle, r);
                    }
                    billingService.generateBill(room);
                    switch (type) {
                        case 1 -> bookingService.checkout(data.luxuryDouble, r);
                        case 2 -> bookingService.checkout(data.deluxeDouble, r);
                        case 3 -> bookingService.checkout(data.luxurySingle, r);
                        case 4 -> bookingService.checkout(data.deluxeSingle, r);
                    }
                }
            }
        } while (choice != 5);
        FileUtil.save(data);
        System.out.println("Data saved. Thank You!");
    }
}