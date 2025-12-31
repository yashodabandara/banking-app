package banking;

import java.util.ArrayList;
import java.util.List;

public class Account {
    private final String username;
    private final String pin;
    private double balance;
    private final List<String> transactions = new ArrayList<>();

    public Account(String username, String pin, double startingBalance) {
        this.username = username;
        this.pin = pin;
        this.balance = startingBalance;
        transactions.add(String.format("Account opened with $%.2f", balance));
    }

    public String getUsername() {
        return username;
    }

    public boolean checkPin(String inputPin) {
        return pin.equals(inputPin);
    }

    public double getBalance() {
        return balance;
    }

    public List<String> getTransactions() {
        return transactions;
    }

    public void deposit(double amount) {
        balance += amount;
        transactions.add(String.format("+ $%.2f (Deposit)", amount));
    }

    public boolean withdraw(double amount) {
        if (amount > balance) {
            transactions.add(String.format("FAILED withdraw $%.2f (Insufficient funds)", amount));
            return false;
        }
        balance -= amount;
        transactions.add(String.format("- $%.2f (Withdraw)", amount));
        return true;
    }
}
