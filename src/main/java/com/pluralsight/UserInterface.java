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
            System.out.println("\nCurrent Order:");
            for (Product product : order.getProducts()) {
                System.out.println(product.getName());
            }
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
                ordering = checkout(order);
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
        int sizeChoice = scanner.nextInt();
        scanner.nextLine();

        String size = "";

        if (sizeChoice == 1) {
            size = "Personal";
        } else if (sizeChoice == 2) {
            size = "Medium";
        } else if (sizeChoice == 3) {
            size = "Large";
        } else {
            System.out.println("Invalid choice. Please try again.");
            return;
        }
        Pizza pizza = new Pizza(size, crust);

        boolean addingMeat = true;
        while (addingMeat) {
            System.out.println("Select your meat toppings:");
            System.out.println("\n1) Pepperoni");
            System.out.println("2) Sausage");
            System.out.println("3) Ham");
            System.out.println("4) Bacon");
            System.out.println("5) Chicken");
            System.out.println("6) Meatball");
            System.out.println("0) Done adding meat");
            System.out.print("Enter your choice: ");
            int meatChoice = scanner.nextInt();
            scanner.nextLine();
            String meat = "";

            if (meatChoice == 1) {
                meat = "Pepperoni";
            } else if (meatChoice == 2) {
                meat = "Sausage";
            } else if (meatChoice == 3) {
                meat = "Ham";
            } else if (meatChoice == 4) {
                meat = "Bacon";
            } else if (meatChoice == 5) {
                meat = "Chicken";
            } else if (meatChoice == 6) {
                meat = "Meatball";
            } else if (meatChoice == 0) {
                System.out.println("Your done adding meat.");
                addingMeat = false;
            } else {
                System.out.println("Invalid choice. Please try again.");
            }
            if (!meat.isEmpty()) {
                System.out.print("Would you like extra meat? (Y/N): ");
                String extraChoice = scanner.nextLine();
                boolean extra = false;

                if (extraChoice.equalsIgnoreCase("Y")) {
                    extra = true;
                }
                Topping topping = new Topping(meat, "Meat", extra);
                pizza.addTopping(topping);
            }
        }
        boolean addingCheese = true;
        while (addingCheese) {
            System.out.println("Select your cheese toppings:");
            System.out.println("\n1) Mozzarella");
            System.out.println("2) Parmesan");
            System.out.println("3) Ricotta");
            System.out.println("4) Goat Cheese");
            System.out.println("5) Feta");
            System.out.println("0) Done adding cheese");
            System.out.println("\nEnter your choice: ");
            int cheeseChoice = scanner.nextInt();
            scanner.nextLine();
            String cheese = "";

            if (cheeseChoice == 1) {
                cheese = "Mozzarella";
            } else if (cheeseChoice == 2) {
                cheese = "Parmesan";
            } else if (cheeseChoice == 3) {
                cheese = "Ricotta";
            } else if (cheeseChoice == 4) {
                cheese = "Goat Cheese";
            } else if (cheeseChoice == 5) {
                cheese = "Feta";
            } else if (cheeseChoice == 0) {
                System.out.println("Your done adding cheese.");
                addingCheese = false;
            } else {
                System.out.println("Invalid choice. Please try again.");
            }
            if (!cheese.isEmpty()) {
                System.out.print("Would you like extra cheese? (Y/N): ");
                String extraChoice = scanner.nextLine();
                boolean extra = false;
                if (extraChoice.equalsIgnoreCase("Y")) {
                    extra = true;
                }
                Topping topping = new Topping(cheese, "Cheese", extra);
                pizza.addTopping(topping);
            }
        }
        boolean addingRegular = true;

        while (addingRegular) {
            System.out.println("Select your regular toppings: ");
            System.out.println("\n1) Onions");
            System.out.println("2) Mushrooms");
            System.out.println("3) Bell Peppers");
            System.out.println("4) Olives");
            System.out.println("5) Tomatoes");
            System.out.println("6) Spinach");
            System.out.println("7) Basil");
            System.out.println("8) Pineapple");
            System.out.println("9) Anchovies");
            System.out.println("0) Done adding regular toppings");
            System.out.print("\nEnter your choice: ");
            int regularChoice = scanner.nextInt();
            scanner.nextLine();
            String regular = "";

            if (regularChoice == 1) {
                regular = "Onions";
            } else if (regularChoice == 2) {
                regular = "Mushrooms";
            } else if (regularChoice == 3) {
                regular = "Bell Peppers";
            } else if (regularChoice == 4) {
                regular = "Olives";
            } else if (regularChoice == 5) {
                regular = "Tomatoes";
            } else if (regularChoice == 6) {
                regular = "Spinach";
            } else if (regularChoice == 7) {
                regular = "Basil";
            } else if (regularChoice == 8) {
                regular = "Pineapple";
            } else if (regularChoice == 9) {
                regular = "Anchovies";
            } else if (regularChoice == 0) {
                System.out.println("Your done adding regular toppings.");
                addingRegular = false;
            } else {
                System.out.println("Invalid choice. Please try again.");
            }
            if (!regular.isEmpty()) {
                System.out.print("Would you like extra Regular toppings (Y/N): ");
                String regularExtra = scanner.nextLine();
                boolean extra = false;
                if (regularExtra.equalsIgnoreCase("Y")) {
                    extra = true;
                }
                Topping topping = new Topping(regular, "Regular", extra);
                pizza.addTopping(topping);
            }
        }
        boolean addingSauce = true;

        while (addingSauce) {
            System.out.println("Select your sauces:");
            System.out.println("\n1) Marinara");
            System.out.println("2) Alfredo");
            System.out.println("3) Pesto");
            System.out.println("4) BBQ");
            System.out.println("5) Buffalo");
            System.out.println("6) Olive Oil");
            System.out.println("0) Done adding sauces");
            System.out.print("\nEnter your choice: ");
            int sauceChoice = scanner.nextInt();
            scanner.nextLine();
            String sauce = "";

            if (sauceChoice == 1) {
                sauce = "Marinara";
            } else if (sauceChoice == 2) {
                sauce = "Alfredo";
            } else if (sauceChoice == 3) {
                sauce = "Pesto";
            } else if (sauceChoice == 4) {
                sauce = "BBQ";
            } else if (sauceChoice == 5) {
                sauce = "Buffalo";
            } else if (sauceChoice == 6) {
                sauce = "Olive Oil";
            } else if (sauceChoice == 0) {
                System.out.println("Your done adding sauces.");
                addingSauce = false;
            } else {
                System.out.println("Invalid choice. Please try again.");
            }
            if (!sauce.isEmpty()) {
                pizza.addSauce(sauce);
            }

        }
        boolean addingSide = true;
        while (addingSide) {
            System.out.println("Select your sides:");
            System.out.println("\n1) Red Pepper Flakes");
            System.out.println("2) Parmesan");
            System.out.println("0) Done adding sides");
            System.out.println("\nEnter your choice: ");
            int sideChoice = scanner.nextInt();
            scanner.nextLine();
            String side = "";

            if (sideChoice == 1) {
                side = "Red Pepper Flakes";
            } else if (sideChoice == 2) {
                side = "Parmesan";
            } else if (sideChoice == 0) {
                System.out.println("Your done adding sides.");
                addingSide = false;
            } else {
                System.out.println("Invalid choice. Please try again.");
            }
            if (!side.isEmpty()) {
                pizza.addSide(side);
            }
        }
        System.out.print("Would you liked stuffed crust? (Y/N): ");
        String stuffedChoice = scanner.nextLine();
        if (stuffedChoice.equalsIgnoreCase("Y")) {
            pizza.setStuffedCrust(true);
        }
        order.addProduct(pizza);
        System.out.println("Pizza has been successfully added to your order!");
    }

    private void addDrink(Order order) {
        System.out.println("Select your drink size:");
        System.out.println("\n1) Small ($2.00)");
        System.out.println("2) Medium ($2.50)");
        System.out.println("3) Large ($3.00)");
        System.out.print("\nEnter your choice: ");
        int sizeChoice = scanner.nextInt();
        scanner.nextLine();
        String size = "";

        if (sizeChoice == 1) {
            size = "Small";
        } else if (sizeChoice == 2) {
            size = "Medium";
        } else if (sizeChoice == 3) {
            size = "Large";
        } else {
            System.out.println("Invalid choice. Please try again.");
            return;
        }
        System.out.println("Select your drink flavor:");
        System.out.println("\n1) Coca-Cola");
        System.out.println("2) Sprite");
        System.out.println("3) Fanta");
        System.out.println("4) Dr. Pepper");
        System.out.println("5) Water");
        System.out.println("\nEnter your choice: ");
        int flavorChoice = scanner.nextInt();
        scanner.nextLine();
        String flavor = "";

        if (flavorChoice == 1) {
            flavor = "Coca-Cola";
        } else if (flavorChoice == 2) {
            flavor = "Sprite";
        } else if (flavorChoice == 3) {
            flavor = "Fanta";
        } else if (flavorChoice == 4) {
            flavor = "Dr. Pepper";
        } else if (flavorChoice == 5) {
            flavor = "water";
        } else {
            System.out.println("Invalid choice. Please try again.");
            return;
        }
        Drink drink = new Drink(size, flavor);
        order.addProduct(drink);
        System.out.println("Drink has been successfully added to your order!");

    }

    private void addGarlicKnots(Order order) {
        GarlicKnots garlicKnots = new GarlicKnots();
        order.addProduct(garlicKnots);
        System.out.println("Garlic Knots have been successfully added to the order");
    }

    private boolean checkout(Order order) {
        if (order.getProducts().isEmpty()) {
            System.out.println("Your order is empty ");
            return true;
        }
        System.out.println("================================");
        System.out.println("        ORDER SUMMARY");
        System.out.println("================================");
        for (Product product : order.getProducts()) {
            System.out.println(product.getName());
            if (product instanceof Pizza) {
                Pizza pizza = (Pizza) product;
                System.out.println("Size: " + pizza.getSize());
                System.out.println("Crust: " + pizza.getCrust());
                for (Topping topping : pizza.getToppings()) {
                    System.out.print("Topping: " + topping.getName());
                    if (topping.isExtra()) {
                        System.out.print(" (Extra)");
                    }
                    System.out.println();
                }
                for (String sauce : pizza.getSauces()) {
                    System.out.println("Sauce: " + sauce);
                }
                for (String side : pizza.getSides()) {
                    System.out.println("Side: " + side);
                }
                if (pizza.isStuffedCrust()) {
                    System.out.println("Stuffed Crust: Yes");
                }
            } else if (product instanceof Drink) {
                Drink drink = (Drink) product;
                System.out.println("Size: " + drink.getSize());
                System.out.println("Flavor: " + drink.getFlavor());
            }

            System.out.println("Price: $" + product.getPrice());


        }
        System.out.println("----------------------------------");
        System.out.println("Total: $" + order.getTotal());

        System.out.println("\n\n1) Confirm Order");
        System.out.println("0) cancel Order");
        System.out.print("\nEnter your choice: ");
        int orderChoice = scanner.nextInt();
        scanner.nextLine();

        if (orderChoice == 1) {
            ReceiptFileManager receiptFileManager = new ReceiptFileManager();
            receiptFileManager.saveReceipt(order);
            return false;
        } else if (orderChoice == 0) {
            System.out.println("Order has been canceled.");
            return false;
        } else {
            System.out.println("Invalid choice. Please try again.");
            return true;
        }

    }


}
