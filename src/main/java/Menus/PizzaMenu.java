package Menus;

import Ordering.Order;
import Pizza.BaseOptions.CrustType;
import Pizza.BaseOptions.PizzaSize;
import Pizza.BaseOptions.Sauce;
import Pizza.BaseOptions.Side;
import Pizza.Pizza;
import Pizza.Toppings.Topping;
import Pizza.Toppings.ToppingSelection;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import static Pizza.BaseOptions.PizzaSize.*;

public class PizzaMenu {

    public Pizza displayMenu(Scanner read) {

//        Having the user choose pizza size
        PizzaSize size = null;

        while (size == null) {
            System.out.println("=== Pizza Size ===");
            System.out.println("1. Personal - 8\"");
            System.out.println("2. Medium - 12\"");
            System.out.println("3. Large - 16\"");
            System.out.println("What size would you like? ");

            String choice = read.nextLine();

            size = switch (choice) {
                case "1" -> PERSONAL;
                case "2" -> MEDIUM;
                case "3" -> LARGE;
                default -> null;
            };

            if (size == null) {
                System.out.println("Please enter a valid size");
            }
        }
//        Having the user choose crust type
        CrustType crustType = null;

        while (crustType == null) {
            System.out.println("\n=== Crust Type ===");
            System.out.println("1. Thin");
            System.out.println("2. Regular");
            System.out.println("3. Thick");
            System.out.println("4. Cauliflower");
            System.out.println("Choose your crust: ");

            String crustChoice = read.nextLine();

            crustType = switch (crustChoice) {
                case "1" -> CrustType.THIN;
                case "2" -> CrustType.REGULAR;
                case "3" -> CrustType.THICK;
                case "4" -> CrustType.CAULIFLOWER;
                default -> null;
            };

            if (crustType == null) {
                System.out.println("Please enter a valid crust type");
            }
        }

//        Has the user choose if they want stuffed crust.
        boolean stuffedCrust = false;

        while (true) {
            System.out.println("\nWould you like stuffed crust?");
            System.out.println("1. Yes");
            System.out.println("2. No");
            System.out.println("Choose an option: ");

            String stuffedChoice = read.nextLine();

            if (stuffedChoice.equals("1")) {
                stuffedCrust = true;
                break;
            } else if (stuffedChoice.equals("2")) {
                stuffedCrust = false;
                break;
            } else  {
                System.out.println("Please enter a valid option");
            }
        }

        List<ToppingSelection> toppings = new ArrayList<>();
        List<Topping> selectedToppings = new ArrayList<>();

        boolean addingToppings = true;

        while (addingToppings) {
            System.out.println("\n=== Toppings ===");

            Topping[] availableToppings = Topping.values();

            for (int i = 0; i < availableToppings.length; i++) {
                Topping topping = availableToppings[i];

                System.out.println(
                        (i + 1) + ". " + topping.name()
                        + " (" + topping.getCategory() + ")"
                );
            }

            System.out.println("0. Done");
            System.out.println("Choose a topping: ");

            String toppingChoice = read.nextLine();

            if (toppingChoice.equals("0")) {
                addingToppings = false;
                continue;
            }

            int selection;

            try {
                selection = Integer.parseInt(toppingChoice);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid selection");
                continue;
            }
            if (selection < 1 || selection > availableToppings.length) {
                System.out.println("Please enter a valid selection");
                continue;
            }
            Topping selectedTopping = availableToppings[selection - 1];

            if (selectedToppings.contains(selectedTopping)) {
                System.out.println("Please choose another topping");
                continue;
            }

            selectedToppings.add(selectedTopping);

            int extraPortions = -1;

            while (extraPortions < 0) {
                System.out.println("How many extra portions?");

                try {
                    extraPortions = Integer.parseInt(read.nextLine());

                    if (extraPortions < 0) {
                        System.out.println("Enter 0 or amount of extra portions");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Please enter a valid amount of extra portions");
                }

                toppings.add(new ToppingSelection(
                        selectedTopping,
                        extraPortions + 1
                ));

                System.out.println(selectedTopping.name() + " added!");
            }
        }

//        After the customer is done deciding, we will push their pizza order out.
        return new Pizza(
                size,
                crustType,
                stuffedCrust,
                toppings,
                new ArrayList<Sauce>(),
                new ArrayList<Side>()
        );
    }
}
