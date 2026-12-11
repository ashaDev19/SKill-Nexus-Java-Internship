
package miniproject.model;

public class Account {

    private String accountHolder;
    private String pin;
    private double balance;

    public Account(String accountHolder, String pin, double balance) {
        this.accountHolder = accountHolder;
        this.pin = pin;
        this.balance = balance;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public String getPin() {
        return pin;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}
