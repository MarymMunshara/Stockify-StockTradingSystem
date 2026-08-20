package model;

import java.util.HashMap;
import java.util.Map;

public class Portfolio {

    private String username;
    private Map<String, Integer> holdings;

    public Portfolio(String username) {
        this.username = username;
        this.holdings = new HashMap<>();
    }

    public String getUsername() {
        return username;
    }

    public Map<String, Integer> getHoldings() {
        return holdings;
    }

    public void addShares(String symbol, int quantity) {
        int current = holdings.getOrDefault(symbol, 0);
        holdings.put(symbol, current + quantity);
    }

    public boolean removeShares(String symbol, int quantity) {

        int current = holdings.getOrDefault(symbol, 0);

        if (quantity <= 0 || current < quantity) {
            return false;
        }

        if (current == quantity) {
            holdings.remove(symbol);
        } else {
            holdings.put(symbol, current - quantity);
        }

        return true;
    }

    public int getShares(String symbol) {
        return holdings.getOrDefault(symbol, 0);
    }

    public void displayPortfolio() {

        System.out.println("\n===== PORTFOLIO =====");

        if (holdings.isEmpty()) {
            System.out.println("No stocks owned.");
            return;
        }

        for (Map.Entry<String, Integer> entry : holdings.entrySet()) {
            System.out.println(
                    entry.getKey() + " : "
                    + entry.getValue() + " shares"
            );
        }
    }
}