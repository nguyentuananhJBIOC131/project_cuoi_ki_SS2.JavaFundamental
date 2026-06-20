package phonestore.utils;

import java.math.BigDecimal;
import java.util.Scanner;

public class ConsoleUtils {
    private static final Scanner scanner = new Scanner(System.in);

    public static void printHeader(String title) {
        System.out.println("=".repeat(60));
        System.out.println(String.format("%" + ((60 - title.length()) / 2 + title.length()) + "s", title));
        System.out.println("=".repeat(60));
    }

    public static void printSubHeader(String title) {
        System.out.println("-".repeat(50));
        System.out.println("  " + title);
        System.out.println("-".repeat(50));
    }

    public static void printSeparator() {
        System.out.println("-".repeat(60));
    }

    public static String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    public static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so nguyen hop le!");
            }
        }
    }

    public static BigDecimal readBigDecimal(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return new BigDecimal(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so hop le!");
            }
        }
    }

    public static boolean confirm(String prompt) {
        while (true) {
            System.out.print(prompt + " (y/n): ");
            String input = scanner.nextLine().trim().toLowerCase();
            if (input.equals("y") || input.equals("yes")) return true;
            if (input.equals("n") || input.equals("no")) return false;
            System.out.println("Vui long nhap 'y' hoac 'n'!");
        }
    }

    public static void pause() {
        System.out.print("\nNhan Enter de tiep tuc...");
        scanner.nextLine();
    }
}