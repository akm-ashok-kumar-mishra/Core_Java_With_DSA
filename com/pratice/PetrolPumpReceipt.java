package com.pratice;

import java.util.Scanner;
import java.time.LocalDateTime;

public class PetrolPumpReceipt {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String vehicleNumber;
        String fuelType;
        double quantity;
        double rate = 0;
        double totalAmount;

        System.out.println("===== Welcome to Petrol Pump =====");

        System.out.print("Enter Vehicle Number: ");
        vehicleNumber = sc.nextLine();

        System.out.print("Enter Fuel Type (Petrol/Diesel/CNG): ");
        fuelType = sc.nextLine().toLowerCase();

        System.out.print("Enter Quantity (litres/kg): ");
        quantity = sc.nextDouble();

        // Select fuel rate
        switch (fuelType) {
            case "petrol":
                rate = 105;
                break;
            case "diesel":
                rate = 95;
                break;
            case "cng":
                rate = 75;
                break;
            default:
                System.out.println("Invalid fuel type!");
                return;
        }

        totalAmount = quantity * rate;

        // Receipt Output
        System.out.println("\n========== FUEL RECEIPT ==========");
        System.out.println("Date        : " + LocalDateTime.now());
        System.out.println("Vehicle No  : " + vehicleNumber);
        System.out.println("Fuel Type   : " + fuelType.toUpperCase());
        System.out.println("Quantity    : " + quantity + " litres/kg");
        System.out.println("Rate        : ₹" + rate + " per unit");
        System.out.println("---------------------------------");
        System.out.println("Total Amount: ₹" + totalAmount);
        System.out.println("=================================");
        System.out.println("Thank You! Visit Again ");

        sc.close();
    }
}