package com.rsmithcoding.stock;

import java.sql.SQLException;
import java.util.Scanner;

public class Main {

    private static Scanner scanner = new Scanner(System.in);

    private static String getStatus(){

        while(true){
            System.out.print("Please enter the status choose (sale/delivery or press enter for all): ");
            String userStatus = scanner.nextLine().toLowerCase().trim();
            if(userStatus.isEmpty()){
                return "all";
            }
            else if(userStatus.equals("sale") || userStatus.equals("delivery")){
                return userStatus;
            }
            else{
                System.out.println("Sorry, please enter a valid choice or press enter for all");
            }
        }
    }

    private static String getName(){
        while(true){
            System.out.print("Please enter the product name: ");
            String userName = scanner.nextLine().toLowerCase().trim();
            if(!userName.isEmpty()){
                return userName;
            }
            else{
                System.out.println("Please enter a name of the product");
            }
        }
    }

    private static double getPrice(){

        while(true){
            System.out.print("Please enter the price of the product: ");
            String textInput = scanner.nextLine().trim();
            try {
                double getPrice = Double.parseDouble(textInput);
                if (getPrice > 0) {
                    return getPrice;
                } else {
                    System.out.println("Please enter a price above 0");
                }
            }
            catch(NumberFormatException e){
                System.out.println("Please enter an amount in the following format e.g. 2.99");
            }
        }


    }

    private static int getValue(String prompt){

        while(true){
            System.out.print("Please enter the " + prompt + " value: ");
            String textInput = scanner.nextLine().trim();
            try {
                int getValue = Integer.parseInt(textInput);
                if (getValue > 0) {
                    return getValue;
                } else {
                    System.out.println("Please enter a whole number above 0");
                }
            }
            catch(NumberFormatException e){
                System.out.println("Please enter a whole number");
            }
        }
    }

    private static void sellProduct(History history, Product product, int soldAmount){

        if(product.checkStock(soldAmount)){
            product.downStock(soldAmount);
            history.addHistory("sale", product.getName(), product.getPrice(), soldAmount);
            System.out.println("Order processed and saved to history");
            if(product.levelIsLow()){
                System.out.println("Warning stock level is low");
            }
        }
        else{
            System.out.println("Sorry not enough stock only " + product.getQuantity() + " left");
        }
    }

    public static void main(String[] args) {

        History history = new History();
        Stock stock = new Stock();
        boolean running = true;

// TESTING

        Database.dbSetup();
        ProductRepository pRepo = new ProductRepository();

        try{
            System.out.println(pRepo.findByName("pens"));
            System.out.println(pRepo.findByName("apples"));
        }
        catch (SQLException e){
            System.out.println("Database error" + e.getMessage());
        }


        while(running){

            System.out.print("Please type one of the following (sell / receive / add / report / reorder / history / quit): ");
            String userChoice = scanner.nextLine().toLowerCase().trim();

            switch(userChoice){
                case "sell" -> {
                    String productName = getName();
                    Product product = stock.checkProduct(productName);
                    if(product != null){
                        int soldAmount = getValue("quantity");
                        sellProduct(history, product, soldAmount);
                    }
                }
                case "receive" -> {
                    String productName = getName();
                    Product product = stock.checkProduct(productName);
                    if(product != null){
                        int receivedAmount =  getValue("quantity");
                        product.addStock(receivedAmount);
                        history.addHistory("delivery", product.getName(), product.getPrice(), receivedAmount);
                        System.out.println(receivedAmount + " x " + product.getName() + " have been added to stock and saved in history");
                    }
                }
                case "add" -> {
                    String productName = getName();
                    double productPrice = getPrice();
                    int productQuantity = getValue("quantity");
                    int productReorder = getValue("reorder");

                    stock.addNewProduct(productName, productPrice, productQuantity, productReorder);
                }
                case "report" -> stock.report();
                case "reorder" -> stock.reorderLevel();
                case "history" -> {
                    String status = getStatus();
                    history.printHistory(status);
                }
                case "quit" -> running = false;
                default -> System.out.println("Invalid choice");
            }

        }
        scanner.close();
    }

}
