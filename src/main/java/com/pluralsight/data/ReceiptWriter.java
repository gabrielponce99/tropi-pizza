package com.pluralsight.data;

import com.pluralsight.model.Order;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReceiptWriter {
    private static final String FOLDER = "receipts/";

    private String buildFileName() {
        LocalDateTime now = LocalDateTime.now();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");

        String currentDate = now.format(formatter);

        return FOLDER + "receipt-" + currentDate + ".txt";
    }

    public void saveReceipt(Order order) {
        String fileName = buildFileName();

        try (BufferedWriter buffWriter = new BufferedWriter(new FileWriter(fileName))) {
            buffWriter.write(order.getOrderDetails());
        } catch (IOException e) {
            System.out.println("Could not save the receipt: " + e.getMessage());
        }
    }
}
