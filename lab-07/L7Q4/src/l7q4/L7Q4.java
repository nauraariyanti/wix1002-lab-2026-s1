/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l7q4;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class L7Q4 {

    public static void main(String[] args) {
        int characters = 0;
        int words = 0;
        int lines = 0;

        try {
            Scanner in = new Scanner(new File("input.txt"));

            while (in.hasNextLine()) {
                String line = in.nextLine();
                lines++;
                characters += line.length();

                if (!line.isEmpty()) {
                    words += line.split(" ").length;
                }
            }

            in.close();

            System.out.println("Characters: " + characters);
            System.out.println("Words: " + words);
            System.out.println("Lines: " + lines);
        }
        catch (IOException e) {
            System.out.println("IO Error: " + e.getMessage());
        }
    }
}