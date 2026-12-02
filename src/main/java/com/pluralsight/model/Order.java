package com.pluralsight.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private LocalDateTime orderDateTime;
    private List<OrderItem> items;

    public Order() {
        this.orderDateTime = LocalDateTime.now();
        this.items = new ArrayList<>();
    }

    public LocalDateTime getOrderDateTime() {
        return orderDateTime;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public void addItem(OrderItem item) {
        items.add(item);
    }

    public BigDecimal getTotal() {
        BigDecimal total = BigDecimal.ZERO;

        for (OrderItem item : items) {
            total = total.add(item.getPrice());
        }
        return total;
    }

    public boolean isValid() {
        return !items.isEmpty();
    }

    public String getOrderDetails() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm a");
        String orderDetails = "Order: " + orderDateTime.format(formatter);

        for (OrderItem item : items) {
            orderDetails += "\n" + item.getDescription() + "\n   Price: $" + item.getPrice();
        }
        orderDetails += "\n" + "Total: $" + getTotal();
        return orderDetails;
    }
}
