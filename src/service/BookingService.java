package service;

import data.HotelData;
import model.DoubleRoom;
import model.Room;
import model.SingleRoom;

import java.util.Scanner;

public class BookingService {
    private HotelData data;
    private Scanner scanner = new Scanner(System.in);
    public BookingService(HotelData data) {
        this.data = data;
    }
    public void displayAvailability(Room[] rooms) {
        int count = 0;
        for (Room r : rooms) {
            if (r == null)
                count++;
        }
        System.out.println("Rooms Available: " + count);
    }
    public void bookSingle(Room[] rooms, double price) {
        for (int i = 0; i < rooms.length; i++) {
            if (rooms[i] == null) {
                System.out.print("Enter Name: ");
                String name = scanner.next();
                System.out.print("Contact: ");
                String contact = scanner.next();
                System.out.print("Gender: ");
                String gender = scanner.next();
                rooms[i] = new SingleRoom(name, contact, gender, price);
                System.out.println("Room booked at index: " + (i + 1));
                return;
            }
        }
        System.out.println("No rooms available.");
    }
    public void bookDouble(Room[] rooms, double price) {
        for (int i = 0; i < rooms.length; i++) {
            if (rooms[i] == null) {
                System.out.print("First Customer Name: ");
                String name = scanner.next();
                System.out.print("Contact: ");
                String contact = scanner.next();
                System.out.print("Gender: ");
                String gender = scanner.next();
                System.out.print("Second Customer Name: ");
                String second = scanner.next();
                rooms[i] = new DoubleRoom(name, contact, gender, second, price);
                System.out.println("Double Room booked at index " + (i + 1));
                return;
            }
        }
        System.out.println("No rooms available.");
    }
    public Room getRoom(Room[] rooms, int index) {
        return rooms[index];
    }
    public void checkout(Room[] rooms, int index) {
        if (rooms[index] == null) {
            System.out.println("Room already empty");
            return;
        }
        rooms[index] = null;
        System.out.println("Checkout successful");
    }
}
