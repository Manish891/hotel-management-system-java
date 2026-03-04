package model;

public class SingleRoom extends Room{
    private double roomPrice;
    public SingleRoom(String name, String contact, String gender, double price) {
        this.customerName = name;
        this.contact = contact;
        this.gender = gender;
        this.roomPrice = price;
    }
    @Override
    public double getRoomPrice(){
        return roomPrice;
    }
}
