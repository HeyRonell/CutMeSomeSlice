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

        while (size == null) {
            System.out.println("=== Drink Menu ===");
            System.out.println("1. Small");
            System.out.println("2. Medium");
            System.out.println("3. Large");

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
            System.out.println("==== Flavor Selection ====");

            Flavors[] availableFlavors = Flavors.values(); // retrieve all flavor enums

            for (int i = 0; i < availableFlavors.length; i++) {
                System.out.println((i + 1) + ". " + availableFlavors[i].getDisplayName());
            }

            System.out.println("Choose your beverage flavor: ");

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
