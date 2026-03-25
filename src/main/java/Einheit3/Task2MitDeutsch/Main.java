package Einheit3.Task2MitDeutsch;

import java.io.FileNotFoundException;
import java.util.ArrayList;


public class Main {


    static void main() throws FileNotFoundException {

        ArrayList<Hotel> ALL_HOTELS = HotelUtility.LoadHotelsFromFile();


        ALL_HOTELS.forEach(System.out::println);
    }





    }

