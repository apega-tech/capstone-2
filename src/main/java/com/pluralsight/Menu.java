package com.pluralsight;
import java.math.BigDecimal;

/**
 * Menu holds every option and every price in one place.
 * Item, Drink, MainSide and UserInterface read from here, so a price change
 * only needs to be made in this file.
 *
 * Money uses BigDecimal created from Strings, never double,
 * so the math has no floating-point rounding errors.
 */
public class Menu {

    // Sizes are 1, 2 or 3 for the customer (1 = PEQUEÑA, 2 = MEDIANA, 3 = GRANDE).
    // Arrays start at index 0, so the lookup methods use [size - 1].
    private static final String[] ITEM_SIZE_NAMES = {
            "PEQUEÑA", // SMALL
            "MEDIANA", // MEDIUM
            "GRANDE"   // LARGE
    };
    private static final String[] DRINK_SIZE_NAMES = {
            "PEQUEÑA", // SMALL
            "MEDIANA", // MEDIUM
            "GRANDE"   // LARGE
    };

    // Option lists
    private static final String[] BASES = {
            "Tostones",         // FRIED GREEN PLANTAINS
            "Papas Fritas",     // FRENCH FRIES
            "Yuca Frita",       // CASSAVA FRIES
            "Plátanos Maduros"  // SWEET FRIED PLANTAINS
    };
    private static final String[] MEATS = {
            "Pica Pollo",          // FRIED CHICKEN
            "Chicharrón de Pollo", // BONELESS FRIED CHICKEN BITES
            "Longaniza Frita",     // DOMINICAN SAUSAGE
            "Chicharrón de Cerdo", // FRIED PORK BELLY
            "Salami Frito",        // FRIED SALAMI
            "Alitas de Pollo"      // CHICKEN WINGS
    };
    private static final String[] PREMIUM_TOPPINGS = {
            "Bofe Frito",         // FRIED BEEF LUNG
            "Queso Frito",        // FRIED CHEESE
            "Costillitas Fritas", // FRIED PORK RIBS
            "Huevo Frito"         // FRIED EGG
    };
    private static final String[] REGULAR_TOPPINGS = {
            "Ensalada de Repollo", // CABBAGE SLAW
            "Tomate Fresco",       // FRESH TOMATO
            "Cebolla Roja",        // RED ONIONS
            "Pepino",              // SLICED CUCUMBERS
            "Aguacate",            // AVOCADO
            "Guineo",              // GREEN BANANAS
            "Pastelito de Pollo",  // CHICKEN EMPANADA
            "Pastelito de Res",    // BEEF EMPANADA
            "Pastelito de Queso",  // CHEESE EMPANADA
            "Quipes",              // BULGUR WHEAT CROQUETTES
            "Lechuga"              // LETTUCE
    };
    private static final String[] CONDIMENTS = {
            "Salsa Rosada", // PINK SAUCE (MAYO AND KETCHUP)
            "Picante",      // HOT SAUCE
            "Cachu",        // KETCHUP
            "Mayonesa",     // MAYONNAISE
            "Wasakaka",     // DOMINICAN HERB VINAIGRETTE
            "Chimichurri"
    };
    private static final String[] DRINK_FLAVORS = {
            "Morir Soñando",   // ORANGE JUICE WITH MILK
            "Jugo de Chinola", // PASSION FRUIT JUICE
            "Jugo de Limón",   // LIME JUICE
            "Soda",
            "Agua"             // WATER
    };
    private static final String[] MAIN_SIDES = {
            "Arroz Blanco",      // WHITE RICE
            "Moro de Guandules", // PIGEON PEAS AND RICE
            "Chofán"             // DOMINICAN-CHINESE FRIED RICE
    };

    // Prices, one for each size (index 0 = size 1)
    private static final BigDecimal[] BASE_PRICES = {
            new BigDecimal("3.50"),
            new BigDecimal("7.50"),
            new BigDecimal("9.50")
    };
    private static final BigDecimal[] MEAT_PRICES = {
            new BigDecimal("1.00"),
            new BigDecimal("2.00"),
            new BigDecimal("3.00")
    };
    private static final BigDecimal[] EXTRA_MEAT_PRICES = {
            new BigDecimal("0.50"),
            new BigDecimal("1.00"),
            new BigDecimal("1.50")
    };
    private static final BigDecimal[] PREMIUM_PRICES = {
            new BigDecimal("0.75"),
            new BigDecimal("1.50"),
            new BigDecimal("2.25")
    };
    private static final BigDecimal[] EXTRA_PREMIUM_PRICES = {
            new BigDecimal("0.30"),
            new BigDecimal("0.60"),
            new BigDecimal("0.90")
    };
    private static final BigDecimal[] DRINK_PRICES = {
            new BigDecimal("2.00"),
            new BigDecimal("2.50"),
            new BigDecimal("3.00")
    };
    // Main sides cost the same for every side, so this is one price and not an array
    private static final BigDecimal MAIN_SIDE_PRICE = new BigDecimal("1.50");

    // Private constructor so nobody can write 'new Menu()'.
    // Everything here is static and used through the class name, like Menu.getBases().
    private Menu() {
    }

    // Option list getters
    public static String[] getBases() {
        return BASES;
    }

    public static String[] getMeats() {
        return MEATS;
    }

    public static String[] getPremiumToppings() {
        return PREMIUM_TOPPINGS;
    }

    public static String[] getRegularToppings() {
        return REGULAR_TOPPINGS;
    }

    public static String[] getCondiments() {
        return CONDIMENTS;
    }

    public static String[] getDrinkFlavors() {
        return DRINK_FLAVORS;
    }

    public static String[] getMainSides() {
        return MAIN_SIDES;
    }

    // Size name getters (size must be 1, 2 or 3)
    public static String getItemSizeNames(int size) {
        return ITEM_SIZE_NAMES[size - 1];
    }

    public static String getDrinkSizeNames(int size) {
        return DRINK_SIZE_NAMES[size - 1];
    }

    // Price getters (size must be 1, 2 or 3)
    public static BigDecimal getBasePrice(int size) {
        return BASE_PRICES[size - 1];
    }

    public static BigDecimal getMeatPrice(int size) {
        return MEAT_PRICES[size - 1];
    }

    public static BigDecimal getExtraMeatPrice(int size) {
        return EXTRA_MEAT_PRICES[size - 1];
    }

    public static BigDecimal getPremiumPrice(int size) {
        return PREMIUM_PRICES[size - 1];
    }

    public static BigDecimal getExtraPremiumPrice(int size) {
        return EXTRA_PREMIUM_PRICES[size - 1];
    }

    public static BigDecimal getDrinkPrice(int size) {
        return DRINK_PRICES[size - 1];
    }

    public static BigDecimal getMainSidePrice() {
        return MAIN_SIDE_PRICE;
    }

    // Turns a BigDecimal into text like "$12.60"
    public static String formatMoney(BigDecimal amount) {
        return "$" + String.format("%.2f", amount);
    }
}