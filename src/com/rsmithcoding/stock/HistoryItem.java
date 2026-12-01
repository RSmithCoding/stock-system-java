package com.rsmithcoding.stock;

import java.time.LocalDate;

public class HistoryItem {
    LocalDate date = LocalDate.now();
    String status;
    String name;
    double price;
    int quantity;

    public HistoryItem(LocalDate date, String status, String name, double price, int quantity) {
        this.date = date;
        this.status = status;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }
}
