import java.util.*;

class Stock {
    private String symbol;
    private double price;

    public Stock(String symbol, double price) {
        this.symbol = symbol;
        this.price = price;
    }

    public String getSymbol() {
        return symbol;
    }

    public double getPrice() {
        return price;
    }
}

class Transaction {
    private String type;
    private String stock;
    private int quantity;
    private double totalAmount;

    public Transaction(String type, String stock, int quantity, double totalAmount) {
        this.type = type;
        this.stock = stock;
        this.quantity = quantity;
        this.totalAmount = totalAmount;
    }

    @Override
    public String toString() {
        return type + " | " + stock +
                " | Qty: " + quantity +
                " | Amount: $" + totalAmount;
    }
}

class User {
    private double balance;
    private Map<String, Integer> portfolio;
    private List<Transaction> transactions;

    public User(double balance) {
        this.balance = balance;
        portfolio = new HashMap<>();
        transactions = new ArrayList<>();
    }

    public double getBalance() {
        return balance;
    }

    public void buyStock(Stock stock, int quantity) {
        double cost = stock.getPrice() * quantity;

        if (cost > balance) {
            System.out.println("Insufficient funds!");
            return;
        }

        balance -= cost;

        portfolio.put(
                stock.getSymbol(),
                portfolio.getOrDefault(stock.getSymbol(), 0) + quantity);

        transactions.add(
                new Transaction("BUY",
                        stock.getSymbol(),
                        quantity,
                        cost));

        System.out.println("Stock purchased successfully.");
    }

    public void sellStock(Stock stock, int quantity) {

        int owned = portfolio.getOrDefault(stock.getSymbol(), 0);

        if (owned < quantity) {
            System.out.println("Not enough shares.");
            return;
        }

        double revenue = stock.getPrice() * quantity;
        balance += revenue;

        portfolio.put(stock.getSymbol(), owned - quantity);

        transactions.add(
                new Transaction("SELL",
                        stock.getSymbol(),
                        quantity,
                        revenue));

        System.out.println("Stock sold successfully.");
    }

    public void showPortfolio(Map<String, Stock> market) {

        System.out.println("\n===== PORTFOLIO =====");

        double totalValue = balance;

        for (String symbol : portfolio.keySet()) {

            int qty = portfolio.get(symbol);

            if (qty > 0) {
                double value = qty * market.get(symbol).getPrice();

                totalValue += value;

                System.out.println(
                        symbol + " | Shares: " + qty +
                        " | Value: $" + value);
            }
        }

        System.out.println("Cash Balance: $" + balance);
        System.out.println("Total Portfolio Value: $" + totalValue);
    }

    public void showTransactions() {

        System.out.println("\n===== TRANSACTION HISTORY =====");

        for (Transaction t : transactions) {
            System.out.println(t);
        }
    }
}

public class StockTradingPlatform {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Map<String, Stock> market = new HashMap<>();

        market.put("AAPL", new Stock("AAPL", 180));
        market.put("GOOG", new Stock("GOOG", 140));
        market.put("TSLA", new Stock("TSLA", 250));

        User user = new User(10000);

        while (true) {

            System.out.println("\n===== STOCK TRADING PLATFORM =====");
            System.out.println("1. View Market");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Transaction History");
            System.out.println("6. Exit");

            System.out.print("Choose: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\nAvailable Stocks:");

                    for (Stock stock : market.values()) {
                        System.out.println(
                                stock.getSymbol() +
                                " - $" +
                                stock.getPrice());
                    }
                    break;

                case 2:
                    System.out.print("Enter stock symbol: ");
                    String buySymbol = sc.next().toUpperCase();

                    if (!market.containsKey(buySymbol)) {
                        System.out.println("Stock not found.");
                        break;
                    }

                    System.out.print("Quantity: ");
                    int buyQty = sc.nextInt();

                    user.buyStock(market.get(buySymbol), buyQty);
                    break;

                case 3:
                    System.out.print("Enter stock symbol: ");
                    String sellSymbol = sc.next().toUpperCase();

                    if (!market.containsKey(sellSymbol)) {
                        System.out.println("Stock not found.");
                        break;
                    }

                    System.out.print("Quantity: ");
                    int sellQty = sc.nextInt();

                    user.sellStock(market.get(sellSymbol), sellQty);
                    break;

                case 4:
                    user.showPortfolio(market);
                    break;

                case 5:
                    user.showTransactions();
                    break;

                case 6:
                    System.out.println("Thank you for using the platform.");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
