package com.pluralsight;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Handles saving a completed customer order to a timestamped .txt receipt file.
 * Keeps file-writing logic separate from the user interface and order classes.
 */
public class ReceiptManager {

    /**
     * Creates the "receipts" folder if needed, formats the filename using the current
     * date and time, writes the receipt text to disk, and returns the saved file path.
     * Returns null if an error occurs while writing the file.
     */
    public String saveReceipt(Order order) {
        // Point to the "receipts" directory in the project root
        File folder = new File("receipts");

        // Create the folder automatically on the first run if it doesn't exist yet
        if (!folder.exists()) {
            folder.mkdir();
        }

        // Capture the exact date and time the order was confirmed
        LocalDateTime now = LocalDateTime.now();

        // Build a unique filename like "20261204-153045.txt" so receipts never overwrite each other
        String fileName = now.format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss")) + ".txt";
        String path = "receipts/" + fileName;

        // Open a BufferedWriter to write the receipt text to the file safely
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(path));
            writer.write(buildReceiptText(order, now));

            // Close the writer to flush all text to the file and free system resources
            writer.close();

            // Return the path so UserInterface can display where the receipt was saved
            return path;
        } catch (IOException e) {
            // If disk permissions or path issues prevent saving, return null instead of crashing
            return null;
        }
    }

    /**
     * Helper method that formats the header, timestamp, itemized order summary,
     * and footer into a single formatted String ready to be written to the file.
     */
    private String buildReceiptText(Order order, LocalDateTime now) {
        // Format the timestamp in a human-readable layout for the top of the receipt
        String date = now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

        // Assemble the receipt line by line using Order's existing summary method
        String text = "PICA POLLO CHINO\n";
        text = text + "Date: " + date + "\n";
        text = text + "------------------------------\n";
        text = text + order.getSummaryText() + "\n";
        text = text + "------------------------------\n";
        text = text + "Gracias por su compra!\n";

        return text;
    }
}