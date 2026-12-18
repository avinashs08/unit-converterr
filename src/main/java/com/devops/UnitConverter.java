
package com.devops;

import java.util.Scanner;

public class UnitConverter {

    // Existing conversions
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

    // New conversions
    public static double inchesToCm(double value) {
        return value * 2.54;
    }

    public static double cmToInches(double value) {
        return value / 2.54;
    }

    public static double poundsToKg(double value) {
        return value * 0.45359237;
    }

    public static double litersToMl(double value) {
        return value * 1000.0;
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {

            System.out.println("===== UNIT CONVERTER =====");
            System.out.println("1. Meter to Kilometer");
            System.out.println("2. Kilometer to Meter");
            System.out.println("3. Kilogram to Gram");
            System.out.println("4. Gram to Kilogram");
            System.out.println("5. Inches to Centimeters");
            System.out.println("6. Centimeters to Inches");
            System.out.println("7. Pounds to Kilograms");
            System.out.println("8. Liters to Milliliters");

            System.out.print("Enter choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid choice. Enter a number from 1 to 8.");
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
                case 5 -> System.out.println("Result: " + inchesToCm(value) + " cm");
                case 6 -> System.out.println("Result: " + cmToInches(value) + " inches");
                case 7 -> System.out.println("Result: " + poundsToKg(value) + " kg");
                case 8 -> System.out.println("Result: " + litersToMl(value) + " ml");
                default -> System.out.println("Invalid choice.");
            }
        }
    }
}
