/*
Question 3: Design a Banking System

Requirements:

Each account has:
• Account number
• Holder name
• Balance

System should:
• Store multiple accounts
• Deposit & withdraw money
• Prevent withdrawal if balance is insufficient
• Track total number of accounts

Support:
• Overloaded methods for deposit (cash / online)

Display:
• Account details with updated balance
*/

import java.util.Scanner;

class BankAccount {

    int accountNumber;
    String holderName;
    double balance;

    static int totalAccounts = 0;

    // Constructor
    BankAccount(int accNo, String name, double bal) {
        accountNumber = accNo;
        holderName = name;
        balance = bal;
        totalAccounts++;
    }

    // Deposit (cash)
    void deposit(double amount) {
        balance += amount;
        System.out.println("Cash deposited: " + amount);
    }

    // Deposit (online) - Method Overloading
    void deposit(double amount, String mode) {
        balance += amount;
        System.out.println("Online deposit: " + amount + " via " + mode);
    }

    // Withdraw
    void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Insufficient Balance!");
        } else {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        }
    }

    // Display account details
    void display() {
        System.out.println("\nAccount Number : " + accountNumber);
        System.out.println("Holder Name    : " + holderName);
        System.out.println("Balance        : " + balance);
    }
}

public class BankingSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of accounts: ");
        int n = sc.nextInt();

        BankAccount[] accounts = new BankAccount[n];

        for (int i = 0; i < n; i++) {

            System.out.println("\nEnter details for Account " + (i + 1));

            System.out.print("Account Number: ");
            int accNo = sc.nextInt();
            sc.nextLine();

            System.out.print("Holder Name: ");
            String name = sc.nextLine();

            System.out.print("Initial Balance: ");
            double bal = sc.nextDouble();

            accounts[i] = new BankAccount(accNo, name, bal);
        }

        // Perform operations
        for (int i = 0; i < n; i++) {

            System.out.println("\nOperations for Account: " + accounts[i].accountNumber);

            System.out.print("Enter deposit amount: ");
            double dep = sc.nextDouble();
            accounts[i].deposit(dep);

            System.out.print("Enter withdraw amount: ");
            double wd = sc.nextDouble();
            accounts[i].withdraw(wd);

            accounts[i].display();
        }

        System.out.println("\nTotal Accounts Created: " + BankAccount.totalAccounts);

        sc.close();
    }
}