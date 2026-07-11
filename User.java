import java.util.ArrayList;
import java.util.HashMap;

public class User{

    private String name;
    private double balance;

    private HashMap<String, Integer> portfolio;
    private ArrayList<Transaction> history;

    public User(String name, double balance) {
        this.name = name;
        this.balance = balance;
        portfolio = new HashMap<>();
        history = new ArrayList<>();
    }

    public void buyStock(Stock stock, int qty) {

        double cost = stock.getPrice() * qty;

        if (cost > balance) {
            System.out.println("Insufficient Balance.");
            return;
        }

        balance -= cost;

        portfolio.put(stock.getSymbol(),
                portfolio.getOrDefault(stock.getSymbol(), 0) + qty);

        history.add(new Transaction(stock.getSymbol(), qty, "BUY"));

        System.out.println("Stock Purchased Successfully.");
    }

    public void sellStock(Stock stock, int qty) {

        int owned = portfolio.getOrDefault(stock.getSymbol(), 0);

        if (owned < qty) {
            System.out.println("Not enough shares.");
            return;
        }

        balance += stock.getPrice() * qty;

        portfolio.put(stock.getSymbol(), owned - qty);

        history.add(new Transaction(stock.getSymbol(), qty, "SELL"));

        System.out.println("Stock Sold Successfully.");
    }

    public void showPortfolio() {
        System.out.println("\nUser : " + name);
        System.out.println("\nPortfolio");

        for (String s : portfolio.keySet()) {
            System.out.println(s + " : " + portfolio.get(s) + " shares");
        }

        System.out.println("Balance : " + balance);
    }

    public void showHistory() {

        System.out.println("\nTransaction History");

        for (Transaction t : history)
            t.display();
    }
}