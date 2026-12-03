package Menus;

import Drinks.Drink;
import GarlicKnots.GarlicKnots;
import Ordering.Order;
import Pizza.Pizza;

import java.util.Scanner;

public class OrderMenu {
    public void displayMenu(Order order, Scanner read) {
        boolean ordering = true;
        do {
            System.out.println("\n=== ORDER MENU ===");
            System.out.println("1. Add Pizza");
            System.out.println("2. Add Drink");
            System.out.println("3. Add Garlic Knots");
            System.out.println("4. Checkout");
            System.out.println("5. Cancel Order");
            System.out.print("Choose an option: ");

            String choice = read.nextLine();

            switch (choice) {
                case "1" -> addPizza(order, read);
                case "2" -> addDrink(order, read);
                case "3" -> addKnots(order, read);
                case "4" -> System.out.println("Checkout");
                case "5" -> {
                    order.cancel();
                    ordering = false;
                    System.out.println("Order has been cancelled.");
                }
                default -> System.out.println("Invalid choice.");
            }
        } while (ordering);
    }
    private void addPizza(Order order, Scanner read) {
        PizzaMenu pizzaMenu = new PizzaMenu();
        Pizza pizza = pizzaMenu.displayMenu(read);

        if (pizza != null) {
            order.addItem(pizza);
            System.out.println("Your pizza has been added!");
            System.out.println("------------------------------");
            System.out.println(pizza.getDescription());
            System.out.println("===============================");
            System.out.println("Your pizza cost: $" + pizza.getPrice());
            System.out.println("================================");
        }
    }

    private void addDrink(Order order, Scanner read) {
        DrinkMenu drinkMenu = new DrinkMenu();
        Drink drink = drinkMenu.displayMenu(read);

        if (drink != null) {
            order.addItem(drink);
            System.out.println("Your drink has been added!");
            System.out.println("-------------------------------");
            System.out.println(drink.getDescription());
            System.out.println("Your drink cost: $" + drink.getPrice());
            System.out.println("==============================");
        }
    }

    private void addKnots(Order order, Scanner read) {
        KnotsMenu knotsMenu = new KnotsMenu();
        GarlicKnots knots = knotsMenu.displayMenu(read);

        if (knots != null) {
            order.addItem(knots);
            System.out.println("Your knots has been added!");
            System.out.println("-------------------------------");
            System.out.println(knots.getDescription());
            System.out.println("==============================");
            System.out.println("Your knots cost: $" + knots.getPrice());
            System.out.println("===============================");
        }
    }
}
