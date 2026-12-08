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

    public HistoryItem(LocalDateTime date, String status, String name, double price, int quantity){
        this.date = date;
        this.status = status;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        String formattedDate = date.format(formatter);
        return "%-18s %-10s %-20s £%-6.2f %-3d £%.2f".formatted(formattedDate, this.status, this.name, this.price, this.quantity, lineTotal());
    }

    public double lineTotal(){
        return (this.price * this.quantity);
    }

    public LocalDateTime getDate() {
        return this.date;
    }

    public String getStatus() {
        return status;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }
}
