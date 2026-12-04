package Menus;

import Ordering.Order;

import java.util.Scanner;

public class Application {
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        boolean running;

        System.out.println("""
     +=============================================+
     |                                             |
     |      #####   ##     ##   #####    #####     |
     |     ##       ###   ###  ##       ##         |
     |     ##       ## # # ##   ####     ####      |
     |     ##       ##  #  ##      ##       ##     |
     |      #####   ##     ##  #####    #####      |
     |                                             |
     |              ~ CutMeSomeSlice ~             |
     |                                             |
     +=============================================+
    """);

        System.out.println("Welcome in!");
        do {
            System.out.println();
            System.out.println(" +=============================================+");
            System.out.println(" |                  MAIN MENU                  |");
            System.out.println(" +=============================================+");
            System.out.println("   [1]  New Order");
            System.out.println("   [2]  Exit");
            System.out.println(" -----------------------------------------------");
            System.out.print(" >> Choose an option: ");

            String choice = read.nextLine();

            switch (choice) {
                case "1" -> {
                    Order order = new Order(); // making new order object before passing it
                    OrderMenu orderMenu = new OrderMenu(); // making new order menu to pass inside.
                    orderMenu.displayMenu(order, read);
                }
                case "2" -> {
                    System.out.println();
                    System.out.println(" +=============================================+");
                    System.out.println("        Thanks for visiting CutMeSomeSlice!");
                    System.out.println(" +=============================================+");
                }
                default -> System.out.println("Invalid choice. Try again.");
            }

            running = !choice.equals("2");

        } while (running);

        read.close();
    }
}