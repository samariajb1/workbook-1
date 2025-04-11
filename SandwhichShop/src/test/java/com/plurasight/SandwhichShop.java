package com.plurasight;

import java.util.Scanner;

public class SandwhichShop {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        float regularSize = 5.45f;
        float largeSize = 8.95f;
        System.out.print("HELLO! Welcome to MARIA'S SANDWHICH-SHOPPE");
        System.out.println("What Size Bread?  " + " 1 for Regular or 2 for Large? ");

        int option = input.nextInt();

        System.out.println("Please enter your age for a discount! ");

        int age = input.nextInt();

        float base =0f;

        if (option == 1) {
            base = regularSize;
        } else if (option == 2) {
            base = largeSize;
        } else {
            System.out.println("Please choose a correct option, 1 or 2; Please restart the app;");
        }

        double discount = 0.0;

        if (age <= 17) {
            discount = 0.10;
        } else if (age >= 65) {
            discount = 0.20;
        }

        System.out.printf("Your total is: $%.2f", base * (1-discount));


    }
}












