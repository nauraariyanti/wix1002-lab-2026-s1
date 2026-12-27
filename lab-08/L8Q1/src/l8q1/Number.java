/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package l8q1;

import java.util.Random;
import java.util.Arrays;

public class Number {

    private int[] num;

    // Constructor 1: Generate 10 random numbers (0-100)
    public Number() {
        this(10, 100);
    }

    // Constructor 2: Generate n random numbers (0-100)
    public Number(int n) {
        this(n, 100);
    }

    // Constructor 3: Generate n random numbers (0-max)
    public Number(int n, int max) {
        num = new int[n];
        Random r = new Random();

        for (int i = 0; i < num.length; i++) {
            num[i] = r.nextInt(max + 1);
        }
    }

    // Display all numbers
    public void displayAll() {
        System.out.println("All numbers: " + Arrays.toString(num));
    }

    // Display even numbers
    public void displayEven() {
        System.out.print("Even numbers: ");

        for (int i = 0; i < num.length; i++) {
            if (num[i] % 2 == 0) {
                System.out.print(num[i] + " ");
            }
        }
        System.out.println();
    }

    // Check whether a number is prime
    public boolean isPrime(int n) {
        if (n < 2) {
            return false;
        }

        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }

        return true;
    }

    // Display prime numbers
    public void displayPrime() {
        System.out.print("Prime numbers: ");

        for (int i = 0; i < num.length; i++) {
            if (isPrime(num[i])) {
                System.out.print(num[i] + " ");
            }
        }
        System.out.println();
    }

    // Find maximum number
    public int getMax() {
        int max = num[0];

        for (int i = 1; i < num.length; i++) {
            if (num[i] > max) {
                max = num[i];
            }
        }

        return max;
    }

    // Find minimum number
    public int getMin() {
        int min = num[0];

        for (int i = 1; i < num.length; i++) {
            if (num[i] < min) {
                min = num[i];
            }
        }

        return min;
    }

    // Calculate average
    public double getAverage() {
        int sum = 0;

        for (int i = 0; i < num.length; i++) {
            sum += num[i];
        }

        return (double) sum / num.length;
    }

    // Display square numbers
    public void displaySquare() {
        System.out.print("Square numbers: ");

        for (int i = 0; i < num.length; i++) {
            int root = (int) Math.sqrt(num[i]);

            if (root * root == num[i]) {
                System.out.print(num[i] + " ");
            }
        }

        System.out.println();
    }
}
