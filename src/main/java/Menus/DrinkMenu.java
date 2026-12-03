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

        List<Flavors> flavor = new ArrayList<>();

        while (flavor == null) {
            System.out.println("=== Flavors Menu ===");

            Flavors[] availableFlavors = Flavors.values();


        }


        return new Drink(size, flavor);
    }
}
