package Interfaces.q04;
import java.util.*;

interface Account {
    void deposit(double amount);
    void withdraw(double amount);
    double getBalance();
    double calculateInterest();
}
class SavingsAccount implements Account {
    private double balance;
    SavingsAccount(double balance) {
        this.balance = balance;
    }
    public void deposit(double amount) {
        if (amount > 0) balance += amount;
    }
    public void withdraw(double amount) {
        if (amount > 0 && balance - amount >= 100) balance -= amount;
        else System.out.println("Invalid withdrawal or insufficient balance");
    }
    public double getBalance() {
        return balance;
    }
    public double calculateInterest() { return balance * 0.04; }
    public void addInterest() { deposit(calculateInterest()); }
}
class CurrentAccount implements Account {
    private double balance;
    CurrentAccount(double balance) {
        this.balance = balance;
    }
    public void deposit(double amount) {
        if (amount > 0) balance += amount;
    }
    public void withdraw(double amount) {
        if (amount > 0 && balance - amount >= 0) balance -= amount;
        else System.out.println("Invalid withdrawal or insufficient balance");
    }
    public double getBalance() {
        return balance;
    }
    public double calculateInterest() { return balance * 0; }
    public void displayAccountType() { System.out.println("Current account"); }
}
class Bank {
    private List<Account> accounts = new ArrayList<>();
    public void addAccount(Account account) { accounts.add(account); }
    public void displayBalances() {
        for (Account account : accounts) System.out.println("Balance: " + account.getBalance());
    }
}

public class Q04_Bank {
    public static void main(String[] args) {
        SavingsAccount savings = new SavingsAccount(1000);
        CurrentAccount current = new CurrentAccount(500);
        savings.deposit(200);
        savings.withdraw(300);
        current.deposit(100);
        current.withdraw(200);
        Bank bank = new Bank();
        bank.addAccount(savings);
        bank.addAccount(current);
        System.out.println("Interest: " + savings.calculateInterest());
        savings.addInterest();
        current.displayAccountType();
        bank.displayBalances();
    }
}
