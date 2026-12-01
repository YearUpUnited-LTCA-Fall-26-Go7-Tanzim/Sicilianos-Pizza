package com.pluralsight;

import java.math.BigDecimal;

public abstract class Product implements Priceable {

    private String name;

    public Product(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract BigDecimal getPrice();

}
