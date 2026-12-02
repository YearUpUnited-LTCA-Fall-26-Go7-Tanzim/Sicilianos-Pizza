package com.pluralsight;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.io.File;

public class saveReceipt {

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
            bufferedWriter.write("Sicilianos Pizza Receipt");
            bufferedWriter.newLine();

            for (Product product : order.getProducts()) {
                bufferedWriter.write(product.getName());
                bufferedWriter.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error saving receipt");
        }

    }

}
