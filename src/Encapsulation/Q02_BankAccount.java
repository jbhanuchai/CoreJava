package Encapsulation;

class BankAccount {
    private String accountNumber;
    private double balance;
    public String getAccountNumber() {
        return accountNumber;
    }
    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }
    public double getBalance() {
        return balance;
    }
    public void setBalance(double balance) {
        this.balance = balance;
    }
}
public class Q02_BankAccount {
    public static void main(String[] args) {
        BankAccount obj = new BankAccount();
        obj.setAccountNumber("1001");
        obj.setBalance(5000.0);
        System.out.println("AccountNumber: " + obj.getAccountNumber());
        System.out.println("Balance: " + obj.getBalance());
    }
}
