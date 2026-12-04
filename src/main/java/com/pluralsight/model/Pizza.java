package com.pluralsight.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Pizza implements OrderItem {
    public static final int PERSONAL = 8;
    public static final int MEDIUM = 12;
    public static final int LARGE = 16;
    private static final BigDecimal PERSONAL_PRICE = new BigDecimal("8.50");
    private static final BigDecimal MEDIUM_PRICE = new BigDecimal("12.00");
    private static final BigDecimal LARGE_PRICE = new BigDecimal("16.50");
    private int size;
    private String crust;
    private boolean stuffedCrust;
    private List<Topping> toppings;

    private boolean isValidSize(int size) {
        return PERSONAL == size || MEDIUM == size || LARGE == size;
    }

    public Pizza(int size, String crust) {
        if (!isValidSize(size)) {
            throw new IllegalArgumentException("Invalid pizza size: " + size);
        }
        this.size = size;
        this.crust = crust;
        this.toppings = new ArrayList<>();
    }

    public int getSize() {
        return size;
    }

    public String getCrust() {
        return crust;
    }

    public boolean isStuffedCrust() {
        return stuffedCrust;
    }

    public List<Topping> getToppings() {
        return toppings;
    }

    public void setStuffedCrust(boolean stuffedCrust) {
        this.stuffedCrust = stuffedCrust;
    }

    public void addTopping(Topping topping) {
        toppings.add(topping);
    }

    public void removeTopping(String name) {
        for (Topping topping : toppings) {
            if (topping.getName().equalsIgnoreCase(name)) {
                toppings.remove(topping);
                return;
            }
        }
    }

    public BigDecimal getBasePrice() {
        switch (size) {
            case PERSONAL -> {
                return PERSONAL_PRICE;
            }
            case MEDIUM -> {
                return MEDIUM_PRICE;
            }
            case LARGE -> {
                return LARGE_PRICE;
            }
            default -> throw new IllegalArgumentException("Invalid pizza size: " + size);
        }
    }

    @Override
    public BigDecimal getPrice() {
        BigDecimal total = getBasePrice();

        for (Topping topping : toppings) {
            total = total.add(topping.getPrice(size));
        }
        return total;
    }

    @Override
    public String getDescription() {
        String description = size + "\" " + crust + " pizza" + " - $" + getBasePrice();

        if (stuffedCrust) {
            description += "\n - stuffed crust (free)";
        }

        for (Topping topping : toppings) {
            if (topping.isExtra()) {
                description += "\n - " + topping.getName() + " (extra) - $" + topping.getPrice(size);
            } else if (topping.getPrice(size).compareTo(BigDecimal.ZERO) == 0) {
                description += "\n - " + topping.getName() + " (free)";
            } else {
                description += "\n - " + topping.getName() + " - $" + topping.getPrice(size);
            }
        }
        return description;
    }
}
