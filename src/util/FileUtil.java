package util;

import data.HotelData;

import java.io.*;

public class FileUtil {
    private static final String FILE_NAME = "hotel_backup.dat";
    public static void save(HotelData data) {
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream(FILE_NAME))){
            oos.writeObject(data);
        } catch (Exception e) {
            System.out.println("Error saving data.");
        }
    }
    public static HotelData load() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return new HotelData();
        try (ObjectInputStream ois =
                     new ObjectInputStream(new FileInputStream(file))){
            return (HotelData) ois.readObject();
        } catch (Exception e) {
            return new HotelData();
        }
    }
}
