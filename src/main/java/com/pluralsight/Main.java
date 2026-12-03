package com.pluralsight;

public class Main {
    public static void main(String[] args) {

        Order order = new Order();

        Pizza pizza = new Pizza("Large", "Regular");

        Topping pepperoni = new Topping("Pepperoni", "Meat", false);
        pizza.addTopping(pepperoni);

        Topping mozzarella = new Topping("Mozzarella", "Cheese", true);
        pizza.addTopping(mozzarella);

        pizza.addSauce("Marinara");
        pizza.addSide("Red Pepper");

        order.addProduct(pizza);

        Drink drink = new Drink("Medium", "Coke");
        order.addProduct(drink);

        GarlicKnots garlicKnots = new GarlicKnots();
        order.addProduct(garlicKnots);

        ReceiptFileManager receiptFileManager = new ReceiptFileManager();

        receiptFileManager.saveReceipt(order);


    }
}
