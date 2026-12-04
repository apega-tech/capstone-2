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
                    System.out.println("Elige un numero de " + min + " - " + max + "."); // CHOOSE A NUMBER FROM -
                }
            } catch (Exception e) {
                System.out.println("Este no es un numero. Por favor elige de " // THIS IS NOT A NUMBER. PLEASE CHOOSE FROM -
                        + min + " - " + max + ".");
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

            if (text.equals("y") || text.equals("yes") || text.equals("s") || text.equals("si") ) {
                answer = true;
                valid = true;
            } else if (text.equals("n") || text.equals("no")) {
                answer = false;
                valid = true;
            } else {
                System.out.println("Eliga s/n: "); // CHOOSE Y/N
            }
        }
        return answer;
    }
}