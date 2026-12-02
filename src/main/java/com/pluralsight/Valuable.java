package com.pluralsight;
import java.math.BigDecimal;

/**
 * Anything on an order that has a price and can describe itself.
 * Item, Drink and MainSide implement this interface, so Order can keep all of them
 * in one ArrayList<Valuable> and add up the total without knowing which kind each line is.
 */
public interface Valuable {

    // Gets the price as an exact BigDecimal amount
    BigDecimal getPrice();

    // Gets a short, customer-readable description for the screen and the receipt
    String getDescription();
}