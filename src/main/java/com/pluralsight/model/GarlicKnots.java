package com.pluralsight.model;

import java.math.BigDecimal;

public class GarlicKnots implements OrderItem {
    private static final BigDecimal PRICE = new BigDecimal("1.50");

    public GarlicKnots() {
    }

    @Override
    public BigDecimal getPrice(){
        return PRICE;
    }

    @Override
    public String getDescription(){
        return "Garlic Knots";
    }
}
