package Einheit3.service;

import Einheit3.model.Hotel;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class HotelImporter {

    public List<Hotel> loadHotelsFromFile() {

        List<Hotel> hotels = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(
                new FileReader("src/main/resources/hotels.txt"))) {

            String line;

            while ((line = br.readLine()) != null) {

                // Remove quotation marks
                line = line.replace("\"", "");

                // Split line into values
                String[] values = line.split(",");

                // Create Hotel object
                Hotel hotel = new Hotel();

                hotel.setId(Integer.parseInt(values[0]));
                hotel.setCategory(Integer.parseInt(values[1]));
                hotel.setName(values[2]);
                hotel.setOwner(values[3]);
                hotel.setContact(values[4]);
                hotel.setAddress(values[5]);
                hotel.setCity(values[6]);
                hotel.setCityCode(values[7]);
                hotel.setPhone(values[8]);
                hotel.setNoRooms(Integer.parseInt(values[9]));
                hotel.setNoBeds(Integer.parseInt(values[10]));

                // Add to list
                hotels.add(hotel);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return hotels;
    }
}