package com.pluralsight;
import java.math.BigDecimal;
import java.util.ArrayList;

/**
 * Represents a single customer order that holds platters, drinks, and main sides in insertion order.
 * Stores lines as Valuable so order stays decoupled from concrete item types and uses polymorphism.
 */
public class Order {
    // Encapsulated list of order lines: holds any object implementing Valuable (Item, Drink, MainSide)
    private ArrayList<Valuable> lines;

    // Constructor: starts a brand-new order with an empty list of lines.
    public Order(){
        this.lines = new ArrayList<Valuable>();
    }

    // Adds a line item to the end of the list so newly added items appear last on screen and receipts.
    public void addLine(Valuable line){
        lines.add(line);
    }

    // Gives back the list of lines
    public ArrayList<Valuable> getLines(){
        return lines;
    }

    /**
     * Calculates the order total by summing getPrice() across every Valuable line.
     * Starts at "0.00" (not BigDecimal.ZERO) so the two-decimal scale is preserved consistently.
     */
    public BigDecimal getTotal(){
        BigDecimal total = new BigDecimal("0.00");
        for (int i = 0; i < lines.size(); i++) {
            total = total.add(lines.get(i).getPrice());
        }
        return total;
    }

    // Checks whether at least one platter (Item) is present in the order
    public boolean hasPlatter(){
        for (int i = 0; i < lines.size(); i++){
            if (lines.get(i) instanceof Item){
                return true;
            }
        }
        return false;
    }

    // Checks whether at least one drink or main side is present in the order
    public boolean hasDrinkOrSide() {
        for (int i = 0; i < lines.size(); i++){
            Valuable line = lines.get(i);
            if (line instanceof Drink || line instanceof MainSide){
                return true;
            }
        }
        return false;
    }

    /**
     * Enforces the business rule: platters are optional, as long as there is at least one platter, drink, or main side.
     * Returns false for an empty order so checkout can block empty orders.
     */
    public boolean canCheckout(){
        return hasPlatter() || hasDrinkOrSide();
    }

    /**
     * Builds the numbered summary text (item descriptions, individual prices, and grand total)
     * Shared by both the live order/checkout console screens and saved receipt files
     */
    public String getSummaryText(){
        if (lines.size() == 0){
            return "(no items yet)";
        }
        String text = "";
        for (int i = 0; i < lines.size(); i++){
            Valuable line = lines.get(i);
            text = text + (i + 1) + ") " + line.getDescription() + "\n";
            text = text + "   Price: " + Menu.formatMoney(line.getPrice()) + "\n";
        }
        text = text + "\nTOTAL: " + Menu.formatMoney(getTotal());
        return text;
    }
}