
package miniproject.controller;

import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;

import miniproject.model.Account;
import miniproject.model.Transaction;

public class ATMController {

    private Account account;
    private ArrayList<Transaction> transactions;

    public ATMController() {

        account = new Account("Asha", "1234", 5000);
        transactions = new ArrayList<Transaction>();

        loadBalance();
        loadTransactions();
    }

    public boolean login(String pin) {
        return account.getPin().equals(pin);
    }

    public void deposit(double amount) {

        if (amount > 0) {

            account.setBalance(account.getBalance() + amount);

            transactions.add(new Transaction("Deposit", amount));

            saveBalance();
            saveTransactions();

            System.out.println("Amount deposited successfully!");

        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    public void withdraw(double amount) {

        if (amount <= 0) {

            System.out.println("Invalid withdrawal amount!");

        } else if (amount > account.getBalance()) {

            System.out.println("Insufficient balance!");

        } else {

            account.setBalance(account.getBalance() - amount);

            transactions.add(new Transaction("Withdrawal", amount));

            saveBalance();
            saveTransactions();

            System.out.println("Please collect your cash.");
        }
    }

    public void checkBalance() {

        System.out.println("Available Balance: Rs."
                + account.getBalance());
    }

    public void showTransactions() {

        if (transactions.isEmpty()) {

            System.out.println("No transactions available.");

        } else {

            System.out.println("\nTransaction History:");

            for (Transaction transaction : transactions) {
                transaction.displayTransaction();
            }
        }
    }

    private void saveBalance() {

        try (FileWriter writer = new FileWriter("atm_balance.txt")) {

            writer.write(String.valueOf(account.getBalance()));

        } catch (IOException e) {

            System.out.println("Error saving account balance.");
        }
    }

    private void loadBalance() {

        try {
            File file = new File("atm_balance.txt");

            if (file.exists()) {

                try (Scanner reader = new Scanner(file)) {

                    if (reader.hasNextLine()) {

                        double balance =
                                Double.parseDouble(reader.nextLine());

                        account.setBalance(balance);
                    }
                }
            }

        } catch (IOException | NumberFormatException e) {

            System.out.println("Error loading account balance.");
        }
    }

    private void saveTransactions() {

        try (BufferedWriter writer =
                new BufferedWriter(new FileWriter("transactions.txt"))) {

            for (Transaction transaction : transactions) {

                writer.write(transaction.getType() + "|"
                        + transaction.getAmount() + "|"
                        + transaction.getDateTime());

                writer.newLine();
            }

        } catch (IOException e) {

            System.out.println("Error saving transaction history.");
        }
    }

    private void loadTransactions() {

        File file = new File("transactions.txt");

        if (file.exists()) {

            try (BufferedReader reader =
                    new BufferedReader(new FileReader(file))) {

                String line;

                while ((line = reader.readLine()) != null) {

                    String[] data = line.split("\\|", 3);

                    if (data.length == 3) {

                        Transaction transaction = new Transaction(
                                data[0],
                                Double.parseDouble(data[1]),
                                data[2]);

                        transactions.add(transaction);
                    }
                }

            } catch (IOException | NumberFormatException e) {

                System.out.println("Error loading transaction history.");
            }
        }
    }
}
