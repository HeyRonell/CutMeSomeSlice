package Menus;

import Drinks.Drink;
import Drinks.DrinkSize;
import Drinks.Flavors;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DrinkMenu {

    public Drink displayMenu(Scanner read) {

//        Have the user choose Drink Size
        DrinkSize size = null;

        System.out.println("""
                  ||
                  ||
        __________||_________
       (_____________________)
       | o    .    O    .   o|
       | .   O    o    .   . |
       |~~~~~~~~~~~~~~~~~~~~~|
       |     C  M  S  S      |
       |~~~~~~~~~~~~~~~~~~~~~|
       | o   .   O   .  o    |
       \\|  .   o    .   O  |/
        \\__________________/

           Grab a Drink!
        """);

        while (size == null) {
            System.out.println();
            System.out.println(" +=============================================+");
            System.out.println(" |                 DRINK SIZE                  |");
            System.out.println(" +=============================================+");
            System.out.println("   [1]  Small    $2.00");
            System.out.println("   [2]  Medium   $2.50");
            System.out.println("   [3]  Large    $3.00");
            System.out.println(" -----------------------------------------------");
            System.out.print(" >> Choose a size: ");

            String choice  = read.nextLine();

            size = switch (choice) {
                case "1" -> DrinkSize.SMALL;
                case "2" -> DrinkSize.MEDIUM;
                case "3" -> DrinkSize.LARGE;
                default -> null;
            };

            if (size == null) {
                System.out.println("Invalid choice");
            }

        }

//        Have the user choose Flavor

        Flavors flavor = null;

        boolean addingFlavor = true;

        while (flavor == null) {
            System.out.println();
            System.out.println(" +=============================================+");
            System.out.println(" |              FLAVOR SELECTION               |");
            System.out.println(" +=============================================+");

            Flavors[] availableFlavors = Flavors.values(); // retrieve all flavor enums

            for (int i = 0; i < availableFlavors.length; i++) {
                System.out.println((i + 1) + ". " + availableFlavors[i].getDisplayName());
            }

            System.out.println(" -----------------------------------------------");
            System.out.print(" >> Choose your beverage flavor: ");

            String flavorChoice = read.nextLine();

            int selection;

            try {
                selection = Integer.parseInt(flavorChoice);
            } catch (NumberFormatException e) {
                System.out.println("Please input a valid number.");
                continue;
            }

            if (selection < 1 || selection > availableFlavors.length) {
                System.out.println("Please input a valid number.");
                continue;
            }

            flavor = availableFlavors[selection - 1];

        }

        return new Drink(size, flavor);
    }
}
