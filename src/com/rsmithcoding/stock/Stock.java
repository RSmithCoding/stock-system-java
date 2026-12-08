package com.rsmithcoding.stock;

import java.sql.SQLException;

public class Stock {

    private ProductRepository repository =  new ProductRepository();

    public Product checkProduct(String name) throws SQLException {

        Product product = repository.findByName(name);

        if(product != null) {
            return product;
        }
        else{
            System.out.println("Sorry " + name + " is not an item that is in stock");
            return null;
        }
    }

    public void addNewProduct(String name, double price, int quantity, int reorder) throws SQLException {

        if (repository.findByName(name) != null) {
            System.out.println("Sorry " + name + " already exists");
            return;
        }

        repository.addProduct(new Product(name, price, quantity, reorder));
        System.out.println(name + " has been added to stock");
    }

    public void report() throws SQLException {
        double runningTotal = 0.00;
        System.out.println("\nName\t\t         Price\t      Quantity     Reorder Level     Stock Value");
        for(Product product : repository.findAll()) {
            System.out.println(product);
            runningTotal += product.stockValue();
        }
        System.out.println("\n\t\t\t\t\t\t\t\t\t\t      Total Stock Value:  £ %.2f\n".formatted(runningTotal));
    }

    public void reorderLevel() throws SQLException {
        int flag = 0;
        System.out.println();
        for(Product product : repository.findAll()) {
            if(product.levelIsLow()){
                System.out.println("%-20s x %-2d in stock - reorder level: %d".formatted(product.getName(), product.getQuantity(), product.getReorder()));
                flag++;
            }
        }
        if(flag == 0){
            System.out.println("\nThere are no products low on stock\n");
        }
        else{
            System.out.println("\nTotal number of orders needed for stock " + flag);
            System.out.println();
        }
    }
    public Product sellProduct(String name, int quantity) throws SQLException {

        Product product = checkProduct(name);

        if (product == null){
            return null;
        }

        if (product.checkStock(quantity)) {
            product.downStock(quantity);
            repository.updateQuantity(product);
            System.out.println(product.getName() + " has been successfully sold");
            if (product.levelIsLow()) {
                System.out.println("Warning stock level is low");
            }
            return product;
        }
        else{
            System.out.println("Sorry not enough stock only " + product.getQuantity() + " left");
            return null;
        }

    }
    public Product receiveProduct(String name, int quantity) throws SQLException {

        Product product = checkProduct(name);

        if (product == null){
            return null;
        }

        product.addStock(quantity);
        repository.updateQuantity(product);
        return product;
    }

}
