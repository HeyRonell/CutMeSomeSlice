package Menus;

import GarlicKnots.GarlicKnots;
import GarlicKnots.GarlicKnotsSize;

import java.util.Scanner;

public class KnotsMenu {

    public GarlicKnots displayMenu(Scanner read) {

        GarlicKnotsSize size = null;

        while (size == null) {
            System.out.println("\n=== Garlic Knots Menu ===");
            System.out.println("1. Small");
            System.out.println("2. Medium");
            System.out.println("3. Large");
            System.out.println("Choose a serving size: ");

            String choice = read.nextLine();

            size = switch (choice) {
                case "1" -> GarlicKnotsSize.SMALL;
                case "2" -> GarlicKnotsSize.MEDIUM;
                case "3" -> GarlicKnotsSize.LARGE;
                default -> null;
            };

            if (size == null) {
                System.out.println("Invalid choice. Try again.");
            }

        }
        return new GarlicKnots(size);
    }
}
