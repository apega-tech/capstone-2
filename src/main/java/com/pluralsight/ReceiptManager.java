package com.pluralsight;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Saves a confirmed order as a text file in the receipts folder.
 * The file is named by the date and time of the order, like 20261204-153045.txt
 */
public class ReceiptManager {

    // Returns the path of the saved file, or null if the file could not be written
    public String saveReceipt(Order order) {
        // File.mkdir creates the receipts folder the first time it is needed
        File folder = new File("receipts");
        if (!folder.exists()) {
            folder.mkdir();
        }

        LocalDateTime now = LocalDateTime.now();
        String fileName = now.format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss")) + ".txt";
        String path = "receipts/" + fileName;

        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(path));
            writer.write(buildReceiptText(order, now));
            writer.close();
            return path;
        } catch (IOException e) {
            // A file problem should not crash the program, so report it with null
            return null;
        }
    }

    // Puts the shop name, the date and the order summary together as one String
    public String buildReceiptText(Order order, LocalDateTime now) {
        String date = now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

        String text = "PICA POLLO CHINO\n";
        text = text + "Date: " + date + "\n";
        text = text + "------------------------------\n";
        text = text + order.getSummaryText() + "\n";
        text = text + "------------------------------\n";
        text = text + "Con Dios de lo mio!\n";
        return text;
    }

    // Builds the full receipt text so UserInterface can display it on screen
    public String getReceiptText(Order order) {
        return buildReceiptText(order, LocalDateTime.now());
    }
}