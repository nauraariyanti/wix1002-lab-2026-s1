/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l7q3;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class l7q3 {

    public static void main(String[] args) {
        try {
            Scanner in = new Scanner(new File("input.txt"));
            PrintWriter out = new PrintWriter("reverse.txt");

            while (in.hasNextLine()) {
                String line = in.nextLine();
                String reversed = new StringBuilder(line).reverse().toString();
                out.println(reversed);
            }

            in.close();
            out.close();
            System.out.println("Done. Saved to reverse.txt");
        }
        catch (IOException e) {
            System.out.println("IO Error: " + e.getMessage());
        }
    }
}