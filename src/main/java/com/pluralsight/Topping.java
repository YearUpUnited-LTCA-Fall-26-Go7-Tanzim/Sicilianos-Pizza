package com.pluralsight;

import java.math.BigDecimal;

public class Topping {

    private String name;
    private String category;
    private boolean extra;

    public Topping(String name, String category, boolean extra) {
        this.name = name;
        this.category = category;
        this.extra = extra;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public boolean isExtra() {
        return extra;
    }

    public BigDecimal getPrice(String size) {

        if (category.equalsIgnoreCase("Regular")) {
            return BigDecimal.ZERO;

        }

        if (category.equalsIgnoreCase("Meat")) {
            if (size.equalsIgnoreCase("Personal")) {
                if (extra) {
                    return new BigDecimal("1.50");
                } else {
                    return new BigDecimal("1.00");
                }
            } else if (size.equalsIgnoreCase("Medium")) {
                if (extra) {
                    
                }
            }
        }

    }

}
