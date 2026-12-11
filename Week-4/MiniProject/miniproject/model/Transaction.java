
package miniproject.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {

    private String type;
    private double amount;
    private String dateTime;

    public Transaction(String type, double amount) {
        this.type = type;
        this.amount = amount;

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        this.dateTime = LocalDateTime.now().format(formatter);
    }

    // Constructor for loading saved transactions
    public Transaction(String type, double amount, String dateTime) {
        this.type = type;
        this.amount = amount;
        this.dateTime = dateTime;
    }

    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public String getDateTime() {
        return dateTime;
    }

    public void displayTransaction() {
        System.out.println("Type: " + type);
        System.out.println("Amount: Rs." + amount);
        System.out.println("Date & Time: " + dateTime);
        System.out.println("-------------------------");
    }
}
