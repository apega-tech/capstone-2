package com.pluralsight;

/**
 * A Topping only knows its name, its category and whether it is an extra.
 * The Item decides the price, because the price depends on the platter size.
 */
public class Topping {

    // The four categories. Constants avoid typing the same text in many places.
    public static final String MEAT = "MEAT";
    public static final String PREMIUM = "PREMIUM";
    public static final String REGULAR = "REGULAR";
    public static final String CONDIMENT = "CONDIMENT";

    private String name;
    private String category;
    private boolean extra;

    public boolean isExtra(){
        return extra;
    }

    public void setExtra(boolean extra){
        this.extra = extra;
    }

    public Topping(String name, String category) {
        this.name = name;
        this.category = category;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }
}