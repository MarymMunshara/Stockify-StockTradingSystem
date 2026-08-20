package service;

import model.User;
import model.Stock;
import model.Portfolio;
import model.Transaction;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileManager {

    private static final String DATA_FOLDER = "data";
    private static final String USERS_FILE = DATA_FOLDER + File.separator + "users.txt";
    private static final String STOCKS_FILE = DATA_FOLDER + File.separator + "stocks.txt";
    private static final String PORTFOLIO_FILE = DATA_FOLDER + File.separator + "portfolio.txt";
    private static final String TRANSACTIONS_FILE = DATA_FOLDER + File.separator + "transactions.txt";
    
    public static void initializeFiles() {

        File folder = new File(DATA_FOLDER);

        if (!folder.exists()) {
            folder.mkdirs();
        }

        createFileIfNotExists(USERS_FILE);
        createFileIfNotExists(STOCKS_FILE);
        createFileIfNotExists(PORTFOLIO_FILE);
        createFileIfNotExists(TRANSACTIONS_FILE);
    }

    private static void createFileIfNotExists(String filePath) {

        try {

            File file = new File(filePath);

            if (!file.exists()) {
                file.createNewFile();
            }

        } catch (IOException e) {
            System.out.println("File creation error: " + e.getMessage());
        }
    }

    public static void saveUser(User user) {

        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(USERS_FILE, true))) {

            writer.write(user.toString());
            writer.newLine();

        } catch (IOException e) {
            System.out.println("Error saving user: " + e.getMessage());
        }
    }

    public static List<User> loadUsers() {

        List<User> users = new ArrayList<>();

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(USERS_FILE))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split("\\|");

                if (parts.length == 3) {

                    String username = parts[0];
                    String password = parts[1];
                    double balance = Double.parseDouble(parts[2]);

                    users.add(
                            new User(username, password, balance)
                    );
                }
            }

        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading users: " + e.getMessage());
        }

        return users;
    }

    public static void saveStock(Stock stock) {

        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(STOCKS_FILE, true))) {

            writer.write(
                    stock.getSymbol() + "|"
                    + stock.getCompanyName() + "|"
                    + stock.getPrice() + "|"
                    + stock.getPriceChange() + "|"
                    + stock.getAvailableShares()
            );

            writer.newLine();

        } catch (IOException e) {
            System.out.println("Error saving stock: " + e.getMessage());
        }
    }

    public static List<Stock> loadStocks() {

        List<Stock> stocks = new ArrayList<>();

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(STOCKS_FILE))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split("\\|");

                if (parts.length == 5) {

                    stocks.add(
                            new Stock(
                                    parts[0],
                                    parts[1],
                                    Double.parseDouble(parts[2]),
                                    Double.parseDouble(parts[3]),
                                    Integer.parseInt(parts[4])
                            )
                    );
                }
            }

        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading stocks: " + e.getMessage());
        }

        return stocks;
    }

    public static void saveTransaction(Transaction transaction) {

        try (BufferedWriter writer =
                     new BufferedWriter(
                             new FileWriter(TRANSACTIONS_FILE, true))) {

            writer.write(transaction.toString());
            writer.newLine();

        } catch (IOException e) {
            System.out.println(
                    "Error saving transaction: "
                    + e.getMessage()
            );
        }
    }

    public static List<String> loadTransactions() {

        List<String> transactions = new ArrayList<>();

        try (BufferedReader reader =
                     new BufferedReader(
                             new FileReader(TRANSACTIONS_FILE))) {

            String line;

            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    transactions.add(line);
                }
            }

        } catch (IOException e) {
            System.out.println(
                    "Error loading transactions: "
                    + e.getMessage()
            );
        }

        return transactions;
    }

    public static void savePortfolio(Portfolio portfolio) {

        try (BufferedWriter writer =
                     new BufferedWriter(
                             new FileWriter(PORTFOLIO_FILE, true))) {

            for (var entry : portfolio.getHoldings().entrySet()) {

                writer.write(
                        portfolio.getUsername() + "|"
                        + entry.getKey() + "|"
                        + entry.getValue()
                );

                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println(
                    "Error saving portfolio: "
                    + e.getMessage()
            );
        }
    }
}