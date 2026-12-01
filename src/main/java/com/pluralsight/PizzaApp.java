package com.pluralsight;

import com.pluralsight.model.*;

public class PizzaApp {
    public static void main(String[] args) {
        Order order = new Order();
        System.out.println("Empty order valid? " + order.isValid());   // expect false

        Pizza pizza = new Pizza(12, "thin");
        pizza.addTopping(new Meat("pepperoni", false));
        pizza.addTopping(new Cheese("mozzarella", true));
        pizza.addTopping(new RegularTopping("marinara", false, "sauce"));
        pizza.addTopping(new RegularTopping("onions", false, "regular"));
        pizza.setStuffedCrust(true);

        pizza.removeTopping("onions");

        order.addItem(pizza);
        order.addItem(new Drink("large", "Coke"));
        order.addItem(new GarlicKnots());

        System.out.println("Order valid? " + order.isValid());   // expect true
        System.out.println();
        System.out.println(order.getOrderDetails());
    }
}
