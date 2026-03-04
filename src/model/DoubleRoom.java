package model;

public class DoubleRoom extends Room{
    private String secondCustomer;
    private double roomPrice;
    public DoubleRoom(String name1, String contact1, String gender1, String name2, double price) {
        this.customerName =name1;
        this.contact = contact1;
        this.gender = gender1;
        this.secondCustomer = name2;
        this.roomPrice = price;
    }
    @Override
    public double getRoomPrice() {
        return roomPrice;
    }
}
