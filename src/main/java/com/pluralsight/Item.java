package com.pluralsight;
import java.math.BigDecimal;
import java.util.ArrayList;

/**
 * A fritura platter (custom or signature). Holds a base, a size (1-3),
 * a list of Topping objects, and the Extra Crocante option.
 *
 * Extra topping appears only once in the list. Meat and premium toppings have and
 * "extra" flag that charges the lower extta price on top of the first serving.
 * Regular toppings and sauces can't be extra.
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

    /**
     * Returns true if the platter changed, false if the request was ignored.
     * New topping -> added. Meat/Premium already there -> becomes extra (once).
     * Regular topping or sauce already there -> ignored.
     */
    public boolean addTopping(Topping topping) {
        Topping existing = findTopping(topping.getName());

        if (existing == null) {
            toppings.add(topping);
            return true;
        }

        boolean canBeExtra = existing.getCategory().equals(Topping.MEAT)
                 || existing.getCategory().equals(Topping.PREMIUM);

        if (canBeExtra && !existing.isExtra()) {
            existing.setExtra(true);
            return true;
        }
        return false;
    }

    public boolean hasTopping(String name) {
        return findTopping(name) != null;
    }

    /**
     * If the topping is extra, just turn extra off (customer keeps the first serving).
     * Otherwise remove it from the list.
     */
    public void removeTopping(String name) {
        for (int i = 0; i < toppings.size(); i++) {
            Topping topping = toppings.get(i);
            if (topping.getName().equals(name)) {
                if (topping.isExtra()) {
                    topping.setExtra(false);
                } else {
                    toppings.remove(i);
                }
                return;
            }
        }
    }

    // Finds the topping with this number, or returns null if the platter doesn't have it
    public Topping findTopping(String name){
        for (Topping topping : toppings) {
            if (topping.getName().equals(name)) {
                return topping;
            }
        }
        return null;
    }

    /**
     * Meat and premium cost money, the extra price is added on top if extra is on.
     * Regular toppings and sauces are free.
     */
    private BigDecimal getToppingPrice(Topping topping) {
        BigDecimal price = new BigDecimal("0.00");

        if (topping.getCategory().equals(Topping.MEAT)) {
            price = Menu.getMeatPrice(size);
            if (topping.isExtra()) {
                price = price.add(Menu.getExtraMeatPrice(size));
            }
        } else if (topping.getCategory().equals(Topping.PREMIUM)) {
            price = Menu.getPremiumPrice(size);
            if (topping.isExtra()){
                price = price.add(Menu.getExtraPremiumPrice(size));
            }
        }
        return price;
    }

    // Platter price = size price + the price of every topping
    @Override
    public BigDecimal getPrice() {
        BigDecimal total = Menu.getBasePrice(size);
        for (Topping topping : toppings) {
            total = total.add(getToppingPrice(topping));
        }
        return total;
    }

    // Builds one line for a category, like "   Meats: Pica Pollo, Extra Pica Pollo".
    // Returns "" when the platter has nothing in that category.
    private String describeCategory(String label, String category) {
        String line = "";
        for (Topping topping : toppings) {
            if (topping.getCategory().equals(category)) {
                if (!line.equals("")) {
                    line = line + ", ";
                }
                line = line + topping.getName();
                if (topping.isExtra()) {
                    line = line + " (Extra)";
                }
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