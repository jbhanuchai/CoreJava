package Polymorphism;
class BankAccount {
    double balance;
    BankAccount(double balance) {
        this.balance = balance;
    }
    void deposit(double amount) {
        if (amount > 0) balance += amount;
        else System.out.println("Invalid deposit amount");
    }
    void withdraw(double amount) {
        if (amount > 0 && amount <= balance) balance -= amount;
        else System.out.println("Invalid withdrawal or insufficient balance");
    }
}
class SavingsAccount extends BankAccount {
    SavingsAccount(double balance) {
        super(balance);
    }
    @Override
    void withdraw(double amount) {
        if (amount > 500) System.out.println("Savings withdrawal limit exceeded");
        else super.withdraw(amount);
    }
}
class CheckingAccount extends BankAccount {
    CheckingAccount(double balance) {
        super(balance);
    }
    @Override
    void withdraw(double amount) {
        if (amount <= 0) System.out.println("Invalid withdrawal amount");
        else if (amount > 1000) System.out.println("Checking withdrawal limit exceeded");
        else super.withdraw(amount + 2);
    }
}
public class Q09_BankAccount {
    public static void main(String[] args) {
        SavingsAccount s = new SavingsAccount(1000);
        CheckingAccount c = new CheckingAccount(1000);
        s.deposit(200);
        c.deposit(200);
        s.withdraw(300);
        c.withdraw(300);
        System.out.println("Savings Balance: " + s.balance);
        System.out.println("Checking Balance: " + c.balance);
        s.withdraw(600);
        c.withdraw(1100);
    }
}
