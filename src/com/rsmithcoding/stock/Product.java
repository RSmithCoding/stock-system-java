package com.rsmithcoding.stock;

public class Product {
    String name;
    double price;
    int quantity;
    int reorder;

    public Product(String name, double price, int quantity, int reorder){
        this.name = name;
        this.price = price;
        this. quantity = quantity;
        this.reorder = reorder;
    }

    public void addStock(int amount){
        this.quantity += amount;
    }

    public void downStock(int amount){
        this.quantity -= amount;
    }

    public boolean checkStock(int amount){
        return this.quantity >= amount;
    }

    public boolean levelIsLow(){
        return this.quantity <= this.reorder;
    }

    public double stockValue(){
        return this.price * this.quantity;
    }

}
