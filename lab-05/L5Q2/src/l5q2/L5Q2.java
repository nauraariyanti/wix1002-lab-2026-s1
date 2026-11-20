/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l5q2;

/**
 *
 * @author User
 */
import java.util.Random;

public class L5Q2 {

    public static void main(String[] args) {

        Random rand = new Random();

        int[] numbers = new int[10];

        for (int i = 0; i < 10; i++) {

            numbers[i] = rand.nextInt(21);

            for (int j = 0; j < i; j++) {
                if (numbers[i] == numbers[j]) {
                    i--;
                    break;
                }
            }
        }

        for (int i = 0; i < 10; i++) {
            System.out.print(numbers[i] + " ");
        }
    }
}
    
    

