package com.pluralsight;

import java.math.BigDecimal;

public class Drink extends Product {

    private String size;
    private String flavor;

    public Drink(String size, String flavor) {
        super("Drink");
        this.size = size;
        this.flavor = flavor;
    }

    public String getSize() {
        return size;
    }

    public String getFlavor() {
        return flavor;
    }

    @Override
    public BigDecimal getPrice() {
        if (size.equalsIgnoreCase("Small")) {
            return new BigDecimal("2.00");
        } else if (size.equalsIgnoreCase("Medium")) {
            return new BigDecimal("2.50");

        } else if (size.equalsIgnoreCase("Large")) {
            return new BigDecimal("3.00");

        }
        return BigDecimal.ZERO;
    }

}
