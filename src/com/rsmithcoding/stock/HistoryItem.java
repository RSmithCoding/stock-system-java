package com.rsmithcoding.stock;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class HistoryItem {
    private LocalDateTime date = LocalDateTime.now();
    private String status;
    private String name;
    private double price;
    private int quantity;

    public HistoryItem(String status, String name, double price, int quantity) {
        this.status = status;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String formattedDate = date.format(formatter);
        return "%s %s %s %.2f %d".formatted(formattedDate, this.status, this.name, this.price, this.quantity);
    }

    public double lineTotal(){
        return (this.price * this.quantity);
    }

}
