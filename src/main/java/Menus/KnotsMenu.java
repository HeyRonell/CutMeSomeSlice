package Menus;

import GarlicKnots.GarlicKnots;
import GarlicKnots.GarlicKnotsSize;

import java.util.Scanner;

public class KnotsMenu {

    public GarlicKnots displayMenu(Scanner read) {

        GarlicKnotsSize size = null;

        System.out.println("""
       .-~~~~-.   .-~~~~-.
      /  .--.  \\ /  .--.  \\
     |  (    )  X  (    )  |
      \\  '--'  / \\  '--'  /
       '-.    /   \\    .-'
          '--'-----'--'
    """);

        while (size == null) {
            System.out.println();
            System.out.println(" +=============================================+");
            System.out.println(" |                GARLIC KNOTS                 |");
            System.out.println(" +=============================================+");
            System.out.println("   [1]  Small    $1.50");
            System.out.println("   [2]  Medium   $2.50");
            System.out.println("   [3]  Large    $3.50");
            System.out.println(" -----------------------------------------------");
            System.out.print(" >> Choose a serving size: ");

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
