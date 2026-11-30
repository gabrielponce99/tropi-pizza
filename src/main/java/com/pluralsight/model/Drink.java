package com.pluralsight.model;

import java.math.BigDecimal;

public class Drink implements OrderItem {
    private static final String SMALL = "small";
    private static final String MEDIUM = "medium";
    private static final String LARGE = "large";
    private static final BigDecimal SMALL_PRICE = new BigDecimal("2.00");
    private static final BigDecimal MEDIUM_PRICE = new BigDecimal("2.50");
    private static final BigDecimal LARGE_PRICE = new BigDecimal("3.00");
    private String size;
    private String flavor;

    private boolean isValidSize (String size) {
        return SMALL.equalsIgnoreCase(size) || MEDIUM.equalsIgnoreCase(size) || LARGE.equalsIgnoreCase(size);
    }

    public Drink(String size, String flavor) {
        if (!isValidSize(size)) {
            throw new IllegalArgumentException("Invalid drink size: " + size);
        }
        this.size = size.toLowerCase();
        this.flavor = flavor;
    }

    public String getSize() {
        return size;
    }

    public String getFlavor() {
        return flavor;
    }

    @Override
    public BigDecimal getPrice(){
        switch (size) {
            case "small" -> {
                return SMALL_PRICE;
            }
            case "medium" -> {
                return MEDIUM_PRICE;
            }
            case "large" -> {
                return LARGE_PRICE;
            }
            default -> throw new IllegalArgumentException("Invalid drink size: " + size);
        }
    }

    @Override
    public String getDescription(){
        return size + " " + flavor;
    }
}
