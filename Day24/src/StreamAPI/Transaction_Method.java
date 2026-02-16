import java.util.*;
import java.util.stream.*;

class Trader {
    private String name;
    private String city;

    public Trader(String name, String city) {
        this.name = name;
        this.city = city;
    }

    public String getName() {
        return name;
    }

    public String getCity() {
        return city;
    }
}

class Transaction {
    private Trader trader;
    private int year;
    private int value;

    public Transaction(Trader trader, int year, int value) {
        this.trader = trader;
        this.year = year;
        this.value = value;
    }

    public Trader getTrader() {
        return trader;
    }

    public int getYear() {
        return year;
    }

    public int getValue() {
        return value;
    }

    @Override
    public String toString() {
        return trader.getName() + " | " + trader.getCity() + " | " + year + " | " + value;
    }
}
public class Transaction_Method {

    public static void main(String[] args) {

        Trader t1 = new Trader("Aman", "Delhi");
        Trader t2 = new Trader("Riya", "Mumbai");
        Trader t3 = new Trader("Karan", "Delhi");
        Trader t4 = new Trader("Neha", "Pune");

        List<Transaction> transactions = Arrays.asList(
                new Transaction(t1, 2011, 300),
                new Transaction(t2, 2012, 1000),
                new Transaction(t3, 2011, 400),
                new Transaction(t4, 2011, 200),
                new Transaction(t1, 2013, 700)
        );

        // 1. Transactions in 2011 sorted by value
        System.out.println("Transactions in 2011 sorted:");
        transactions.stream()
                .filter(t -> t.getYear() == 2011)
                .sorted(Comparator.comparing(Transaction::getValue))
                .forEach(System.out::println);

        // 2. Values from traders in Delhi
        System.out.println("\nDelhi trader transaction values:");
        transactions.stream()
                .filter(t -> t.getTrader().getCity().equals("Delhi"))
                .map(Transaction::getValue)
                .forEach(System.out::println);

        // 3. Highest value
        int maxValue = transactions.stream()
                .map(Transaction::getValue)
                .max(Integer::compare)
                .orElse(0);

        System.out.println("\nHighest value: " + maxValue);

        // 4. Smallest transaction
        System.out.println("\nSmallest transaction:");
        transactions.stream()
                .min(Comparator.comparing(Transaction::getValue))
                .ifPresent(System.out::println);
    }
}
