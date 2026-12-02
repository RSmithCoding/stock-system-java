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

    public Product checkProduct(String name){
        if(stockItems.containsKey(name)) {
            return stockItems.get(name);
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
            System.out.println(product);
            runningTotal += product.stockValue();
        }
        System.out.println("\t\t\t\t    Total Stock Value:  £ %.2f".formatted(runningTotal));
    }

    public void reorderLevel(){
        int flag = 0;
        for(Product product : stockItems.values()) {
            if(product.levelIsLow()){
                System.out.println("%-20s x %-2d in stock - reorder level: %d".formatted(product.getName(), product.getQuantity(), product.getReorder()));
                flag++;
            }
        }
        if(flag == 0){
            System.out.println("There are no products low on stock");
        }
        else{
            System.out.println("Total number of orders needed for stock " + flag);
        }
    }

}
