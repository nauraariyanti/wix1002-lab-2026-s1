/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l8q2;

public class L8Q2 {

    public static void main(String[] args) {

        // Create a bank account
        BankAccount account = new BankAccount(
            "Ali",
            "010203-10-1234",
            500.00
        );

        // Display initial balance
        account.displayBalance();

        // Deposit RM200
        account.deposit(200.00);
        account.displayBalance();

        // Withdraw RM100
        account.withdraw(100.00);
        account.displayBalance();

        // Try to withdraw RM1000
        account.withdraw(1000.00);
        account.displayBalance();

    }
}
