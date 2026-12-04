package Menus;

import Drinks.Drink;
import GarlicKnots.GarlicKnots;
import Ordering.Order;
import Ordering.OrderDescriptionFormatter;
import Ordering.OrderItem;
import Ordering.OrderStatus;
import Pizza.Pizza;
import com.CMSS.ReceiptService;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;

public class OrderMenu {
    private final ReceiptService receiptService = new ReceiptService();


    public void displayMenu(Order order, Scanner read) {
        boolean ordering = true;
        do {
            System.out.println();
            System.out.println(" +=============================================+");
            System.out.println(" |                 ORDER MENU                  |");
            System.out.println(" +=============================================+");
            System.out.println("   [1]  Add Pizza");
            System.out.println("   [2]  Add Drink");
            System.out.println("   [3]  Add Garlic Knots");
            System.out.println("   [4]  Checkout");
            System.out.println("   [5]  Cancel Order");
            System.out.println("   Items in order: " + order.getItems().size()
                    + "   |   Total: $" + order.getTotal());
            System.out.println(" -----------------------------------------------");
            System.out.print(" >> Choose an option: ");

            String choice = read.nextLine();

            switch (choice) {
                case "1" -> addPizza(order, read);
                case "2" -> addDrink(order, read);
                case "3" -> addKnots(order, read);
                case "4" -> {
                    checkout(order, read);
                    if (order.getStatus() == OrderStatus.COMPLETED) {
                        ordering = false;
                    }
                }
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

    private void displayOrderSummary(Order order) {
            System.out.println();
            System.out.println(" +=============================================+");
            System.out.println(" |                ORDER SUMMARY                |");
            System.out.println(" +=============================================+");

        List<OrderItem>  items = order.getItems();
        OrderDescriptionFormatter formatter = new OrderDescriptionFormatter();

        if (items.isEmpty()) {
            System.out.println("No items have been added!");
        } else  {
            for (int i = items.size() - 1; i >= 0; i--) {
                System.out.println(items.get(i).getDescription());
                System.out.println("-----------------------------");

            }
        }

        System.out.println("Order Total: $" + order.getTotal());
        System.out.println("===================================");
    }

    private void checkout(Order order, Scanner read) {

        if (order.isEmpty()) {
            System.out.println("Your order is empty. Please add an item before checkout.");
            return;
        }

        displayOrderSummary(order);

        System.out.println(" -----------------------------------------------");
        System.out.print(" >> Would you like to complete this order? (Y/N) ");
        String confirmation = read.nextLine().trim();

        if (confirmation.equalsIgnoreCase("Y")) {
            order.complete(); //changes our status to be complete
            System.out.println();
            System.out.println(" +=============================================+");
            System.out.println(" |               ORDER COMPLETE                |");
            System.out.println(" +=============================================+");
            System.out.println("         Thank you for your purchase!");
            System.out.println(" +=============================================+");

            try {
                Path receiptPath = receiptService.createReceipt(order);
                System.out.println("Receipts saved to: " + receiptPath);
            } catch (IOException e) {
                System.out.println(
                        "The order was completed, but we could not be saved."
                );
            }
        } else if (confirmation.equalsIgnoreCase("N")) {
            System.out.println("Checkout cancelled. You can continue ordering.");
        } else  {
            System.out.println("Invalid input. Returning to the menu.");
        }


    }
}

