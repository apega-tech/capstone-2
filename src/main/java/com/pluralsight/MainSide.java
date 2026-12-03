package com.pluralsight;
import java.math.BigDecimal;

/**
 * A main side dish such as rice or chofán. Every main side costs the same,
 * so there is no size, only the type.
 */
public class MainSide implements Valuable {

    private String type;

    public MainSide(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }

    @Override
    public BigDecimal getPrice() {
        return Menu.getMainSidePrice();
    }

    @Override
    public String getDescription() {
        return "Acompañamiento - " + type;
    }
}