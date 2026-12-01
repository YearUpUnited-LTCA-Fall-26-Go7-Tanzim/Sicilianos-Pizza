package com.pluralsight;

import java.math.BigDecimal;

public class GarlicKnots extends Product {

    public GarlicKnots() {
        super("GarlicKnots");
    }

    @Override
    public BigDecimal getPrice() {
        return new BigDecimal("1.50");
    }





}
