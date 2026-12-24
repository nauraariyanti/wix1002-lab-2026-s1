/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l7q6;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class L7Q6 {

    public static void main(String[] args) {
        try {
            Scanner orders = new Scanner(new File("order.txt"));

            System.out.printf("%-12s%-25s%10s%15s%12s%n",
                    "ProductID", "ProductName", "Quantity",
                    "PricePerUnit", "Total");

            while (orders.hasNextLine()) {
                String orderLine = orders.nextLine();
                if (orderLine.trim().isEmpty()) {
                    continue;   // skip blank lines
                }

                // order: OrderID, ProductID, Quantity
                String[] order = orderLine.split(",");
                String productID = order[1].trim();
                int quantity = Integer.parseInt(order[2].trim());
                

                // search product.txt for this ProductID
                Scanner products = new Scanner(new File("product.txt"));

                while (products.hasNextLine()) {
                    // product: ProductID, ProductName, Price
                    String[] product = products.nextLine().split(",");

                    if (product[0].trim().equals(productID)) {
                        String name = product[1].trim();
                        double price = Double.parseDouble(product[2].trim());
                        double total = quantity * price;

                        System.out.printf("%-12s%-25s%10d%15.2f%12.2f%n",
                                productID, name, quantity, price, total);
                        break;
                    }
                }
                products.close();
            }
            orders.close();
        }
        catch (IOException e) {
            System.out.println("IO Error: " + e.getMessage());
        }
    }
}