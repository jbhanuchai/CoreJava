package ObjectsAndConstructor;

class Account {
    String accountNumber, customerName;
    double balance;
    Account(String accountNumber, String customerName, double balance) {
        this.accountNumber = accountNumber;
        this.customerName = customerName;
        this.balance = balance;
    }
    void deposit(double amount) {
        if (amount > 0) balance += amount;
        else System.out.println("Invalid amount.");
    }
    void withdraw(double amount) {
        if (amount > 0 && amount <= balance) balance -= amount;
        else System.out.println("Invalid amount or insufficient balance.");
    }
    void display() {
        System.out.println(accountNumber + " " + customerName + " Balance: " + balance);
    }
}
class Bank {
    Account[] accounts = new Account[10];
    int count;
    Account findAccount(String number) {
        for (int i = 0; i < count; i++) {
            if (accounts[i].accountNumber.equals(number)) return accounts[i];
        }
        return null;
    }
    void addAccount(Account account) {
        if (count < accounts.length && findAccount(account.accountNumber) == null) {
            accounts[count++] = account;
        } else System.out.println("Cannot add account.");
    }
    void removeAccount(String number) {
        for (int i = 0; i < count; i++) {
            if (accounts[i].accountNumber.equals(number)) {
                for (int j = i; j < count - 1; j++) accounts[j] = accounts[j + 1];
                accounts[--count] = null;
                return;
            }
        }
        System.out.println("Account not found.");
    }
    void deposit(String number, double amount) {
        Account account = findAccount(number);
        if (account != null) account.deposit(amount);
        else System.out.println("Account not found.");
    }
    void withdraw(String number, double amount) {
        Account account = findAccount(number);
        if (account != null) account.withdraw(amount);
        else System.out.println("Account not found.");
    }
    void displayAccounts() {
        for (int i = 0; i < count; i++) accounts[i].display();
    }
}
public class Q07_Bank {
    public static void main(String[] args) {
        Bank bank = new Bank();
        bank.addAccount(new Account("101", "Rama", 5000));
        bank.addAccount(new Account("102", "Krishna", 3000));
        bank.deposit("101", 2000);
        bank.withdraw("101", 1000);
        System.out.println("Available accounts:");
        bank.displayAccounts();
        bank.removeAccount("102");
        System.out.println("Updated accounts:");
        bank.displayAccounts();
    }
}
