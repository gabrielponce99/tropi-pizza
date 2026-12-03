package com.pluralsight.ui;

import com.pluralsight.data.ReceiptWriter;
import com.pluralsight.model.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class UserInterface {
    private static final List<String> MEATS = List.of("pepperoni", "sausage", "ham", "bacon", "chicken", "meatball");
    private static final List<String> CHEESES = List.of("mozzarella", "parmesan", "ricotta", "goat cheese", "feta");
    private static final List<String> TOPPINGS = List.of("onions", "mushrooms", "bell peppers", "olives", "tomatoes",
            "spinach", "basil", "pineapple", "anchovies");
    private static final List<String> SAUCES = List.of("marinara", "alfredo", "pesto", "bbq", "buffalo", "olive oil");
    private Scanner scanner = new Scanner(System.in);
    private Order currentOrder;
    private ReceiptWriter receiptWriter = new ReceiptWriter();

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
                System.out.println(item.getDescription() + "\n   Price: $" + item.getPrice());
            }
            System.out.println("Total: $" + currentOrder.getTotal());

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
                case 4 -> {
                    if (checkout()) {
                        return;
                    }
                }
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
        String crust = chooseCrust();
        if (crust == null) return;

        Pizza pizza = choosePizzaSize(crust);
        if (pizza == null) return;

        chooseMeats(pizza);

        chooseCheeses(pizza);

        chooseToppings(pizza);

        chooseSauces(pizza);

        chooseRedPepper(pizza);

        chooseParmesan(pizza);

        pizza.setStuffedCrust(promptForYesOrNo("Stuffed crust? (Y/N): "));

        currentOrder.addItem(pizza);
        System.out.println("Added pizza - $" + pizza.getPrice());
    }

    private void chooseParmesan(Pizza pizza) {
        if (promptForYesOrNo("Add parmesan? (Y/N): ")) {
            pizza.addTopping(new RegularTopping("parmesan (side)", false, "side"));
            System.out.println("Added: parmesan (side)");
        } else {
            System.out.println("No parmesan.");
        }
    }

    private void chooseRedPepper(Pizza pizza) {
        if (promptForYesOrNo("Add red pepper? (Y/N): ")) {
            pizza.addTopping(new RegularTopping("red pepper", false, "side"));
            System.out.println("Added: red pepper");
        } else {
            System.out.println("No red pepper.");
        }
    }

    private void chooseSauces(Pizza pizza) {
        int command;
        while (true) {
            System.out.println("----- Select the sauces of your Tropi-Pizza! -----");

            System.out.println("""
                    (1) Marinara
                    (2) Alfredo
                    (3) Pesto
                    (4) BBQ
                    (5) Buffalo
                    (6) Olive Oil
                    (0) Done""");

            command = promptForInt("Enter a command: ");
            String sauce;
            if (command == 0) {
                break;
            }

            switch (command) {
                case 1 -> sauce = "marinara";
                case 2 -> sauce = "alfredo";
                case 3 -> sauce = "pesto";
                case 4 -> sauce = "bbq";
                case 5 -> sauce = "buffalo";
                case 6 -> sauce = "olive oil";
                default -> {
                    System.out.println("Invalid sauce, try again.");
                    continue;
                }
            }

            pizza.addTopping(new RegularTopping(sauce, false, "sauce"));
            System.out.println("Added: " + sauce);
        }
    }

    private void chooseToppings(Pizza pizza) {
        int command;
        while (true) {
            System.out.println("----- Select the toppings of your Tropi-Pizza! -----");

            System.out.println("""
                    (1) Onions
                    (2) Mushrooms
                    (3) Bell Peppers
                    (4) Olives
                    (5) Tomatoes
                    (6) Spinach
                    (7) Basil
                    (8) Pineapple
                    (9) Anchovies
                    (0) Done""");

            command = promptForInt("Enter a command: ");
            String topping;
            if (command == 0) {
                break;
            }

            switch (command) {
                case 1 -> topping = "onions";
                case 2 -> topping = "mushrooms";
                case 3 -> topping = "bell peppers";
                case 4 -> topping = "olives";
                case 5 -> topping = "tomatoes";
                case 6 -> topping = "spinach";
                case 7 -> topping = "basil";
                case 8 -> topping = "pineapple";
                case 9 -> topping = "anchovies";
                default -> {
                    System.out.println("Invalid topping, try again.");
                    continue;
                }
            }

            pizza.addTopping(new RegularTopping(topping, false, "regular"));
            System.out.println("Added: " + topping);
        }
    }

    private void chooseCheeses(Pizza pizza) {
        int command;
        while (true) {
            System.out.println("----- Select the cheeses of your Tropi-Pizza! -----");

            System.out.println("""
                    (1) Mozzarella
                    (2) Parmesan
                    (3) Ricotta
                    (4) Goat Cheese
                    (5) Feta
                    (0) Done""");

            command = promptForInt("Enter a command: ");
            String cheese;
            if (command == 0) {
                break;
            }

            switch (command) {
                case 1 -> cheese = "mozzarella";
                case 2 -> cheese = "parmesan";
                case 3 -> cheese = "ricotta";
                case 4 -> cheese = "goat cheese";
                case 5 -> cheese = "feta";
                default -> {
                    System.out.println("Invalid cheese, try again.");
                    continue;
                }
            }

            boolean extra = promptForYesOrNo("Extra? (Y/N): ");
            pizza.addTopping(new Cheese(cheese, extra));
            if (extra) {
                System.out.println("Added: " + cheese + " (extra)");
            } else {
                System.out.println("Added: " + cheese);
            }
        }
    }

    private void chooseMeats(Pizza pizza) {
        while (true) {
            String meat = chooseFromList("meat", MEATS);

            if (meat == null) {
                break;
            }

            boolean extra = promptForYesOrNo("Extra? (Y/N): ");
            pizza.addTopping(new Meat(meat, extra));
            if (extra) {
                System.out.println("Added: " + meat + " (extra)");
            } else {
                System.out.println("Added: " + meat);
            }
        }
    }

    private Pizza choosePizzaSize(String crust) {
        int command;
        int size = 0;
        while (size == 0) {
            System.out.println("----- Select the size of your Tropi-Pizza! -----");

            System.out.println("""
                    (1) Personal 8"
                    (2) Medium 12"
                    (3) Large 16"
                    (0) Back""");

            command = promptForInt("Enter a command: ");

            switch (command) {
                case 1 -> size = 8;
                case 2 -> size = 12;
                case 3 -> size = 16;
                case 0 -> {
                    return null;
                }
                default -> System.out.println("Not a valid size, try again.");
            }
        }

        return new Pizza(size, crust);
    }

    private String chooseCrust() {
        String crust = null;
        int command;

        while (crust == null) {
            System.out.println("----- Select the crust of your Tropi-Pizza! -----");

            System.out.println("""
                    (1) Thin
                    (2) Regular
                    (3) Thick
                    (4) Cauliflower
                    (0) Back""");

            command = promptForInt("Enter a command: ");

            switch (command) {
                case 1 -> crust = "thin";
                case 2 -> crust = "regular";
                case 3 -> crust = "thick";
                case 4 -> crust = "cauliflower";
                case 0 -> {
                    return null;
                }
                default -> System.out.println("Not a valid crust, try again.");
            }
        }
        return crust;
    }

    private void addDrink() {
        String size = null;

        while (size == null) {
            System.out.println("----- Select the size of your drink -----");

            System.out.println("""
                    (1) Small
                    (2) Medium
                    (3) Large
                    (0) Go Back""");

            int command = promptForInt("Enter a command: ");

            switch (command) {
                case 1 -> size = "small";
                case 2 -> size = "medium";
                case 3 -> size = "large";
                case 0 -> {
                    return;
                }
                default -> System.out.println("Not a valid size, try again.");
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

    private boolean checkout() {
        if (!currentOrder.isValid()) {
            System.out.println("Your order is empty. Add a pizza, drink or garlic knots first.");
            return false;
        }

        System.out.println("----- Checkout -----");
        System.out.println(currentOrder.getOrderDetails());

        int command;
        while (true) {

            System.out.println("""
                    (1) Confirm
                    (0) Cancel""");

            command = promptForInt("Enter a command: ");

            switch (command) {
                case 1 -> {
                    receiptWriter.saveReceipt(currentOrder);
                    System.out.println("Order confirmed!");
                    return true;
                }
                case 0 -> {
                    currentOrder = null;
                    System.out.println("Order canceled, going back to Home Screen.");
                    return true;
                }
                default -> System.out.println("Invalid choice, try again.");
            }
        }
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

    private boolean promptForYesOrNo(String prompt) {
        while (true) {
            String input = promptForString(prompt);
            if ("y".equalsIgnoreCase(input)) {
                return true;
            } else if ("n".equalsIgnoreCase(input)) {
                return false;
            } else {
                System.out.println("Please type Y or N.");
            }
        }
    }

    private String chooseFromList(String title, List<String> options) {
        while (true) {
            System.out.println("----- Select the " + title + " of your Tropi-Pizza! -----");

            for (int i = 0; i < options.size(); i++) {
                System.out.println("(" + (i + 1) + ") " + options.get(i));
            }

            System.out.println("(0) Done");

            int choice = promptForInt("Enter a command: ");

            if (choice == 0) {
                return null;
            } else if (choice >= 1 && choice <= options.size()) {
                return options.get(choice - 1);
            } else {
                System.out.println("Invalid choice, try again.");
            }
        }
    }
}
