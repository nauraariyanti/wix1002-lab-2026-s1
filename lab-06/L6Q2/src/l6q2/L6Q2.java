/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l6q2;

/**
 *
 * @author User
 */
public class L6Q2 {

    public static void multiPrint(int n, char c) {
        for (int i = 1; i <= n; i++) {
            System.out.print(c);
        }
    }

    public static void main(String[] args) {

        System.out.println("Triangle:");

        for (int i = 1; i <= 5; i++) {
            multiPrint(i, '*');
            System.out.println();
        }

        System.out.println("\nDiamond:");

        for (int i = 1; i <= 5; i++) {
            multiPrint(5 - i, ' ');
            multiPrint(2 * i - 1, '*');
            System.out.println();
        }

        for (int i = 4; i >= 1; i--) {
            multiPrint(5 - i, ' ');
            multiPrint(2 * i - 1, '*');
            System.out.println();
        }
    }
}

    

