package com.rsmithcoding.stock;

public class Product {
    private String name;
    private double price;
    private int quantity;
    private int reorder;

    public Product(String name, double price, int quantity, int reorder){
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.reorder = reorder;
    }

    @Override
    public String toString(){
        return "%-20s £ %-12.2f %-14d %-14d £ %.2f".formatted(this.name, this.price, this.quantity, this.reorder, this.stockValue());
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

    public String getName(){
        return this.name;
    }

    public double getPrice(){
        return this.price;
    }
    public int getQuantity(){
        return this.quantity;
    }

    public int getReorder(){
        return this.reorder;
    }

}
