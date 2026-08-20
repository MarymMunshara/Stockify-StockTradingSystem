package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {

    private String username;
    private String type;
    private String symbol;
    private int quantity;
    private double price;
    private String dateTime;

    public Transaction(String username, String type,
                       String symbol, int quantity, double price) {

        this.username = username;
        this.type = type;
        this.symbol = symbol;
        this.quantity = quantity;
        this.price = price;

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        this.dateTime =
                LocalDateTime.now().format(formatter);
    }

    public String getUsername() {
        return username;
    }

    public String getType() {
        return type;
    }

    public String getSymbol() {
        return symbol;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    public String getDateTime() {
        return dateTime;
    }

    public double getTotalAmount() {
        return quantity * price;
    }

    @Override
    public String toString() {
        return username + "|"
                + type + "|"
                + symbol + "|"
                + quantity + "|"
                + price + "|"
                + dateTime;
    }
}