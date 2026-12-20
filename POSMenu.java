/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.posmenu;
import java.util.Scanner;

/**
 *
 * @author siyan
 */
public class POSMenu {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double total = 0;
        int choice;

        do {
            // Display menu
            System.out.println("(1) Cheeseburger     $4.99");
            System.out.println("(2) Pepsi            $2.00");
            System.out.println("(3) Chips            $0.75");
            System.out.println();
            System.out.println("Choose 1 for cheeseburger, choose 2 for Pepsi, choose 3 for chips");
            System.out.println("Enter 0 to finish:");

            choice = input.nextInt();

            // Add price based on choice
            switch (choice) {
                case 1:
                    total = total + 4.99;
                    break;

                case 2:
                    total = total + 2.00;
                    break;

                case 3:
                    total = total + 0.75;
                    break;

                case 0:
                    System.out.printf("Your total bill is $%.2f%n", total);
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 0);

        input.close();
    }
}

   
   
