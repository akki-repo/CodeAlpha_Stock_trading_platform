import java.util.*;
import java.io.*;

// Stock Class
class Stock {
    String name;
    double price;

    Stock(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

// User Class
class User {
    String name;
    double balance;
    HashMap<String, Integer> portfolio = new HashMap<>();

    User(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }

    void buyStock(Stock stock, int quantity) {
        double cost = stock.price * quantity;

        if (balance >= cost) {
            balance -= cost;
            portfolio.put(stock.name,
                    portfolio.getOrDefault(stock.name, 0) + quantity);

            saveTransaction("BUY", stock.name, quantity);

            System.out.println("Stock Purchased Successfully!");
        } else {
            System.out.println("Insufficient Balance!");
        }
    }

    void sellStock(Stock stock, int quantity) {
        int owned = portfolio.getOrDefault(stock.name, 0);

        if (owned >= quantity) {
            balance += stock.price * quantity;
            portfolio.put(stock.name, owned - quantity);

            saveTransaction("SELL", stock.name, quantity);

            System.out.println("Stock Sold Successfully!");
        } else {
            System.out.println("Not Enough Shares!");
        }
    }

    void showPortfolio() {
        System.out.println("\n----- Portfolio -----");
        for (String stock : portfolio.keySet()) {
            System.out.println(stock + " : " + portfolio.get(stock) + " shares");
        }
        System.out.println("Balance : ₹" + balance);
    }

    void saveTransaction(String type, String stock, int qty) {
        try {
            FileWriter fw = new FileWriter("transactions.txt", true);
            fw.write(type + " " + stock + " " + qty + "\n");
            fw.close();
        } catch (Exception e) {
            System.out.println("File Error");
        }
    }
}

// Main Class
public class Stock_Trading_Platform {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Stock tcs = new Stock("TCS", 3500);
        Stock infy = new Stock("INFY", 1500);
        Stock reliance = new Stock("RELIANCE", 2500);

        User user = new User("Rahul", 100000);

        while (true) {
            System.out.println("\n--- STOCK TRADING PLATFORM ---");
            System.out.println("1. View Market Data");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\nMarket Data");
                    System.out.println("TCS : ₹" + tcs.price);
                    System.out.println("INFY : ₹" + infy.price);
                    System.out.println("RELIANCE : ₹" + reliance.price);
                    break;

                case 2:
                    System.out.print("Enter Stock (TCS/INFY/RELIANCE): ");
                    String buyStock = sc.next();

                    System.out.print("Quantity: ");
                    int buyQty = sc.nextInt();

                    if (buyStock.equalsIgnoreCase("TCS"))
                        user.buyStock(tcs, buyQty);
                    else if (buyStock.equalsIgnoreCase("INFY"))
                        user.buyStock(infy, buyQty);
                    else if (buyStock.equalsIgnoreCase("RELIANCE"))
                        user.buyStock(reliance, buyQty);
                    break;

                case 3:
                    System.out.print("Enter Stock (TCS/INFY/RELIANCE): ");
                    String sellStock = sc.next();

                    System.out.print("Quantity: ");
                    int sellQty = sc.nextInt();

                    if (sellStock.equalsIgnoreCase("TCS"))
                        user.sellStock(tcs, sellQty);
                    else if (sellStock.equalsIgnoreCase("INFY"))
                        user.sellStock(infy, sellQty);
                    else if (sellStock.equalsIgnoreCase("RELIANCE"))
                        user.sellStock(reliance, sellQty);
                    break;

                case 4:
                    user.showPortfolio();
                    break;

                case 5:
                    System.out.println("Thank You!");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}