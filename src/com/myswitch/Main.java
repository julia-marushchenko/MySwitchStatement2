/**
 *  Java program to demonstrate switch statement.
 */

package com.myswitch;

import java.util.Scanner;

/**
 *  Main class.
 */
public class Main {

    // Main method to start java program.
    public static void main(String[] args) {

        // Creating a scanner instance.
        Scanner sc = new Scanner(System.in);

        // Reading name of supermarket from console.
        String str = sc.nextLine();

        // Closing stream.
        sc.close();

        // Creating switch case.
        switch (str) {
            case "Aldi":
                System.out.println("Good for all.");
                break;
            case "Penny":
                System.out.println("First to Penny.");
                break;
            case "REWE":
                System.out.println("Your Market.");
                break;
            case "Quickly":
                System.out.println("Buy fast.");
                break;
            case "Edeka":
                System.out.println("We love Groceries");
                break;
            default: System.out.println("Coffee is always a good idea.");

        }
    }
}