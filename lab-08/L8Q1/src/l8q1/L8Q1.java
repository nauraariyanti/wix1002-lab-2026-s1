/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l8q1;

public class L8Q1 {

    public static void main(String[] args) {

        Number a = new Number();
        Number b = new Number(5);
        Number c = new Number(4, 50);

        System.out.println("OBJECT A");
        a.displayAll();
        a.displayEven();
        a.displayPrime();
        System.out.println("Maximum: " + a.getMax());
        System.out.println("Minimum: " + a.getMin());
        System.out.println("Average: " + a.getAverage());
        a.displaySquare();

        System.out.println("\nOBJECT B");
        b.displayAll();
        b.displayEven();
        b.displayPrime();
        System.out.println("Maximum: " + b.getMax());
        System.out.println("Minimum: " + b.getMin());
        System.out.println("Average: " + b.getAverage());
        b.displaySquare();

        System.out.println("\nOBJECT C");
        c.displayAll();
        c.displayEven();
        c.displayPrime();
        System.out.println("Maximum: " + c.getMax());
        System.out.println("Minimum: " + c.getMin());
        System.out.println("Average: " + c.getAverage());
        c.displaySquare();
    }
}