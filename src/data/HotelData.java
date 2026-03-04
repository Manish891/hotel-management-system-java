package data;

import model.Room;

import java.io.Serializable;

public class HotelData implements Serializable {
    public Room[] luxuryDouble = new Room[10];
    public Room[] deluxeDouble = new Room[20];
    public Room[] luxurySingle = new Room[10];
    public Room[] deluxeSingle = new Room[20];
}
