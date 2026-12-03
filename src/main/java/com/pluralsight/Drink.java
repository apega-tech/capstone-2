package com.pluralsight;
import java.math.BigDecimal;

/**
 * A drink with a flavor and a size (1 = PEQUEÑA, 2 = MEDIANA, 3 = GRANDE).
 * The price comes from Menu, so no price is stored here.
 */
public class Drink implements Valuable {

    private String flavor;
    private int size;

    public Drink(String flavor, int size) {
        this.flavor = flavor;
        this.size = size;
    }

    public String getFlavor() {
        return flavor;
    }

    public int getSize() {
        return size;
    }

    @Override
    public BigDecimal getPrice() {
        return Menu.getDrinkPrice(size);
    }

    @Override
    public String getDescription() {
        return Menu.getDrinkSizeNames(size) + " Bebida - " + flavor;
    }
}