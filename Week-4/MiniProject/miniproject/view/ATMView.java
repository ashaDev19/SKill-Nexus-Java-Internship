
package miniproject.view;

import java.util.Scanner;
import miniproject.controller.ATMController;

public class ATMView {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ATMController atm = new ATMController();

        System.out.println("================================");
        System.out.println("       WELCOME TO ATM");
        System.out.println("================================");

        System.out.print("Enter your PIN: ");
        String pin = sc.nextLine();

        if (atm.login(pin)) {

            System.out.println("\nLogin Successful!");

            int choice;

            do {

                System.out.println("\n------ ATM MENU ------");
                System.out.println("1. Withdraw");
                System.out.println("2. Deposit");
                System.out.println("3. Check Balance");
                System.out.println("4. Transaction History");
                System.out.println("5. Exit");

                System.out.print("Enter your choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        System.out.print("Enter withdrawal amount: ");
                        double withdrawAmount = sc.nextDouble();
                        atm.withdraw(withdrawAmount);
                        break;

                    case 2:
                        System.out.print("Enter deposit amount: ");
                        double depositAmount = sc.nextDouble();
                        atm.deposit(depositAmount);
                        break;

                    case 3:
                        atm.checkBalance();
                        break;

                    case 4:
                        atm.showTransactions();
                        break;

                    case 5:
                        System.out.println("Thank you for using ATM!");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } while (choice != 5);

        } else {

            System.out.println("Invalid PIN! Access Denied.");
        }

        sc.close();
    }
}