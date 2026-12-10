
package practice;

public class BankAccount {

    double balance = 1000;

    void deposit(double amount) {
        balance = balance + amount;
        System.out.println("Deposited: Rs. " + amount);
    }

    void withdraw(double amount) {
        if (amount <= balance) {
            balance = balance - amount;
            System.out.println("Withdrawn: Rs. " + amount);
        } else {
            System.out.println("Insufficient Balance!");
        }
    }

    void displayBalance() {
        System.out.println("Current Balance: Rs. " + balance);
    }

    public static void main(String[] args) {

        BankAccount account = new BankAccount();

        System.out.println("Initial Balance: Rs. " + account.balance);

        account.deposit(500);
        account.displayBalance();

        account.withdraw(300);
        account.displayBalance();
    }
}
