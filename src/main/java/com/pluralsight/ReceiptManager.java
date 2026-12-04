package com.pluralsight;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Saves a confirmed order as a text file in the receipts folder.
 * The file is named by the date and time of the order, like 20261204-153045.txt
 */
public class ReceiptManager {

    public static final String RESET = "\u001B[0m";
    public static final String CYAN = "\u001B[36m";
    public static final String BOLD = "\u001B[1m";

    // Returns the path of the saved file, or null if the file could not be written
    public String saveReceipt(Order order) {
        LocalDateTime now = LocalDateTime.now();
        String fileName = now.format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss")) + ".txt";
        String path = "receipts/" + fileName;

        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(path));
            writer.write(buildReceiptText(order, now, false)); // False = no colors in the file
            writer.close();
            return path;
        } catch (IOException e) {
            // A file problem should not crash the program, so report it with null
            return null;
        }
    }

    // Puts the shop name, the date and the order summary together as one String
    public String buildReceiptText(Order order, LocalDateTime now, boolean useColors) {
        String cyan = "";
        String bold = "";
        String reset = "";
        if (useColors) {
            cyan = CYAN;
            bold = BOLD;
            reset = RESET;
        }
        String date = now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

        String text = cyan + bold + "==========================================\n" + reset;
        text = text + bold + " *  P I C A   P O L L O   C H I N O  *\n";
        text = text + "   Sabor Dominicano & Jugos Naturales   \n";
        text = text + cyan + bold + "==========================================\n" + reset;
        text = text + "Fecha y Hora : " + date + "\n"; // DATE AND TIME
        text = text + cyan+ bold + "------------------------------------------\n" + reset;
        text = text + bold + "DETALLE DE LA ORDEN:\n\n" + reset; // DETAILS OF THE ORDER
        text = text + order.getSummaryText().trim() + "\n";
        text = text + cyan + bold + "------------------------------------------\n" + reset;
        text = text + bold + "           Con Dios de lo mio!            \n" + reset; //BLESS YOU MY FRIEND
        text = text + cyan + bold + "==========================================\n" + reset;
        return text;
    }

    // Builds the full receipt text so UserInterface can display it on screen
    public String getReceiptText(Order order) {
        return buildReceiptText(order, LocalDateTime.now(), true); // True = colors on screen
    }
}