/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package l8q2;

public class BankAccount {

    // Attributes
    private String name;
    private String icPassport;
    private double balance;

    // Constructor
    public BankAccount(String name, String icPassport, double deposit) {
        this.name = name;
        this.icPassport = icPassport;
        this.balance = deposit;
    }

    // Deposit method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful.");
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    // Withdraw method
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal successful.");
        } else {
            System.out.println("Insufficient balance or invalid amount.");
        }
    }

    // Display current balance
    public void displayBalance() {
        System.out.println("Current balance: RM" + balance);
    }

}
