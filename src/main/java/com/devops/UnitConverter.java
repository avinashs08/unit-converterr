package com.devops;

import java.util.Scanner;

public class UnitConverter {

    public static double meterToKm(double value) {
        return value / 1000.0;
    }

    public static double kmToMeter(double value) {
        return value * 1000.0;
    }

    public static double kgToGram(double value) {
        return value * 1000.0;
    }

    public static double gramToKg(double value) {
        return value / 1000.0;
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("===== UNIT CONVERTER =====");
            System.out.println("1. Meter to Kilometer");
            System.out.println("2. Kilometer to Meter");
            System.out.println("3. Kilogram to Gram");
            System.out.println("4. Gram to Kilogram");
            System.out.print("Enter choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid choice. Enter a number from 1 to 4.");
                return;
            }
            int choice = sc.nextInt();

            System.out.print("Enter value: ");
            if (!sc.hasNextDouble()) {
                System.out.println("Invalid value. Enter a number.");
                return;
            }
            double value = sc.nextDouble();

            switch (choice) {
                case 1 -> System.out.println("Result: " + meterToKm(value) + " km");
                case 2 -> System.out.println("Result: " + kmToMeter(value) + " m");
                case 3 -> System.out.println("Result: " + kgToGram(value) + " g");
                case 4 -> System.out.println("Result: " + gramToKg(value) + " kg");
                default -> System.out.println("Invalid choice");
            }
        }
    }
}
