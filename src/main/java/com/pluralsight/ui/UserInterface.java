package com.pluralsight.ui;

import com.pluralsight.model.Drink;
import com.pluralsight.model.GarlicKnots;
import com.pluralsight.model.Order;
import com.pluralsight.model.OrderItem;

import java.util.Scanner;

public class UserInterface {
    private Scanner scanner = new Scanner(System.in);
    private Order currentOrder;

    public void runHomeScreen() {
        System.out.println("----- Welcome to Tropi-Pizza! -----\n");

        while (true) {
            System.out.println("""
                    Type the number from the following options:
                    (1) New Order
                    (0) Exit""");

            int command = promptForInt("Enter the command: ");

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

    public void runOrderScreen() {
        System.out.println("----- Make your order! -----");
        currentOrder = new Order();

        while (true) {
            for (OrderItem item : currentOrder.getItems()) {
                System.out.println(item.getDescription());
            }

            System.out.println("""
                    (1) Add Pizza
                    (2) Add Drink
                    (3) Add Garlic Knots
                    (4) Checkout 
                    (0) Cancel Order""");

            int command = promptForInt("Enter the command: ");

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

    private void addPizza() {

    }

    private void addDrink() {
        System.out.println("----- Select the size of your drink -----");

        System.out.println("""
                (1) Small
                (2) Medium
                (3) Large
                (0) Go Back""");

        int command = promptForInt("Enter a command: ");
        String size;

        switch (command) {
            case 1 -> size = "small";
            case 2 -> size = "medium";
            case 3 -> size = "large";
            case 0 -> {
                return;
            }
            default -> {
                System.out.println("Not a valid size, going back to your order.");
                return;
            }
        }

        String flavor = promptForString("Enter the flavor: ");
        Drink drink = new Drink(size, flavor);
        currentOrder.addItem(drink);
        System.out.println("Added: " + drink.getDescription());
    }

    private void addGarlicKnots() {
        GarlicKnots garlicKnots = new GarlicKnots();
        currentOrder.addItem(garlicKnots);
        System.out.println("Added: " + garlicKnots.getDescription());
    }

    private void checkout() {
        System.out.println("TODO");
    }

    private int promptForInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number, like 12.");
            }
        }
    }

    private String promptForString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("This can't be blank.");
            } else if (input.contains("|")) {
                System.out.println("Please don't use the | character.");
            } else {
                return input;
            }
        }
    }

}
