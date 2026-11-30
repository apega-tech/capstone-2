package com.pluralsight;
import java.math.BigDecimal;

/**
 * Represents a main side dish (such as rice or chofán) with a flat price.
 * Implements the Valuable interface so an Order can store main sides alongside platters and drinks.
 */
public class MainSide implements Valuable {
    // Encapsulated field: stores only the name/type of the main side (no size needed since all sides share one flat price)
    private String type;

    // Constructor: initializes a new MainSide object when the customer chooses their side dish
    public MainSide(String type) {
        this.type = type;
    }

    // Getter: allows other classes to read the main side's name without modifying it
    public String getType() {
        return type;
    }

    // Polymorphic method from Valuable: retrieves the flat $1.50 main side price from Menu so all pricing stays centralized
    @Override
    public BigDecimal getPrice() {
        return Menu.getMainSidePrice();
    }

    // Polymorphic method from Valuable: formats how this main side appears on the order screen and final receipt
    @Override
    public String getDescription() {
        return "Main Side - " + type;
    }
}