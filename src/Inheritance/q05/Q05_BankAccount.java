package Inheritance.q05;

class BankAccount {
    protected double balance;
    BankAccount(double balance) { this.balance = balance; }
    void deposit(double amount) {
        if (amount > 0) balance += amount;
    }
    void withdraw(double amount) {
        if (amount > 0 && amount <= balance) balance -= amount;
        else System.out.println("Invalid withdrawal");
    }
    double getBalance() { return balance; }
}
class SavingsAccount extends BankAccount {
    SavingsAccount(double balance) { super(balance); }
    @Override
    void withdraw(double amount) {
        if (amount > 0 && balance - amount < 100)
            System.out.println("Minimum balance of 100 required");
        else super.withdraw(amount);
    }
}
public class Q05_BankAccount {
    public static void main(String[] args) {
        SavingsAccount account = new SavingsAccount(500);
        account.deposit(100);
        account.withdraw(500);
        System.out.println("Balance: " + account.getBalance());
        account.withdraw(50);
        System.out.println("Balance: " + account.getBalance());
    }
}
