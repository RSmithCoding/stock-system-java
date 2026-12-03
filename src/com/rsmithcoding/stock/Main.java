package com.rsmithcoding.stock;

import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);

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
                System.out.println("Please enter an amount in the following format £x.xxp");
            }
        }


    }

    private static int getValue(String prompt){

        while(true){
            System.out.print("Please enter the " + prompt + ": ");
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

    public static void main(String[] args) {

        boolean running = true;

        while(running){

            System.out.print("Please type on of the following (sell / receive / add / report / reorder / history / quit): ");
            String userChoice = scanner.nextLine().toLowerCase().trim();

            switch(userChoice){
                case "sell" -> getStatus();
                case "receive" -> running = false;
                case "add" -> running = false;
                case "report" -> running = false;
                case "reorder" -> running = false;
                case "history" -> running = false;
                case "quit" -> running = false;
            }
        }
        scanner.close();
    }

}
