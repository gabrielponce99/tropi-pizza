package com.pluralsight.model;

import java.math.BigDecimal;

public class RegularTopping extends Topping {
    private String category;

    public RegularTopping(String name, boolean extra, String category) {
        super(name, extra);
        this.category = category;
    }

    public String getCategory() {
        return category;
    }

    @Override
    public BigDecimal getPrice(int size) {
        return BigDecimal.ZERO;
    }
}
