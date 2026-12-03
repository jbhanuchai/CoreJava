package Abstraction.q03;

abstract class BankAccount {
    abstract void deposit(double amount);
    abstract void withdraw(double amount);
    abstract double getBalance();
}
class SavingsAccount extends BankAccount {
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
}
class CurrentAccount extends BankAccount {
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
}

public class Q03_BankAccount {
    public static void main(String[] args) {
        SavingsAccount savings = new SavingsAccount(1000);
        CurrentAccount current = new CurrentAccount(500);
        savings.deposit(200);
        savings.withdraw(300);
        current.deposit(100);
        current.withdraw(200);
        System.out.println("Savings balance: " + savings.getBalance());
        System.out.println("Current balance: " + current.getBalance());
    }
}
