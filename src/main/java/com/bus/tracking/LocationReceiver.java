package com.bus.tracking;
import java.util.Scanner;

public class LocationReceiver {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Paste your location link here:");
        String locationLink = scanner.nextLine();

        // Extract latitude and longitude
        String[] parts = locationLink.split("@");
        if (parts.length > 1) {
            String[] coords = parts[1].split(",");
            String latitude = coords[0];
            String longitude = coords[1];
            System.out.println("Latitude: " + latitude);
            System.out.println("Longitude: " + longitude);
        } else {
            System.out.println("Invalid link!");
        }
    }
}