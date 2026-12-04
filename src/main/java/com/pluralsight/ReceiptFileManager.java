package com.pluralsight;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.io.File;

public class ReceiptFileManager {

    public void saveReceipt(Order order) {

        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
        String fileName = now.format(formatter) + ".txt";
        File folder = new File("receipts");

        if (!folder.exists()) {
            folder.mkdir();

        }

        File receiptFile = new File(folder, fileName);

        try {
            FileWriter writer = new FileWriter(receiptFile);
            BufferedWriter bufferedWriter = new BufferedWriter(writer);

            bufferedWriter.write("=========================================");
            bufferedWriter.newLine();
            bufferedWriter.write("            SICILIANOS PIZZA");
            bufferedWriter.newLine();
            bufferedWriter.write("=========================================");
            bufferedWriter.newLine();

            DateTimeFormatter receiptFormatter = DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm a");
            bufferedWriter.write("Date: " + now.format(receiptFormatter));
            bufferedWriter.newLine();
            bufferedWriter.write("-----------------------------------------");
            bufferedWriter.newLine();

            for (Product product : order.getProducts()) {
                bufferedWriter.write(product.getName());
                bufferedWriter.newLine();

                if (product instanceof Pizza) {
                    Pizza pizza = (Pizza) product;

                    bufferedWriter.write("    Size: " + pizza.getSize());
                    bufferedWriter.newLine();
                    bufferedWriter.write("    Crust: " + pizza.getCrust());
                    bufferedWriter.newLine();

                    for (Topping topping : pizza.getToppings()) {
                        bufferedWriter.write("    Topping: " + topping.getName());

                        if (topping.isExtra()) {
                            bufferedWriter.write(" (Extra)");
                        }

                        bufferedWriter.newLine();

                    }
                   for (String sauce : pizza.getSauces()) {
                       bufferedWriter.write("    Sauce: " + sauce);
                       bufferedWriter.newLine();
                   }
                   for (String side : pizza.getSides()) {
                       bufferedWriter.write("    Side: " + side);
                       bufferedWriter.newLine();
                   }
                   if (pizza.isStuffedCrust()) {
                       bufferedWriter.write("    Stuffed Crust: Yes");
                       bufferedWriter.newLine();
                   }
                } else if (product instanceof Drink) {
                    Drink drink = (Drink) product;

                    bufferedWriter.write("    Size: " + drink.getSize());
                    bufferedWriter.newLine();
                    bufferedWriter.write("    Flavor: " + drink.getFlavor());
                    bufferedWriter.newLine();

                }

                bufferedWriter.write(String.format("%-30s%10s", "Price:", "$" + product.getPrice()));
                bufferedWriter.newLine();
                bufferedWriter.write("----------------------------------------");
                bufferedWriter.newLine();

            }

            bufferedWriter.write("----------------------------------------");
            bufferedWriter.newLine();
            bufferedWriter.write(String.format("%-30s%10s", "Total:", "$" + order.getTotal()));
            bufferedWriter.newLine();
            bufferedWriter.write("========================================");
            bufferedWriter.newLine();
            bufferedWriter.write("      Thank you for your order!");
            bufferedWriter.close();
            System.out.println(receiptFile.getAbsolutePath());

        } catch (IOException e) {
            System.out.println("Error saving receipt");
        }

    }

}
