/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l7q1;

import java.io.*;
import java.util.Scanner;

public class l7q1 {
    public static void main(String[] args) {
        String[][] courses = {
            {"WXES1116", "Programming I"},
            {"WXES1115", "Data Structure"},
            {"WXES1110", "Operating System"},
            {"WXES1112", "Computing Mathematics I"}
        };

        // Step 1: store the table in a binary file
        try (DataOutputStream out = new DataOutputStream(
                new FileOutputStream("coursename.dat"))) {
            for (String[] course : courses) {
                out.writeUTF(course[0]);   // course code
                out.writeUTF(course[1]);   // course name
            }
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
            return;
        }

        // Step 2: ask the user for a course code
        Scanner input = new Scanner(System.in);
        System.out.print("Enter course code: ");
        String search = input.nextLine().trim();

        // Step 3: search the file and display the course name
        boolean found = false;
        try (DataInputStream in = new DataInputStream(
                new FileInputStream("coursename.dat"))) {
            while (!found) {
                String code = in.readUTF();
                String name = in.readUTF();
                if (code.equalsIgnoreCase(search)) {
                    System.out.println("Course name: " + name);
                    found = true;
                }
            }
        } catch (EOFException e) {
            // reached the end of the file without a match
            System.out.println("Course code not found.");
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        input.close();
    }
}