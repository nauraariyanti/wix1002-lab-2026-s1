/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l4q1;

import java.util.Scanner;

  public class L4Q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an Integer : ");
        int n = sc.nextInt();
        System.out.print("Factors are : ");
        for (int i = 1; i <=n ; i++) {
            if(n%i==0){
                System.out.print(i);
                if(i<n){
                    System.out.print(", ");
                }else 
                    System.out.print("");
            }
        }
        System.out.println();
    }
}

    

    

