/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l5q4;

/**
 *
 * @author User
 */

import java.util.Scanner;

public class L5Q4 {

    
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int[][] matrix = new int[3][3];

        // Input matrix
        System.out.println("Enter 9 numbers:");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        // Display original matrix
        System.out.println("Original Matrix:");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        // Rotate 90 degrees clockwise
        System.out.println("Rotated Matrix:");

        for (int i = 0; i < 3; i++) {
            for (int j = 2; j >= 0; j--) {
                System.out.print(matrix[j][i] + " ");
            }
            System.out.println();
        }
    }
}

  
   
