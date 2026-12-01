package com.pluralsight;
import java.util.Locale;
import java.util.Scanner;

/**
 * Helper class for reading and validating all console input.
 * Uses only nextLine() to avoid Scanner leftover-newline issues,
 * and loops until the user enters a valid response.
 */
public class ConsoleInput {

    // Scanner reading from standard console input
    private Scanner scanner;

    // Initializes the Scanner when UserInterface starts
    public ConsoleInput(){
        this.scanner = new Scanner(System.in);
    }

    // Reads a whole number within [min, max] and repeats until valid
    public int readIn(String prompt, int min, int max) {
        int number = 0;
        boolean valid = false;

        while(!valid) {
            System.out.println(prompt);
            String text = scanner.nextLine().trim();

            try {
                number = Integer.parseInt(text);
                if (number >= min && number <= max) {
                    valid = true;
                } else {
                    System.out.println("Please enter a number from " + min + " to " + max + ".");
                }
            } catch (Exception e) {
                System.out.println("This is not a number. Please enter a number from " + min + " to " + max + ".");
            }
        }
        return number;
    }

    // Reads a yes/no response ("y", "yes", "n", or "no" in any case)
    public boolean readYesNo(String prompt) {
        boolean answer = false;
        boolean valid = false;

        while(!valid) {
            System.out.print(prompt);
            String text = scanner.nextLine().trim().toLowerCase();

            if (text.equals("y" || text.equals("yes")) {
                answer = true;
                valid = true;
            } else if (text.equals("n" || text.equals("no")) {
                answer = true;
                valid = true;
            } else {
                System.out.println("Please type y or n.");
            }
        }
        return answer;
    }
}