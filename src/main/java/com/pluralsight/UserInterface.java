package com.pluralsight;

import java.util.Scanner;

public class UserInterface {

    private Scanner scanner;

    public UserInterface() {
        scanner = new Scanner(System.in);
    }

    public void display() {
        boolean running = true;

        while (running) {
            running = homeScreen();
        }

    }

    private boolean homeScreen() {
        System.out.println("===================================");
        System.out.println("   Welcome to Sicilianos Pizza!");
        System.out.println("===================================");
        System.out.println("1) New Order");
        System.out.println("0) Exit");
        System.out.print("Enter your choice: ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        if (choice == 1) {
            Order order = new Order();
            orderScreen(order);
        } else if (choice == 0) {
            System.out.println("Thank you for visiting Sicilianos Pizza!");
            return false;

        } else {
            System.out.println("Invalid choice. Please try again.");
        }

        return true;

    }

    private void orderScreen(Order order) {
        boolean ordering = true;
        while (ordering) {
            System.out.println("=================================");
            System.out.println("           ORDER MENU");
            System.out.println("=================================");
            System.out.println("\n1) Add Pizza");
            System.out.println("2) Add Drink");
            System.out.println("3) Add Garlic Knots");
            System.out.println("4) Checkout");
            System.out.println("0) Cancel order");
            System.out.print("\nEnter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                addPizza(order);
            } else if (choice == 2) {
                addDrink(order);
            } else if (choice == 3) {
                addGarlicKnots(order);
            } else if (choice == 4) {
                checkout(order);
            } else if (choice == 0) {
                System.out.println("Order canceled.");
                ordering = false;
            } else {
                System.out.println("Invalid choice. Please try again.");
            }


        }


    }

    private void addPizza(Order order) {
        System.out.println("Select your crust: ");
        System.out.println("\n1) Thin");
        System.out.println("2) Regular");
        System.out.println("3) Thick");
        System.out.println("4) Cauliflower");
        System.out.print("\nEnter your choice: ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        String crust = "";

        if (choice == 1) {
            crust = "Thin";
        } else if (choice == 2) {
            crust = "Regular";

        } else if (choice == 3) {
            crust = "Thick";
        } else if (choice == 4) {
            crust = "Cauliflower";
        } else {
            System.out.println("Invalid choice. Please try again.");
            return;
        }
        System.out.println("Select your pizza size: ");
        System.out.println("\n1) Personal (8In)");
        System.out.println("2) Medium (12In)");
        System.out.println("3) Large (16In)");
        System.out.println("\nEnter your choice: ");

    }

    private void addDrink(Order order) {

    }

    private void addGarlicKnots(Order order) {

    }

    private void checkout(Order order) {

    }


}
