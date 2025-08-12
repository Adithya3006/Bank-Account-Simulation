import java.util.ArrayList;
import java.util.List;

public class Account {
    private String accountNumber;
    private String accountHolder;
    private double balance;
    private List<Transaction> transactionHistory;

    public Account(String accountNumber, String accountHolder, double initialBalance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
        this.transactionHistory = new ArrayList<>();
        recordTransaction("Account opened", initialBalance);
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be positive.");
            return;
        }
        balance += amount;
        recordTransaction("Deposit", amount);
        System.out.println("Deposited $" + amount + ". New balance: $" + balance);
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
            return;
        }
        if (amount > balance) {
            System.out.println("Insufficient funds. Available balance: $" + balance);
            return;
        }
        balance -= amount;
        recordTransaction("Withdrawal", amount);
        System.out.println("Withdrew $" + amount + ". New balance: $" + balance);
    }

    public void transfer(Account recipient, double amount) {
        if (amount <= 0) {
            System.out.println("Transfer amount must be positive.");
            return;
        }
        if (amount > balance) {
            System.out.println("Insufficient funds for transfer. Available balance: $" + balance);
            return;
        }
        this.balance -= amount;
        recipient.balance += amount;
        
        this.transactionHistory.add(new Transaction("Transfer to " + recipient.accountNumber, amount));
        recipient.transactionHistory.add(new Transaction("Transfer from " + this.accountNumber, amount));
        
        System.out.println("Transferred $" + amount + " to account " + recipient.accountNumber);
        System.out.println("Your new balance: $" + this.balance);
    }

    public void printBalance() {
        System.out.println("Account Balance for " + accountHolder + " (" + accountNumber + "): $" + balance);
    }

    public void printTransactionHistory() {
        System.out.println("\nTransaction History for " + accountHolder + " (" + accountNumber + "):");
        System.out.println("------------------------------------------------------------------------");
        for (Transaction t : transactionHistory) {
            System.out.println(t);
        }
        System.out.println("Current Balance: $" + balance + "\n");
    }

    private void recordTransaction(String type, double amount) {
        transactionHistory.add(new Transaction(type, amount));
    }
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }
}