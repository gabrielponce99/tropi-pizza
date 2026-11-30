package com.pluralsight.model;

import java.math.BigDecimal;

public interface OrderItem {
    public BigDecimal getPrice();

    public String getDescription();
}
