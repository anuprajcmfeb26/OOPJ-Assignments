// Question: Smart Banking System
// Create Account class with accountNumber, accountHolderName, balance
// Create SavingsAccount and CurrentAccount using inheritance
// Implement BankService interface with deposit and withdraw methods
// Overload deposit method and prevent withdrawal if balance insufficient
// Generate account summary using StringBuilder

import java.util.*;

interface BankService {
    void deposit(double amount);
    void withdraw(double amount);
}

class Account implements BankService {
    int accountNumber;
    String accountHolderName;
    double balance;

    Account(int accountNumber, String accountHolderName, String balanceStr) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;

        // Wrapper class conversion
        this.balance = Double.parseDouble(balanceStr);
    }

    public void deposit(double amount) {
        balance += amount;
    }

    // Method Overloading
    public void deposit(double amount, double bonus) {
        balance += amount + bonus;
    }

    public void withdraw(double amount) {
        if(amount > balance) {
            System.out.println("Insufficient Balance!");
        } else {
            balance -= amount;
        }
    }

    public String generateSummary() {
        StringBuilder sb = new StringBuilder();
        sb.append("Account Number: ").append(accountNumber).append("\n");
        sb.append("Account Holder: ").append(accountHolderName).append("\n");
        sb.append("Balance: ").append(balance);
        return sb.toString();
    }
}

class SavingsAccount extends Account {

    SavingsAccount(int accNo, String name, String balanceStr) {
        super(accNo, name, balanceStr);
    }

    void displayAccountDetails() {
        System.out.println("Account Type: Savings");
    }
}

class CurrentAccount extends Account {

    CurrentAccount(int accNo, String name, String balanceStr) {
        super(accNo, name, balanceStr);
    }

    void displayAccountDetails() {
        System.out.println("Account Type: Current");
    }
}

public class BankingSystem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            System.out.print("Enter Account Number: ");
            int accNo = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Balance: ");
            String balanceStr = sc.nextLine();

            SavingsAccount acc = new SavingsAccount(accNo, name, balanceStr);

            acc.deposit(1000);
            acc.deposit(500, 50);
            acc.withdraw(200);

            acc.displayAccountDetails();

            System.out.println("\nAccount Summary:");
            System.out.println(acc.generateSummary());

        } catch(NumberFormatException e) {
            System.out.println("Invalid numeric input!");
        }

    }
}