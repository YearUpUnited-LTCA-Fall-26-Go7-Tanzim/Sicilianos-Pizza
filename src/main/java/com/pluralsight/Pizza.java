package com.pluralsight;

import java.math.BigDecimal;
import java.util.ArrayList;

public class Pizza extends Product {

    private String size;
    private String crust;
    private ArrayList<Topping> toppings;
    private ArrayList<String> sauces;
    private ArrayList<String> sides;
    private boolean stuffedCrust;

    public Pizza(String size, String crust) {
        super("Pizza");
        this.size = size;
        this.crust = crust;
        this.toppings = new ArrayList<>();
        this.sauces = new ArrayList<>();
        this.sides = new ArrayList<>();
        this.stuffedCrust = false;

    }

    public String getSize() {
        return size;
    }

    public String getCrust() {
        return crust;
    }

    public ArrayList<Topping> getToppings() {
        return toppings;
    }

    public ArrayList<String> getSauces() {
        return sauces;
    }

    public ArrayList<String> getSides() {
        return sides;
    }

    public boolean isStuffedCrust() {
        return stuffedCrust;
    }

    public void setStuffedCrust(boolean stuffedCrust) {
        this.stuffedCrust = stuffedCrust;
    }

    public void addTopping(Topping topping) {
        toppings.add(topping);
    }

    public void addSauce(String sauce) {
        sauces.add(sauce);
    }

    public void addSide(String side) {
        sides.add(side);
    }

    @Override
    public BigDecimal getPrice() {

        BigDecimal total = BigDecimal.ZERO;

        if (size.equalsIgnoreCase("Personal")) {
            total = new BigDecimal("8.50");
        } else if (size.equalsIgnoreCase("Medium")) {
            total = new BigDecimal("12.00");

        } else if (size.equalsIgnoreCase("Large")) {
            total = new BigDecimal("16.50");

        }

        for (Topping topping : toppings) {
            total = total.add(topping.getPrice(size));
        }
        return total;

    }


}
