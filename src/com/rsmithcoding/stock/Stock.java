package com.rsmithcoding.stock;

import java.util.HashMap;
import java.util.Map;

public class Stock {
    private Map<String, Product> stockItems;

    public Stock(){
        stockItems = new HashMap<>();
        stockItems.put("pens", new Product("pens",0.80,50,20));
        stockItems.put("notebooks", new Product("notebooks",2.50,15,10));
        stockItems.put("staplers", new Product("staplers",6.00,4,5));

    }

    public String checkProduct(String name){
        if(stockItems.containsKey(name)) {
            return stockItems.get(name).toString();
        }
        else{
            System.out.println("Sorry " + name + " name is not an item that is in stock");
            return null;
        }
    }

    public void addNewProduct(String name, double price, int quantity, int reorder){
        this.stockItems.put(name, new Product(name, price, quantity, reorder));
        System.out.println(name + " has been added to stock");
    }

    public void report(){
        double runningTotal = 0.00;
        System.out.println("Name\t\t     Price\tQuantity     Reorder Level     Stock Value");
        for(Product product : stockItems.values()) {
            System.out.println("%-20s £ %-12.2f %-14d %-14d £ %.2f".formatted(product.name, product.price, product.quantity, product.reorder, product.stockValue()));
            runningTotal += product.stockValue();
        }
        System.out.println("\t\t\t\t    Total Stock Value:  £ %.2f".formatted(runningTotal));
    }
}
