package com.rsmithcoding.stock;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class History {

    private HistoryRepository repository = new HistoryRepository();

    public void addHistory(String status, String name, double price, int quantity) throws SQLException {
        repository.addHistoryItem(new HistoryItem(status, name, price, quantity));
    }

    public void printHistory(String status) throws SQLException {
        List<HistoryItem> statusMatch = new ArrayList<>();

        for(HistoryItem item : repository.findAll()) {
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
    public double grandTotal(String status) throws SQLException {
        double total = 0;
        for(HistoryItem item : repository.findAll()) {
            if (status.equals("all") || item.getStatus().equals(status)) {
                total += item.lineTotal();
            }

        }
        return total;
    }


}





