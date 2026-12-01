package com.pluralsight.ui;

import com.pluralsight.model.Order;

import java.util.Scanner;

public class UserInterface {
    static Scanner scanner = new Scanner(System.in);
    private Order currentOrder;

    public void runHomeScreen(){
        System.out.println("----- Welcome to Tropi-Pizza! -----\n");

        while (true) {
            System.out.println("""
                    Type the number from the following options:
                    (1) New Order
                    (0) Exit""");

            System.out.println("Enter the command: ");
            int command = scanner.nextInt();
            scanner.nextLine();

            switch (command) {
                case 1 -> runOrderScreen();
                case 0 -> {
                    System.out.println("Come back soon for something tropi-licious!");
                    return;
                }
                default -> System.out.println("Invalid command, try again!");
            }
        }
    }

    public void runOrderScreen(){
        System.out.println("----- Make your order! -----");
        currentOrder = new Order();

        while (true) {
            System.out.println("""
                    (1) Add Pizza
                    (2) Add Drink
                    (3) Add Garlic Knots
                    (4) Checkout 
                    (0) Cancel Order""");

            System.out.println("Enter the command: ");
            int command = scanner.nextInt();
            scanner.nextLine();

            switch (command) {
                case 1 -> addPizza();
                case 2 -> addDrink();
                case 3 -> addGarlicKnots();
                case 4 -> checkout();
                case 0 -> {
                    currentOrder = null;
                    System.out.println("Order canceled, back to Home Screen.");
                    return;
                }
                default -> System.out.println("Invalid command, try again!");
            }
        }
    }

    private void addPizza(){
        System.out.println("TODO");
    }

    private void addDrink(){
        System.out.println("TODO");
    }

    private void addGarlicKnots(){
        System.out.println("TODO");
    }

    private void checkout(){
        System.out.println("TODO");
    }

    public static int promptForInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                // return leaves the method, so it leaves the loop too
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number, like 12.");
            }
        }
    }



}
