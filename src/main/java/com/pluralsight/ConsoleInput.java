package com.pluralsight;
import java.util.Scanner;

/**
 * Reads and checks what the user types. Uses only nextLine() to avoid
 * Scanner leftover-newline problems, and keeps asking until the answer is valid.
 */
public class ConsoleInput {

    private Scanner scanner;

    public ConsoleInput() {
        this.scanner = new Scanner(System.in);
    }

    // Asks until the user types a whole number from min to max
    public int readInt(String prompt, int min, int max) {
        int number = 0;
        boolean valid = false;

        while (!valid) {
            System.out.print(prompt);
            String text = scanner.nextLine().trim();

            try {
                number = Integer.parseInt(text);
                if (number >= min && number <= max) {
                    valid = true;
                } else {
                    System.out.println("Please enter a number from " + min + " to " + max + ".");
                }
            } catch (Exception e) {
                System.out.println("This is not a number. Please enter a number from "
                        + min + " to " + max + ".");
            }
        }
        return number;
    }

    // Asks until the user types y, yes, n or no (any capitals)
    public boolean readYesNo(String prompt) {
        boolean answer = false;
        boolean valid = false;

        while (!valid) {
            System.out.print(prompt);
            String text = scanner.nextLine().trim().toLowerCase();

            if (text.equals("y") || text.equals("yes")) {
                answer = true;
                valid = true;
            } else if (text.equals("n") || text.equals("no")) {
                answer = false;
                valid = true;
            } else {
                System.out.println("Please type y or n.");
            }
        }
        return answer;
    }
}