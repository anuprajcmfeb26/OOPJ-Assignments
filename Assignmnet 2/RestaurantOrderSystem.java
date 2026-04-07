/*
Question 10: Restaurant Order Management System

Create a program for restaurant management.

Requirements:S
• Display a food menu with price list.
• Let the user order multiple items.
• Use loop and switch-case for repeated ordering.
• Calculate total amount.
• Add GST of 5%.
• Print final bill.
*/

import java.util.Scanner;

public class RestaurantOrderSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;
        double total = 0;
        char more;

        do {
            // Display Menu
            System.out.println("\n===== Restaurant Menu =====");
            System.out.println("1. Burger      - Rs.120");
            System.out.println("2. Pizza       - Rs.250");
            System.out.println("3. Pasta       - Rs.180");
            System.out.println("4. Sandwich    - Rs.100");
            System.out.println("5. Cold Drink  - Rs.60");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    total += 120;
                    System.out.println("Burger added to order.");
                    break;

                case 2:
                    total += 250;
                    System.out.println("Pizza added to order.");
                    break;

                case 3:
                    total += 180;
                    System.out.println("Pasta added to order.");
                    break;

                case 4:
                    total += 100;
                    System.out.println("Sandwich added to order.");
                    break;

                case 5:
                    total += 60;
                    System.out.println("Cold Drink added to order.");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

            System.out.print("Do you want to order more items? (y/n): ");
            more = sc.next().charAt(0);

        } while (more == 'y' || more == 'Y');

        // GST calculation
        double gst = total * 0.05;
        double finalBill = total + gst;

        // Print Final Bill
        System.out.println("\n===== Final Bill =====");
        System.out.println("Total Amount : Rs." + total);
        System.out.println("GST (5%)     : Rs." + gst);
        System.out.println("Final Amount : Rs." + finalBill);

        System.out.println("Thank you for visiting!");

        sc.close();
    }
}