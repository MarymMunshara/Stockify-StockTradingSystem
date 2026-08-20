package service;

import model.User;
import model.Stock;
import model.Portfolio;
import model.Transaction;

import java.util.ArrayList;
import java.util.List;

public class TradingPlatform {

    private List<User> users;
    private List<Stock> stocks;
    private List<Portfolio> portfolios;

    public TradingPlatform() {

        FileManager.initializeFiles();

        users = FileManager.loadUsers();
        stocks = FileManager.loadStocks();
        portfolios = new ArrayList<>();

        loadDefaultStocks();
    }

    private void loadDefaultStocks() {

        if (!stocks.isEmpty()) {
            return;
        }

        stocks.add(new Stock(
                "AAPL",
                "Apple Inc.",
                225.50,
                2.40,
                1000
        ));

        stocks.add(new Stock(
                "MSFT",
                "Microsoft Corp.",
                510.25,
                1.80,
                1000
        ));

        stocks.add(new Stock(
                "GOOGL",
                "Alphabet Inc.",
                202.75,
                -0.60,
                1000
        ));

        stocks.add(new Stock(
                "AMZN",
                "Amazon.com Inc.",
                231.40,
                3.10,
                1000
        ));

        stocks.add(new Stock(
                "TSLA",
                "Tesla Inc.",
                340.20,
                -1.25,
                1000
        ));

        saveDefaultStocks();
    }

    private void saveDefaultStocks() {

        for (Stock stock : stocks) {
            FileManager.saveStock(stock);
        }
    }
    
    public boolean registerUser(
            String username,
            String password,
            double initialBalance) {

        if (username == null ||
                password == null ||
                username.trim().isEmpty() ||
                password.trim().isEmpty()) {

            return false;
        }

        if (initialBalance < 100) {
            return false;
        }

        for (User user : users) {

            if (user.getUsername()
                    .equalsIgnoreCase(username)) {

                return false;
            }
        }

        User newUser = new User(
                username.trim(),
                password,
                initialBalance
        );

        users.add(newUser);

        FileManager.saveUser(newUser);

        Portfolio portfolio =
                new Portfolio(username.trim());

        portfolios.add(portfolio);

        return true;
    }

    public User login(
            String username,
            String password) {

        for (User user : users) {

            if (user.getUsername()
                    .equals(username)
                    && user.getPassword()
                    .equals(password)) {

                return user;
            }
        }

        return null;
    }

    public List<Stock> getStocks() {
        return stocks;
    }

    public Stock findStock(String symbol) {

        for (Stock stock : stocks) {

            if (stock.getSymbol()
                    .equalsIgnoreCase(symbol)) {

                return stock;
            }
        }

        return null;
    }

    public Portfolio getPortfolio(
            String username) {

        for (Portfolio portfolio : portfolios) {

            if (portfolio.getUsername()
                    .equalsIgnoreCase(username)) {

                return portfolio;
            }
        }

        Portfolio newPortfolio =
                new Portfolio(username);

        portfolios.add(newPortfolio);

        return newPortfolio;
    }

    public boolean buyStock(
            User user,
            String symbol,
            int quantity) {

        if (user == null || quantity <= 0) {
            return false;
        }

        Stock stock = findStock(symbol);

        if (stock == null) {
            return false;
        }

        if (stock.getAvailableShares()
                < quantity) {

            return false;
        }

        double totalCost =
                stock.getPrice() * quantity;

        if (user.getBalance() < totalCost) {
            return false;
        }

        user.withdraw(totalCost);

        stock.setAvailableShares(
                stock.getAvailableShares()
                        - quantity
        );

        Portfolio portfolio =
                getPortfolio(
                        user.getUsername()
                );

        portfolio.addShares(
                symbol,
                quantity
        );

        Transaction transaction =
                new Transaction(
                        user.getUsername(),
                        "BUY",
                        symbol,
                        quantity,
                        stock.getPrice()
                );

        FileManager.saveTransaction(
                transaction
        );

        return true;
    }


    public boolean sellStock(
            User user,
            String symbol,
            int quantity) {

        if (user == null || quantity <= 0) {
            return false;
        }

        Stock stock = findStock(symbol);

        if (stock == null) {
            return false;
        }

        Portfolio portfolio =
                getPortfolio(
                        user.getUsername()
                );

        int owned =
                portfolio.getShares(symbol);

        if (owned < quantity) {
            return false;
        }

        double totalAmount =
                stock.getPrice() * quantity;

        portfolio.removeShares(
                symbol,
                quantity
        );

        user.deposit(totalAmount);

        stock.setAvailableShares(
                stock.getAvailableShares()
                        + quantity
        );

        Transaction transaction =
                new Transaction(
                        user.getUsername(),
                        "SELL",
                        symbol,
                        quantity,
                        stock.getPrice()
                );

        FileManager.saveTransaction(
                transaction
        );

        return true;
    }
}