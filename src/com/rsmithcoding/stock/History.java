package com.rsmithcoding.stock;

import java.util.Map;

public class History {
    private Map<String, HistoryItem> historyItems;

    public History(Map<String, HistoryItem> historyItems) {
        this.historyItems = historyItems;
    }
}
