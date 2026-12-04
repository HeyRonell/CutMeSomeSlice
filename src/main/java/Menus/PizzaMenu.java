
package Menus;

import Pizza.BaseOptions.CrustType;
import Pizza.BaseOptions.PizzaSize;
import Pizza.BaseOptions.Sauce;
import Pizza.BaseOptions.Side;
import Pizza.Pizza;
import Pizza.Toppings.Topping;
import Pizza.Toppings.ToppingSelection;
import SpecialtyPizzas.Margherita;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PizzaMenu {

    public Pizza displayMenu(Scanner read) {

        // Having the user choose pizza size
        PizzaSize size = choosePizzaSize(read);

        // Having the user choose crust type
        CrustType crustType = chooseCrustType(read);

        // Having the user choose if they want stuffed crust
        boolean stuffedCrust = chooseStuffedCrust(read);

        // Adding toppings onto the pizza
        List<ToppingSelection> toppings =
                chooseToppings(read, new ArrayList<>());

        // Adding sauce selection
        List<Sauce> sauces = chooseSauces(read);

        // Adding sides to the selection
        List<Side> sides = chooseSides(read);

        // Creating the completed pizza
        return new Pizza(
                size,
                crustType,
                stuffedCrust,
                toppings,
                sauces,
                sides
        );
    }

    // Pizza Size Method
    private PizzaSize choosePizzaSize(Scanner read) {
        PizzaSize size = null;

        System.out.println(" _________________________\n" +
                "(=========================)\n" +
                        " \\ o  o  .  .  .  o  o  ./\n" +
                        "  \\ .  o        .  o  o /\n" +
                        "   \\ o  .  .  .     o  /\n" +
                        "    \\ o        .  O  O/\n" +
                        "     \\ o        .  O /\n" +
                        "      \\       o  O  /\n" +
                        "       \\ O  O  .  ./\n" +
                        "        \\       . /\n" +
                        "         \\ O     /\n" +
                        "          \\ o   /\n" +
                        "           \\ . /\n" +
                        "            \\ /\n" +
                        "             V\n" +
                        "\n");

        while (size == null) {
            System.out.println();
            System.out.println(" +=============================================+");
            System.out.println(" |                 PIZZA SIZE                  |");
            System.out.println(" +=============================================+");
            System.out.println("   [1]  Personal        $8.50");
            System.out.println("   [2]  Medium          $12.00");
            System.out.println("   [3]  Large           $16.50");
            System.out.println(" -----------------------------------------------");
            System.out.print(" >> What size would you like? ");

            String choice = read.nextLine();

            size = switch (choice) {
                case "1" -> PizzaSize.PERSONAL;
                case "2" -> PizzaSize.MEDIUM;
                case "3" -> PizzaSize.LARGE;
                default -> null;
            };

            if (size == null) {
                System.out.println("Please enter a valid size.");
            }
        }

        return size;
    }

    // Crust Type Method
    private CrustType chooseCrustType(Scanner read) {
        CrustType crustType = null;

        while (crustType == null) {
            System.out.println();
            System.out.println(" +=============================================+");
            System.out.println(" |                 CRUST TYPE                  |");
            System.out.println(" +=============================================+");
            System.out.println("   [1]  Thin");
            System.out.println("   [2]  Regular");
            System.out.println("   [3]  Thick");
            System.out.println("   [4]  Cauliflower");
            System.out.println(" -----------------------------------------------");
            System.out.print(" >> What crust would you like? ");

            String choice = read.nextLine();

            crustType = switch (choice) {
                case "1" -> CrustType.THIN;
                case "2" -> CrustType.REGULAR;
                case "3" -> CrustType.THICK;
                case "4" -> CrustType.CAULIFLOWER;
                default -> null;
            };

            if (crustType == null) {
                System.out.println("Please enter a valid crust type.");
            }
        }

        return crustType;
    }

    // Stuffed Crust Method
    private boolean chooseStuffedCrust(Scanner read) {
        while (true) {
            System.out.println();
            System.out.println(" +=============================================+");
            System.out.println(" |                STUFFED CRUST                |");
            System.out.println(" +=============================================+");
            System.out.println(" -----------------------------------------------");
            System.out.print(" >> Would you like stuffed crust? (Y/N) ");
            String choice = read.nextLine().trim().toLowerCase();

            switch (choice) {
                case "yes":
                case "y":
                    return true;

                case "no":
                case "n":
                    return false;

                default:
                    System.out.println("Please enter yes or no.");
            }
        }
    }

    // Toppings Method
    private List<ToppingSelection> chooseToppings(
            Scanner read,
            List<ToppingSelection> initialToppings) {

        List<ToppingSelection> toppings =
                new ArrayList<>(initialToppings);

        List<Topping> selectedToppings = new ArrayList<>();

        // Track toppings already included in the pizza
        for (ToppingSelection selection : toppings) {
            selectedToppings.add(selection.getTopping());
        }

        boolean addingToppings = true;

        while (addingToppings) {
            Topping[] availableToppings = Topping.values();

            System.out.println();
            System.out.println(" +=============================================+");
            System.out.println(" |                  TOPPINGS                   |");
            System.out.println(" +=============================================+");

            for (int i = 0; i < availableToppings.length; i++) {
                Topping topping = availableToppings[i];

                System.out.println(
                        (i + 1) + ". " + topping.getDisplayName()
                                + " (" + topping.getCategory() + ")"
                );
            }

            System.out.println("0. Done");
            System.out.println("Choose a topping:");

            String toppingChoice = read.nextLine();

            if (toppingChoice.equals("0")) {
                addingToppings = false;
                continue;
            }

            int selection;

            try {
                selection = Integer.parseInt(toppingChoice);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid selection.");
                continue;
            }

            if (selection < 1 || selection > availableToppings.length) {
                System.out.println("Please enter a valid selection.");
                continue;
            }

            Topping selectedTopping = availableToppings[selection - 1];

            if (selectedToppings.contains(selectedTopping)) {
                System.out.println("Please choose another topping.");
                continue;
            }

            int extraPortions = -1;

            while (extraPortions < 0) {
                System.out.println(" -----------------------------------------------");
                System.out.print(" >> How many extra portions? (0 for none) ");

                try {
                    extraPortions = Integer.parseInt(read.nextLine());

                    if (extraPortions < 0) {
                        System.out.println(
                                "Enter 0 or an amount of extra portions."
                        );
                    }
                } catch (NumberFormatException e) {
                    System.out.println(
                            "Please enter a valid amount of extra portions."
                    );
                }
            }

            toppings.add(new ToppingSelection(
                    selectedTopping,
                    extraPortions + 1
            ));

            selectedToppings.add(selectedTopping);

            System.out.println(selectedTopping.getDisplayName() + " added!");
        }

        return toppings;
    }

    // Sauces Method
    private List<Sauce> chooseSauces(Scanner read) {

        List<Sauce> sauces = new ArrayList<>();

        boolean addingSauces = true;

        while (addingSauces) {
            System.out.println();
            System.out.println(" +=============================================+");
            System.out.println(" |                   SAUCES                    |");
            System.out.println(" +=============================================+");

            Sauce[] availableSauces = Sauce.values();

            for (int i = 0; i < availableSauces.length; i++) {
                System.out.println(
                        (i + 1) + ". "
                                + availableSauces[i].getDisplayName()
                );
            }

            System.out.println("   [0]  Done");
            System.out.println(" -----------------------------------------------");
            System.out.print(" >> Choose a sauce: ");

            String sauceChoice = read.nextLine();

            if (sauceChoice.equals("0")) {
                addingSauces = false;
                continue;
            }

            int selection;

            try {
                selection = Integer.parseInt(sauceChoice);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid selection.");
                continue;
            }

            if (selection < 1 || selection > availableSauces.length) {
                System.out.println("Please enter a valid selection.");
                continue;
            }

            Sauce selectedSauce = availableSauces[selection - 1];

            if (sauces.contains(selectedSauce)) {
                System.out.println("You've already selected that sauce.");
                continue;
            }

            sauces.add(selectedSauce);

            System.out.println(selectedSauce.getDisplayName() + " added!");
        }

        return sauces;
    }

    // Sides Method
    private List<Side> chooseSides(Scanner read) {

        List<Side> sides = new ArrayList<>();

        boolean addingSides = true;

        while (addingSides) {
            Side[] availableSides = Side.values();

            System.out.println();
            System.out.println(" +=============================================+");
            System.out.println(" |                    SIDES                    |");
            System.out.println(" +=============================================+");

            for (int i = 0; i < availableSides.length; i++) {
                System.out.println(
                        (i + 1) + ". " + availableSides[i].getDisplayName()
                );
            }

            System.out.println("   [0]  Done");
            System.out.println(" -----------------------------------------------");
            System.out.print(" >> Choose a side: ");

            String sideChoice = read.nextLine();

            if (sideChoice.equals("0")) {
                addingSides = false;
                continue;
            }

            int selection;

            try {
                selection = Integer.parseInt(sideChoice);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid selection.");
                continue;
            }

            if (selection < 1 || selection > availableSides.length) {
                System.out.println("Please enter a valid selection.");
                continue;
            }

            Side selectedSide = availableSides[selection - 1];

            if (sides.contains(selectedSide)) {
                System.out.println("You've already selected that side.");
                continue;
            }

            sides.add(selectedSide);

            System.out.println(selectedSide.getDisplayName() + " added!");
        }

        return sides;
    }

//        Method to allow us to create a new specialty pizza with default toppings in mind.
//    public Pizza createSpecialtyPizza(Scanner read) {
//
//        PizzaSize size = choosePizzaSize(read);
//        CrustType crustType = chooseCrustType(read);
//        boolean stuffedCrust = chooseStuffedCrust(read);
//
//        List<ToppingSelection> toppings =
//                chooseToppings(read, Margherita.defaultToppings());
//
//        List<Sauce> sauces = chooseSauces(read);
//        List<Side> sides = chooseSides(read);
//
//        return new Margherita(
//                size,
//                crustType,
//                stuffedCrust,
//                toppings,
//                sauces,
//                sides
//        );
//    }

}
