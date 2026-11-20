/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l5q1;

/**
 *
 * @author User
 */
import java.util.Scanner;
import java.util.Random;
public class L5Q1 {
 
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
      

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        int[] scores = new int[n];

        int highest = 0;
        int lowest = 100;
        int sum = 0;

        // Generate random scores
        for (int i = 0; i < n; i++) {
            scores[i] = rand.nextInt(101);
            sum += scores[i];

            if (scores[i] > highest) {
                highest = scores[i];
            }

            if (scores[i] < lowest) {
                lowest = scores[i];
            }
        }

        // Display scores
        System.out.println("\nStudent Scores:");

        for (int i = 0; i < n; i++) {
            System.out.println("Student " + (i + 1) + ": " + scores[i]);
        }

        // Calculate average
        double average = (double) sum / n;

        System.out.println("\nHighest score: " + highest);
        System.out.println("Lowest score: " + lowest);
        System.out.println("Average score: " + average);
    }
}
   
    

