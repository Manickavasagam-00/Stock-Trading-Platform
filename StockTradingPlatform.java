import java.util.ArrayList;
import java.util.Scanner;

public class StockTradingPlatform {

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
            ArrayList<Stock> market = new ArrayList<>();

            market.add(new Stock("TCS", "Tata Consultancy Services", 3600));
            market.add(new Stock("INFY", "Infosys", 1550));
            market.add(new Stock("RELI", "Reliance", 2800));
            market.add(new Stock("HDFC", "HDFC Bank", 1750));

            User user = new User("Vasu", 100000);

            while (true) {

                System.out.println("\n===== STOCK TRADING PLATFORM =====");
                System.out.println("1. View Market");
                System.out.println("2. Buy Stock");
                System.out.println("3. Sell Stock");
                System.out.println("4. View Portfolio");
                System.out.println("5. Transaction History");
                System.out.println("6. Exit");

                System.out.print("Enter Choice : ");
                int ch = sc.nextInt();

                switch (ch) {

                    case 1:

                        System.out.println("\nAvailable Stocks");

                        for (Stock s : market)
                            s.display();

                        break;

                    case 2:

                        System.out.print("Enter Stock Symbol : ");
                        String buy = sc.next();

                        System.out.print("Enter Quantity : ");
                        int bqty = sc.nextInt();

                        for (Stock s : market) {
                            if (s.getSymbol().equalsIgnoreCase(buy))
                                user.buyStock(s, bqty);
                        }

                        break;

                    case 3:

                        System.out.print("Enter Stock Symbol : ");
                        String sell = sc.next();

                        System.out.print("Enter Quantity : ");
                        int sqty = sc.nextInt();

                        for (Stock s : market) {
                            if (s.getSymbol().equalsIgnoreCase(sell))
                                user.sellStock(s, sqty);
                        }

                        break;

                    case 4:

                        user.showPortfolio();
                        break;

                    case 5:

                        user.showHistory();
                        break;

                    case 6:

                        System.out.println("Thank You");
                        System.exit(0);
                }
            }
        }
    }
}