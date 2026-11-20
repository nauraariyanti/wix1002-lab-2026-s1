/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l5q3;

import java.util.Scanner;
import java.util.Random;

public class L5Q3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        System.out.print("Enter number of employees: ");
        int n = sc.nextInt();

        int[][] hours = new int[n][7];

        for (int i = 0; i < n; i++) {

            int total = 0;

            for (int j = 0; j < 7; j++) {
                hours[i][j] = rand.nextInt(8) + 1;
                total += hours[i][j];
            }

            System.out.print("Employee " + (i + 1) + ": ");

            for (int j = 0; j < 7; j++) {
                System.out.print(hours[i][j] + " ");
            }

            System.out.println("| Total hours: " + total);
        }
    }
}
