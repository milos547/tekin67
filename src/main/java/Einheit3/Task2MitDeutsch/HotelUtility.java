package Einheit3.Task2MitDeutsch;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class HotelUtility {
    public static ArrayList<Hotel> LoadHotelsFromFile() throws FileNotFoundException {
        ArrayList<Hotel> ALL_HOTELS = new ArrayList<Hotel>();
        String path = "src/main/resources/hotels.txt";

        Scanner sc = new Scanner(new File(path));
        sc.nextLine(); //


        while (sc.hasNextLine()) {


            String[] parts = sc.nextLine().split(",");
            //System.out.println(Arrays.toString(parts));
            //id,category,name,owner,contact,address,city,cityCode,phone,noRooms,noBeds
            //ReplaceAll more efficent
            System.out.println(parts[2].replaceAll("\"", ""));

            // Splits the ID into a ID. We need to do this because of different Datatypes


            int id = Integer.parseInt(parts[0].replaceAll("\"", ""));
            String category = parts[1].replaceAll("\"", "");
            String name = parts[2].replaceAll("\"", "");
            String owner = parts[3].replaceAll("\"", "");
            String contact = parts[4].replaceAll("\"", "");
            String address = parts[5].replaceAll("\"", "");
            String city = parts[6].replaceAll("\"", "");
            String cityCode = parts[7].replaceAll("\"", "");
            String phone = parts[8].replaceAll("\"", "");
            int noRooms = Integer.parseInt(parts[9].replaceAll("\"", ""));
            int noBeds = Integer.parseInt(parts[10].replaceAll("\"", ""));


            //Nur Hotelname als Ausgabe
            System.out.println("Only Hotel Name: " + name);


            Hotel temp = new Hotel(id, category, name, owner, contact, address, city, cityCode, phone, noRooms, noBeds);
            ALL_HOTELS.add(temp);
        }
        ALL_HOTELS.forEach(System.out::println);
        return ALL_HOTELS;
    }
}