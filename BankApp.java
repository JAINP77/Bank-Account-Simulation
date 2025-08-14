import java.util.ArrayList;
import java.util.List;
import java.time.LocalDateTime;

// Account
class Account {
    private String accountNumber;
    private String accountHolder;
    private double balance;
    private List<String> transactionHistory;

    public Account(String accountNumber, String accountHolder, double initialBalance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
        this.transactionHistory = new ArrayList<>();
        transactionHistory.add("Account created with initial balance: " + initialBalance);
    }

    // Deposit method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            String transaction = LocalDateTime.now() + " - Deposited: " + amount + ", New Balance: " + balance;
            transactionHistory.add(transaction);
            System.out.println("Deposit successful! New Balance: " + balance);
        } else {
            System.out.println("Deposit amount must be positive!");
        }
    }

    // Withdraw method
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            String transaction = LocalDateTime.now() + " - Withdrawn: " + amount + ", New Balance: " + balance;
            transactionHistory.add(transaction);
            System.out.println("Withdrawal successful! New Balance: " + balance);
        } else {
            System.out.println("Insufficient balance or invalid amount!");
        }
    }

    // Get balance
    public double getBalance() {
        return balance;
    }

    // Get txn history
    public void printTransactionHistory() {
        System.out.println("\nTransaction History for " + accountHolder + ":");
        for (String record : transactionHistory) {
            System.out.println(record);
        }
    }
}

// Main class
public class BankApp {
    public static void main(String[] args) {
        // Account creation
        Account acc = new Account("12345", "Abhishek Jain", 1000);

        // Performing txn
        acc.deposit(500);
        acc.withdraw(300);
        acc.withdraw(2000);

        // show balance
        System.out.println("Final Balance: " + acc.getBalance());

        // Show txn history
        acc.printTransactionHistory();
    }
}
