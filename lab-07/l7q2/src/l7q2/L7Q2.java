/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l7q2;

import java.util.Scanner;
import java.net.URL;
import java.io.InputStream;
import java.net.URLConnection;
import java.io.IOException;
import java.io.PrintWriter;
import java.net.URI;

public class L7Q2 {
    public static void main(String[] args) {
        try {
            URL u = URI.create("https://fsktm.um.edu.my").toURL();
            URLConnection cnn = u.openConnection();
            InputStream stream = cnn.getInputStream();
            Scanner in = new Scanner(stream);

            // create the text file
            PrintWriter out = new PrintWriter("index.htm");

            // copy the web page into the file, one line at a time
            while (in.hasNextLine()) {
                String line = in.nextLine();
                out.println(line);
            }

            in.close();
            out.close();
            System.out.println("Web page saved to index.htm");
        }
        catch (IOException e) {
            System.out.println("IO Error:" + e.getMessage());
        }
    }
}