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
}
