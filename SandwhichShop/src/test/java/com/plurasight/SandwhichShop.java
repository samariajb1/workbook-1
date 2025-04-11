package com.plurasight;

import java.util.Scanner;

public class SandwhichShop {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        float regularSize = 5.45f;
        float largeSize = 8.95f;
        float loadedRegular = 1.00f;
        float loadedLarge = 1.75f;

        System.out.println("HELLO! Welcome to MARIA'S SANDWHICH-SHOPPE");

        System.out.println("What Size Bread?  " + " 1 for Regular or 2 for Large? ");
        int option = input.nextInt();
        input.nextLine();

        float base =0f;

        if (option == 1) {
            base = regularSize;
        } else if (option == 2) {
            base = largeSize;
        } else {
            System.out.println("Please choose a correct option, 1 or 2; Please restart the app;");
        }

        System.out.println(" Would you like your sandwhich loaded? " + ("Yes or NO? "));
        String loadedOption = input.nextLine().toLowerCase();

        if (loadedOption.equals("yes")) {
            if (option == 1) {
                base += loadedRegular;
            } else if (option == 2) {
                base += loadedLarge;
            }
            System.out.println("Alright! We'll load it up for you.");

        } else if (loadedOption.equals("no")) {
            System.out.println("No problem, we'll keep it simple.");
            } else {
            System.out.println("Invalid choice, assuming 'no'.");
        }

        System.out.println("Please enter your age for a discount:");
        int age = input.nextInt();

        double discount = 0.0;

        if (age <= 17) {
            discount = 0.10;
        } else if (age >= 65) {
            discount = 0.20;
        }

        double total = base * (1 - discount);

        System.out.printf("Your total is: $%.2f", base * (1-discount));

        input.close();


    }
}












