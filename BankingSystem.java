package bankingsystem;

import java.util.Scanner;

public class BankingSystem {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        Bank bank = new Bank();
        boolean run = true;

        System.out.println("Welcome to the Banking System\n");

        while (run) {
            System.out.println("1. Create a new Account");
            System.out.println("2. Make a Deposit");
            System.out.println("3. Make a Withdrawal");
            System.out.println("4. View Account Information");
            System.out.println("5. Apply interest to all Savings Accounts");
            System.out.println("6. Exit");
            System.out.println("");

            int choice = -1;

            if (scan.hasNextInt()) {
                choice = scan.nextInt();
                scan.nextLine();
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scan.next();
                continue;
            }

            System.out.println("");

            switch (choice) {
                case 1 -> bank.createAccount(scan);
                case 2 -> bank.makeDeposit(scan);
                case 3 -> bank.makeWithdrawal(scan);
                case 4 -> bank.viewAccount(scan);
                case 5 -> bank.applyInterestToSavings();
                case 6 -> {
                    System.out.println("Thank you for using our Banking System!");
                    run = false;
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }

        scan.close();
        System.out.println("Goodbye!");
    }
}