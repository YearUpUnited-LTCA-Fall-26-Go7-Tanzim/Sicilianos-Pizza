# Sicilianos Pizza

## Project Description

Sicilianos Pizza is a Java-based console application that allows customers to create and customize their own pizza orders. Customers can select different pizza sizes, crusts, toppings, sauces, and sides, as well as add drinks and garlic knots to their orders.

The application automatically calculates prices, displays an order summary, and generates a receipt when the customer confirms their order.

This project demonstrates object-oriented programming concepts such as inheritance, polymorphism, encapsulation, abstraction, interfaces, and class composition. It also uses file handling and input validation to create a functional ordering system.

## Features

Create and customize multiple pizzas in a single order.

Choose between three pizza sizes and four crust types.

Select regular and premium toppings with extra topping options.

Customize pizzas with sauces, sides, and stuffed crust.

Add drinks and garlic knots.

Automatically calculate individual product prices and order totals.

View current order items and a detailed checkout summary.

Confirm or cancel an order.

Generate formatted receipts with date and time.

Save receipts automatically as text files.

Validate numerical and Y/N inputs to handle invalid user entries.

## Technologies Used

Java – Main programming language.

IntelliJ IDEA – Development environment.

Maven – Project build management.

Git and GitHub – Version control and project management.

Draw.io – UML class diagram design.

Markdown – Project documentation.

## Java Concepts Used

Object-Oriented Programming (OOP)

Inheritance and Polymorphism

Encapsulation and Abstraction

Interfaces and Abstract Classes

ArrayLists

BigDecimal for price calculations

File Handling with BufferedWriter

Exception Handling

Input Validation

Date and Time Formatting

## How to run

Clone this repository from GitHub.

Open the project in IntelliJ IDEA.

Make sure Java is installed and the project SDK is configured.

Navigate to src/main/java/com/pluralsight.

Open the Main.java class.

Run the main method.

Follow the on-screen menu to create and customize your order.

Once an order is confirmed, a receipt will automatically be generated and saved in the receipts folder.

## Application Screenshots

### Home Screen
![Home Screen](src/main/screenshots/home-screen.png.png)

### Pizza Customization
![Pizza Customization](src/main/screenshots/pizza-customization.png.png)

### Checkout
![Checkout](src/main/screenshots/checkout.png.png)

### Receipt
![Receipt](src/main/screenshots/receipt.png.png)
## UML Class Diagram
The following UML class diagram shows the structure of the application, including its classes, interfaces, inheritance, and relationships.
![UML Class Diagram](Sicilianos-Pizza%20Diagram.drawio%20(1).png)
## Interesting Piece of Code
public BigDecimal getTotal() {
BigDecimal total = BigDecimal.ZERO;

    for (Product product : products) {
        total = total.add(product.getPrice());
    }

    return total;
}

One of the most interesting parts of my project is the getTotal() method in the Order class.

This method loops through every product in the order and adds its price to the total. Since Pizza, Drink, and GarlicKnots all extend the Product class, I can store them in the same ArrayList and call their getPrice() methods without checking each product's type.

This demonstrates polymorphism and makes the code simpler and easier to maintain. I also used BigDecimal to accurately calculate monetary values.

## What I Learned
While working on this project, I improved my understanding of object-oriented programming and how different classes work together to create an application.

I learned how to use inheritance, interfaces, and polymorphism to organize my code and reduce repetition. I also became more comfortable using ArrayLists, loops, and BigDecimal to manage products and calculate prices.

One of my biggest challenges was creating the user interface and making sure the different menus worked together correctly. I also learned how to validate user input, generate receipts, and format text files.

This project helped me become more confident in my Java programming skills and understand the importance of planning, testing, and organizing my code.