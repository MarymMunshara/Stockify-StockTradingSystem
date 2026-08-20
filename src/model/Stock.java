package model;

public class Stock {

    private String symbol;
    private String companyName;
    private double price;
    private double priceChange;
    private int availableShares;

   
    public Stock(String symbol, String companyName, double price,
                 double priceChange, int availableShares) {

        this.symbol = symbol;
        this.companyName = companyName;
        this.price = price;
        this.priceChange = priceChange;
        this.availableShares = availableShares;
    }

 
    public String getSymbol() {
        return symbol;
    }

    public String getCompanyName() {
        return companyName;
    }

    public double getPrice() {
        return price;
    }

    public double getPriceChange() {
        return priceChange;
    }

    public int getAvailableShares() {
        return availableShares;
    }

   
    public void setPrice(double price) {
        this.price = price;
    }

    public void setPriceChange(double priceChange) {
        this.priceChange = priceChange;
    }

    public void setAvailableShares(int availableShares) {
        this.availableShares = availableShares;
    }


    public void displayStock() {
        System.out.println("Symbol: " + symbol);
        System.out.println("Company: " + companyName);
        System.out.println("Price: $" + price);
        System.out.println("Change: " + priceChange + "%");
        System.out.println("Available Shares: " + availableShares);
    }

    @Override
    public String toString() {
        return symbol + " | " + companyName
                + " | $" + price
                + " | " + priceChange + "%";
    }
}