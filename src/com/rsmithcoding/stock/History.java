package com.rsmithcoding.stock;

import java.util.ArrayList;
import java.util.List;

public class History {
    private List<HistoryItem> historyItems = new ArrayList<>();


    public void addHistory(String status, String name, double price, int quantity) {
        this.historyItems.add(new HistoryItem(status, name, price, quantity));
    }

    public void printHistory(String status){
        List<HistoryItem> statusMatch = new ArrayList<>();

        for(HistoryItem item : historyItems) {
            if (status.equals("all") || item.getStatus().equals(status)) {
                statusMatch.add(item);
            }
        }
        if (!statusMatch.isEmpty()) {
            System.out.println();
            for (HistoryItem match : statusMatch) {
                System.out.println(match);
            }
            System.out.println("\n\t\t\t\t\t                              Grand Total £ %.2f\n".formatted(grandTotal(status)));
        }
        else {
            System.out.println("No history available for the selected status");
        }
    }
    public double grandTotal(String status){
        double total = 0;
        for(HistoryItem item : historyItems) {
            if (status.equals("all") || item.getStatus().equals(status)) {
                total += item.lineTotal();
            }

        }
        return total;
    }


}





