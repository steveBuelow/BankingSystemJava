package bankingsystem;

import java.util.ArrayList;
import java.util.Scanner;

public class Bank {

    private ArrayList<Account> accounts = new ArrayList<>();

    public void createAccount(Scanner scan) {
        System.out.println("");
        System.out.println("Select account type: 1. Checking  2. Savings");
        int type = scan.nextInt();
        scan.nextLine();

        if (type == 1) {
            accounts.add(new Account(0));
        } else if (type == 2) {
            accounts.add(new SavingsAccount(0));
        } else {
            System.out.println("Invalid selection, account not created.");
            return;
        }

        System.out.println("Account created.");
        System.out.println("");
    }

    // View all accounts
    public void viewAccount(Scanner scan) {
        if (accounts.isEmpty()) {
            System.out.println("No accounts found. Create one first!");
            return;
        }

        System.out.println("Your accounts:");
        for (int i = 0; i < accounts.size(); i++) {
            Account acc = accounts.get(i);
            String type = (acc instanceof SavingsAccount) ? "Savings" : "Checking";
            System.out.println("Account #" + (i + 1) + " (" + type + "): Balance = $" + acc.getBalance());
        }

        System.out.println("\nType E to return to menu.");
        scan.next();
        System.out.println("");
    }

    // Deposit into an account
    public void makeDeposit(Scanner scan) {
        if (accounts.isEmpty()) {
            System.out.println("No accounts found. Create one first!");
            return;
        }

        System.out.println("Select account to deposit into:");
        for (int i = 0; i < accounts.size(); i++) {
            System.out.println("Account #" + (i + 1) + ": Balance = $" + accounts.get(i).getBalance());
        }

        int index = scan.nextInt() - 1;
        scan.nextLine();

        if (index < 0 || index >= accounts.size()) {
            System.out.println("Invalid account selection!");
            return;
        }

        System.out.println("Enter deposit amount:");
        double amount = scan.nextDouble();
        scan.nextLine();

        accounts.get(index).deposit(amount);
        System.out.println("Deposit successful. New balance: $" + accounts.get(index).getBalance());
        System.out.println("");
    }

    // Withdraw from an account
    public void makeWithdrawal(Scanner scan) {
        if (accounts.isEmpty()) {
            System.out.println("No accounts found. Create one first!");
            return;
        }

        System.out.println("Select account to withdraw from:");
        for (int i = 0; i < accounts.size(); i++) {
            System.out.println("Account #" + (i + 1) + ": Balance = $" + accounts.get(i).getBalance());
        }

        int index = scan.nextInt() - 1;
        scan.nextLine();

        if (index < 0 || index >= accounts.size()) {
            System.out.println("Invalid account selection!");
            return;
        }

        System.out.println("Enter withdrawal amount:");
        double amount = scan.nextDouble();
        scan.nextLine();

        if (amount > accounts.get(index).getBalance()) {
            System.out.println("Cannot withdraw more than the current balance!");
            return;
        }

        accounts.get(index).withdraw(amount);
        System.out.println("Withdrawal successful. New balance: $" + accounts.get(index).getBalance());
        System.out.println("");
    }

    public void applyInterestToSavings() {
        for (Account acc : accounts) {
            if (acc instanceof SavingsAccount) {
                ((SavingsAccount) acc).applyInterest();
            }
        }
    }
}