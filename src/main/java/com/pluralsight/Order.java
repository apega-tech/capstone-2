package com.pluralsight;
import java.math.BigDecimal;
import java.util.ArrayList;

/**
 * One customer order. Holds platters, drinks and main sides in the order they were added.
 * The lines are stored as Valuable, so Order does not need to know which kind each one is.
 */
public class Order {

    private ArrayList<Valuable> lines;

    public Order() {
        this.lines = new ArrayList<Valuable>();
    }

    // New lines go at the end, so the newest line is shown last
    public void addLine(Valuable line) {
        lines.add(line);
    }

    public ArrayList<Valuable> getLines() {
        return lines;
    }

    // Starts at "0.00" and not BigDecimal.ZERO so the total always keeps two decimals
    public BigDecimal getTotal() {
        BigDecimal total = new BigDecimal("0.00");
        for (int i = 0; i < lines.size(); i++) {
            total = total.add(lines.get(i).getPrice());
        }
        return total;
    }

    // instanceof checks which kind of object is really inside the Valuable
    public boolean hasPlatter() {
        for (int i = 0; i < lines.size(); i++) {
            if (lines.get(i) instanceof Item) {
                return true;
            }
        }
        return false;
    }

    public boolean hasDrinkOrSide() {
        for (int i = 0; i < lines.size(); i++) {
            Valuable line = lines.get(i);
            if (line instanceof Drink || line instanceof MainSide) {
                return true;
            }
        }
        return false;
    }

    // Rule: platters are optional, but the order needs at least one platter, drink or main side.
    // An empty order has none of these, so it cannot check out.
    public boolean canCheckout() {
        return hasPlatter() || hasDrinkOrSide();
    }

    // Numbered lines with prices, then the total. Used on the screen and on the receipt.
    public String getSummaryText() {
        if (lines.size() == 0) {
            return "(No hay nada agregado)"; // NO ITEM YET
        }
        String text = "";
        for (int i = 0; i < lines.size(); i++) {
            Valuable line = lines.get(i);
            text = text + (i + 1) + ") " + line.getDescription() + "\n";
            text = text + "   Precio: " + Menu.formatMoney(line.getPrice()) + "\n";
        }
        text = text + "\nTOTAL: " + Menu.formatMoney(getTotal());
        return text;
    }
}