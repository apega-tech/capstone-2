package com.pluralsight;
import java.math.BigDecimal;
import java.util.ArrayList;

/**
 * A fritura platter (custom or signature). Holds a base, a size (1-3),
 * a list of Topping objects, and the Extra Crocante option.
 *
 * Extra servings work like this: every serving is added to the toppings list.
 * When the price is calculated, isExtra() checks whether the same topping name
 * already appears earlier in the list. If it does, the lower "extra" price is charged.
 */
public class Item implements Valuable {

    private String base;
    private int size;
    private ArrayList<Topping> toppings;
    private boolean extraCrocante;

    public Item(String base, int size) {
        this.base = base;
        this.size = size;
        this.toppings = new ArrayList<Topping>();
        this.extraCrocante = false;
    }

    public String getBase() {
        return base;
    }

    public int getSize() {
        return size;
    }

    public ArrayList<Topping> getToppings() {
        return toppings;
    }

    public boolean isExtraCrocante() {
        return extraCrocante;
    }

    public void setExtraCrocante(boolean extraCrocante) {
        this.extraCrocante = extraCrocante;
    }

    // Adding the same topping twice makes the second one an extra serving
    public void addTopping(Topping topping) {
        toppings.add(topping);
    }

    public boolean hasTopping(String name) {
        for (int i = 0; i < toppings.size(); i++) {
            if (toppings.get(i).getName().equals(name)) {
                return true;
            }
        }
        return false;
    }

    // Loops backwards so the extra serving is removed first
    // and the customer keeps their first serving
    public void removeTopping(String name) {
        for (int i = toppings.size() - 1; i >= 0; i--) {
            if (toppings.get(i).getName().equals(name)) {
                toppings.remove(i);
                return;
            }
        }
    }

    // A topping is an "extra" if the same name appears earlier in the list
    private boolean isExtra(int index) {
        String name = toppings.get(index).getName();
        for (int i = 0; i < index; i++) {
            if (toppings.get(i).getName().equals(name)) {
                return true;
            }
        }
        return false;
    }

    // Meat and premium toppings cost money (first-serving price or extra price).
    // Regular toppings and sauces are free.
    private BigDecimal getToppingPrice(int index) {
        Topping topping = toppings.get(index);
        boolean extra = isExtra(index);

        if (topping.getCategory().equals(Topping.MEAT)) {
            if (extra) {
                return Menu.getExtraMeatPrice(size);
            }
            return Menu.getMeatPrice(size);
        }
        if (topping.getCategory().equals(Topping.PREMIUM)) {
            if (extra) {
                return Menu.getExtraPremiumPrice(size);
            }
            return Menu.getPremiumPrice(size);
        }
        return new BigDecimal("0.00");
    }

    // Platter price = size price + the price of every topping
    @Override
    public BigDecimal getPrice() {
        BigDecimal total = Menu.getBasePrice(size);
        for (int i = 0; i < toppings.size(); i++) {
            total = total.add(getToppingPrice(i));
        }
        return total;
    }

    // Builds one line for a category, like "   Meats: Pica Pollo, Extra Pica Pollo".
    // Returns "" when the platter has nothing in that category.
    private String describeCategory(String label, String category) {
        String line = "";
        for (int i = 0; i < toppings.size(); i++) {
            Topping topping = toppings.get(i);
            if (topping.getCategory().equals(category)) {
                if (!line.equals("")) {
                    line = line + ", ";
                }
                if (isExtra(i)) {
                    line = line + "Extra ";
                }
                line = line + topping.getName();
            }
        }
        if (line.equals("")) {
            return "";
        }
        return "\n   " + label + ": " + line;
    }

    @Override
    public String getDescription() {
        String text = "Plato " + Menu.getItemSizeNames(size) + " - " + base; // PLATE OR PLATTER
        text = text + describeCategory("Carne", Topping.MEAT); // MEAT
        text = text + describeCategory("Premium", Topping.PREMIUM);
        text = text + describeCategory("Acompañamiento", Topping.REGULAR); // MAIN SIDE
        text = text + describeCategory("Salsa", Topping.CONDIMENT); // SAUCES
        if (extraCrocante) {
            text = text + "\n   Extra Crocante"; // EXTRA CRISPY
        }
        return text;
    }
}