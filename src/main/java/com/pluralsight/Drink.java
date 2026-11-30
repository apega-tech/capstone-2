package com.pluralsight;
import java.math.BigDecimal;

/**
 * Represents a customer's drink selection with a flavor and size (1 = PEQUENA, 2 = MEDIANA, 3 = GRANDE).
 * Implements the Valuable interface so an Order can store drinks alongside platters and main sides.
 */

public class Drink implements Valuable {
    //Encapsulated fields: stores only the drink's flavor and size ID (no hardcoded price here)
    private String flavor;
    private int size;

    //Constructor: initializes a new Drink object when the user finishes selecting size and flavor
    public Drink(String flavor, int size){
        this.flavor = flavor;
        this.size = size;
    }

    //Getters: allow other classes to read the flavor and size without modifying them.
    public String getFlavor(){
        return flavor;
    }
    public int getSize(){
        return size;
    }

    // Polymorphic method from Valuable: delegates pricing to the Menu class so all prices stay in one central place.
    @Override
    public BigDecimal getPrice(){
        return Menu.getDrinkPrice(size);
    }

    // Polymorphic method from Valuable: formats how this drink appears on the screen and final receipt
    @Override
    public String getDescription(){
        return Menu.getDrinkSizeNames(size) + " Drink - " + flavor;
    }
}