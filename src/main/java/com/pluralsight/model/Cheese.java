package com.pluralsight.model;

import java.math.BigDecimal;

public class Cheese extends Topping {
    private static final BigDecimal PERSONAL_PRICE = new BigDecimal("0.75");
    private static final BigDecimal MEDIUM_PRICE = new BigDecimal("1.50");
    private static final BigDecimal LARGE_PRICE = new BigDecimal("2.25");
    private static final BigDecimal PERSONAL_EXTRA = new BigDecimal("0.30");
    private static final BigDecimal MEDIUM_EXTRA = new BigDecimal("0.60");
    private static final BigDecimal LARGE_EXTRA = new BigDecimal("0.90");

    public Cheese(String name, boolean extra) {
        super(name, extra);
    }

    @Override
    public BigDecimal getPrice(int size) {
        switch (size) {
            case 8 -> {
                if (!isExtra()) {
                    return PERSONAL_PRICE;
                } else {
                    return PERSONAL_PRICE.add(PERSONAL_EXTRA);
                }
            }
            case 12 -> {
                if (!isExtra()) {
                    return MEDIUM_PRICE;
                } else {
                    return MEDIUM_PRICE.add(MEDIUM_EXTRA);
                }
            }
            case 16 -> {
                if (!isExtra()) {
                    return LARGE_PRICE;
                } else {
                    return LARGE_PRICE.add(LARGE_EXTRA);
                }
            }
            default -> throw new IllegalArgumentException("Invalid size: " + size);
        }
    }
}
