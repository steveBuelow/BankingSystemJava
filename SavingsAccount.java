package bankingsystem;

public class SavingsAccount extends Account {

    private double interestRate = 0.05;

    public SavingsAccount(double initialBalance) {
        super(initialBalance);
    }

    public void applyInterest() {
        double interest = getBalance() * interestRate;
        deposit(interest); // reuse deposit from Account
        System.out.println("Interest applied! New balance: $" + getBalance());
    }
}