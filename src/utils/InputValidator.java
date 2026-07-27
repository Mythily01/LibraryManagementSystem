package utils;

import java.util.Scanner;

/**
 * Small collection of static helpers for reading and validating console input,
 * so Main.java doesn't have to repeat try/catch and blank-checks everywhere.
 */
public class InputValidator {

    private InputValidator() {
        // utility class, no instances
    }

    public static boolean isNonEmpty(String input) {
        return input != null && !input.trim().isEmpty();
    }

    public static boolean isValidYear(String input) {
        if (!isNonEmpty(input)) return false;
        try {
            int year = Integer.parseInt(input.trim());
            return year >= 1000 && year <= 2100;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static boolean isValidEmail(String email) {
        return isNonEmpty(email) && email.matches("^[\\w.+-]+@[\\w-]+\\.[a-zA-Z]{2,}$");
    }

    public static boolean isValidPhone(String phone) {
        return isNonEmpty(phone) && phone.matches("^[0-9+\\-\\s]{7,15}$");
    }

    /**
     * Reads a line of text from the scanner, re-prompting until non-empty input
     * is provided.
     */
    public static String readNonEmptyLine(Scanner sc, String prompt) {
        String input;
        while (true) {
            System.out.print(prompt);
            input = sc.nextLine();
            if (isNonEmpty(input)) {
                return input.trim();
            }
            System.out.println("Input cannot be empty. Please try again.");
        }
    }

    /**
     * Reads an integer menu choice safely; returns -1 if the input isn't a
     * valid integer so the caller can treat it as an invalid menu choice.
     */
    public static int readMenuChoice(Scanner sc, String prompt) {
        System.out.print(prompt);
        String input = sc.nextLine();
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    /**
     * Reads a valid publication year, re-prompting on invalid input.
     */
    public static int readValidYear(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine();
            if (isValidYear(input)) {
                return Integer.parseInt(input.trim());
            }
            System.out.println("Invalid year. Please enter a 4-digit year (e.g. 2023).");
        }
    }
}
