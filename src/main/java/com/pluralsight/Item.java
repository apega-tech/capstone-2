package com.pluralsight;
import java.math.BigDecimal;
import java.util.ArrayList;
/**
 * Item represents a fritura platter (both custom platters and signature platters).
 * It holds a base, a size (1-3), a list of Topping objects, and the Extra Crocante flag.
 *
 * The coolest part og this class is how it handles extra servings:
 * Every time a user adds a topping, it gets appended to the toppings list.
 * When calculating the price, isExtra() checks if that same topping name already
 * appeared earlier in the list-if it did, it automatically charges the lower "extra" rate.
 */

public class Item implements Valuable {

    private String base;
    private int size;
    private ArrayList<Topping> toppings;
    private boolean extraCrocante;

    public Item(String base, int size){
        this.base = base;
        this.size = size;
        this.toppings = new ArrayList<Topping>();
        this.extraCrocante = false;
    }

    public String getBase(){
        return base;
    }
    public int getSize(){
        return size;
    }
    public ArrayList<Topping> getToppings(){
        return  toppings;
    }
    public boolean isExtraCrocante(){
        return extraCrocante;
    }
    public void setExtraCrocante(boolean extraCrocante){
        this.extraCrocante = extraCrocante;
    }

    // Adds one serving to the platter, adding the same topping twice counts as an extra
    public void addTopping(Topping topping){
        toppings.add(topping);
    }

    // Checks if at least one serving of a topping is currently on the platter
    public boolean hasTopping(String name){
        for (int i = 0; i < toppings.size(); i++){
            if (toppings.get(i).getName().equals(name)){
                return true;
            }
        }
        return false;
    }

    /**
     *Loops backwards from the end of the list so if a customer removes a topping,
     * we remove the extra serving first adn keep their original first serving.
     */
    public void removeTopping(String name){
        for (int i = toppings.size() - 1; i >= 0; i--){
            if (toppings.get(i).getName().equals(name)){
                toppings.remove(i);
                return;
            }
        }
    }

    //Looks backward from the current index to see if this topping was already added earlier
    private boolean isExtra(int index){
        String name = toppings.get(index).getName();
        for (int i = 0; i < index; i++){
            if (toppings.get(i).getName().equals(name)){
                return true;
            }
        }
        return false;
    }

    //Determines the exact cost of a single topping based on category, platter size, and extra status
    private BigDecimal getToppingPrice(int index){
        Topping topping = toppings.get(index);
        boolean extra = isExtra(index);

        if (topping.getCategory().equals(topping.MEAT)){
            if (extra){
                return Menu.getExtraMeatPrice(size);
            }
            return Menu.getMeatPrice(size);
        }
        if (topping.getCategory().equals(Topping.PREMIUM)){
            if (extra){
                return Menu.getExtraPremiumPrice(size);
            }
            return Menu.getPremiumPrice(size);
        }
        // Regular toppings and condiments are included for free
        return new BigDecimal("0.00");
    }

    //Calculates total platter price: starts with base size and adds every toppings
    @Override
    public BigDecimal getPrice() {
        BigDecimal total = Menu.getBasePrice(size);
        for (int i = 0; i < toppings.size(); i++){
            total = total.add(getToppingPrice(i));
        }
        return total;
    }

    //Groups toppings by category into a clean line, labeling repeat servings as "Extra"
    private String describeCategory(String label, String category){
        String line = "";
        for (int i = 0; i < toppings.size(); i++){
            Topping topping = toppings.get(i);
            if (topping.getCategory().equals(category)){
                if (!line.equals("")){
                    line = line + ", ";
                }
                if (isExtra(i)){
                    line = line + "Extra ";
                }
                line = line + topping.getName();
            }
        }
        if (line.equals("")){
            return "";
        }
        return "\n   " + label + ": " + line;
    }

    //Builds the full multi-line description shown on the order screen and receipt
    @Override
    public String getDescription() {
        String text = Menu.getItemSizeNames(size) + "Platter - " + base;
        text = text + describeCategory("Meats", Topping.MEAT);
        text = text + describeCategory("Premium", Topping.PREMIUM);
        text = text + describeCategory("Toppings", Topping.REGULAR);
        text = text + describeCategory("Sauces", Topping.CONDIMENT);
        if (extraCrocante){
            text = text + "\n   Extra Crocante / Doble Fritura";
        }
        return text;
    }
}