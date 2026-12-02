package com.pluralsight;
import java.util.ArrayList;

/**
 * Every screen of the application. Reads input through ConsoleInput,
 * builds objects (Item, Drink, MainSide) and puts them on the Order.
 */
public class UserInterface {

    // ANSI color constants for the console
    public static final String RESET = "\u001B[0m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String CYAN = "\u001B[36m";
    public static final String BOLD = "\u001B[1m";

    private Order order;
    private ConsoleInput input;
    private ReceiptManager receiptManager;

    public UserInterface() {
        this.order = new Order();
        this.input = new ConsoleInput();
        this.receiptManager = new ReceiptManager();
    }

    // Called by Main
    public void display() {
        showHomeScreen();
    }

    // Home screen: repeats until the user chooses Exit
    private void showHomeScreen() {
        boolean running = true;
        while (running) {
            printWelcomeBanner();
            System.out.println("  1) New Order");
            System.out.println("  0) Exit");
            System.out.println(RED + "------------------------------------------" + RESET);

            int choice = input.readInt("Choose an option: ", 0, 1);

            switch (choice) {
                case 1:
                    order = new Order();
                    showOrderScreen();
                    break;
                case 0:
                    System.out.println(YELLOW + "Se puede cuidar miop!." + RESET);
                    running = false;
                    break;
            }
        }
    }

    // Prints the compact welcome banner and tropical drink illustration in color
    private void printWelcomeBanner() {
        System.out.println();
        System.out.println(RED + BOLD + "==========================================" + RESET);
        System.out.println(RED + BOLD + "  *  P I C A   P O L L O   C H I N O  *  " + RESET);
        System.out.println(RED + BOLD + "==========================================" + RESET);
        System.out.println(YELLOW + "   Sabor Dominicano & Jugos Naturales     " + RESET);
        System.out.println(CYAN + "                .    ' .                  " + RESET);
        System.out.println(CYAN + "               '  .    .                  " + RESET);
        System.out.println(YELLOW + "               \\~~~/  ' .                 " + RESET);
        System.out.println(YELLOW + "                \\_/  \\~~~/                " + RESET);
        System.out.println(YELLOW + "                 |    \\_/                 " + RESET);
        System.out.println(YELLOW + "               __|__   |                  " + RESET);
        System.out.println(YELLOW + "                     __|__                " + RESET);
        System.out.println(RED + "------------------------------------------" + RESET);
    }

    // Order screen: repeats until the order is finished or canceled
    private void showOrderScreen() {
        boolean ordering = true;
        while (ordering) {
            printOrder();
            System.out.println("1) Add Item");
            System.out.println("2) Add Drink");
            System.out.println("3) Add Main Side");
            System.out.println("4) Checkout");
            System.out.println("0) Cancel Order");

            int choice = input.readInt("Choose an option: ", 0, 4);

            switch (choice) {
                case 1:
                    addItem();
                    break;
                case 2:
                    addDrink();
                    break;
                case 3:
                    addMainSide();
                    break;
                case 4:
                    if (checkout()) {
                        ordering = false;
                    }
                    break;
                case 0:
                    order = new Order();
                    System.out.println(RED + "Order canceled." + RESET);
                    ordering = false;
                    break;
            }
        }
    }

    // Shows the current order, newest line last
    private void printOrder() {
        System.out.println(CYAN + BOLD + "\n+----------------------------------------+" + RESET);
        System.out.println(CYAN + BOLD + "|               YOUR ORDER               |" + RESET);
        System.out.println(CYAN + BOLD + "+----------------------------------------+" + RESET);
        System.out.println(order.getSummaryText());
        System.out.println(CYAN + "------------------------------------------\n" + RESET);
    }

    // Add Item screen: build your own or pick a signature platter
    private void addItem() {
        System.out.println(CYAN + BOLD + "\n+----------------------------------------+" + RESET);
        System.out.println(CYAN + BOLD + "|               ADD ITEM                 |" + RESET);
        System.out.println(CYAN + BOLD + "+----------------------------------------+" + RESET);
        System.out.println("1) Build your own platter");
        System.out.println("2) Caja Familiar (signature)");
        System.out.println("3) Combo Chicharrón (signature)");
        System.out.println("0) Back");

        int choice = input.readInt("Choose an option: ", 0, 3);
        Item item = null;

        switch (choice) {
            case 1:
                item = buildItem();
                break;
            case 2:
                item = createCajaFamiliar();
                break;
            case 3:
                item = createComboChicharron();
                break;
            case 0:
                break;
        }

        if (item != null) {
            if (choice != 1) {
                System.out.println("\n" + item.getDescription());
                if (input.readYesNo("Customize this platter? (y/n): ")) {
                    customizeItem(item);
                }
            }
            order.addLine(item);
            System.out.println(GREEN + " Platter added to your order." + RESET);
        }
    }

    // Walks the customer through base, size, toppings and Extra Crocante
    private Item buildItem() {
        System.out.println(YELLOW + BOLD + "\n+----------------------------------------+" + RESET);
        System.out.println(YELLOW + BOLD + "|       ARMA TU PLATO / BUILD PLATTER    |" + RESET);
        System.out.println(YELLOW + "|            .--.                        |" + RESET);
        System.out.println(YELLOW + "|           (    )===O                   |" + RESET);
        System.out.println(YELLOW + "|            '--'                        |" + RESET);
        System.out.println(YELLOW + BOLD + "+----------------------------------------+" + RESET);

        String[] bases = Menu.getBases();
        System.out.println("Choose your base:");
        for (int i = 0; i < bases.length; i++) {
            System.out.println((i + 1) + ") " + bases[i]);
        }
        int baseChoice = input.readInt("Base: ", 1, bases.length);

        System.out.println("\nChoose your size:");
        for (int size = 1; size <= 3; size++) {
            System.out.println(size + ") " + Menu.getItemSizeNames(size) + " - " + GREEN + Menu.formatMoney(Menu.getBasePrice(size)) + RESET);
        }
        int size = input.readInt("Size: ", 1, 3);

        Item item = new Item(bases[baseChoice - 1], size);
        chooseAllToppings(item);

        boolean crocante = input.readYesNo("\nExtra Crocante / Doble Fritura? (y/n): ");
        item.setExtraCrocante(crocante);
        return item;
    }

    // Goes through the four topping groups one after another
    private void chooseAllToppings(Item item) {
        chooseToppings(item, "MEATS", Menu.getMeats(), Topping.MEAT);
        chooseToppings(item, "PREMIUM TOPPINGS", Menu.getPremiumToppings(), Topping.PREMIUM);
        chooseToppings(item, "REGULAR TOPPINGS", Menu.getRegularToppings(), Topping.REGULAR);
        chooseToppings(item, "SAUCES", Menu.getCONDIMENTS(), Topping.CONDIMENT);
    }

    // Shows one group of options. Choosing the same one again adds an extra serving.
    private void chooseToppings(Item item, String title, String[] options, String category) {
        boolean done = false;
        while (!done) {
            System.out.println(CYAN + BOLD + "\n--- " + title + " ---" + RESET);
            if (category.equals(Topping.MEAT)) {
                System.out.println(YELLOW + "  First serving: " + Menu.formatMoney(Menu.getMeatPrice(item.getSize()))
                        + " | Extra serving: " + Menu.formatMoney(Menu.getExtraMeatPrice(item.getSize())) + RESET);
            } else if (category.equals(Topping.PREMIUM)) {
                System.out.println(YELLOW + "  First serving: " + Menu.formatMoney(Menu.getPremiumPrice(item.getSize()))
                        + " | Extra serving: " + Menu.formatMoney(Menu.getExtraPremiumPrice(item.getSize())) + RESET);
            } else {
                System.out.println(GREEN + "  Included - choose as many as you like" + RESET);
            }

            for (int i = 0; i < options.length; i++) {
                System.out.println("  " + (i + 1) + ") " + options[i]);
            }
            System.out.println("  0) Done with " + title.toLowerCase());

            int choice = input.readInt("Choose (0 when done): ", 0, options.length);
            if (choice == 0) {
                done = true;
            } else {
                String name = options[choice - 1];
                if (item.hasTopping(name)) {
                    System.out.println(GREEN + "  -> Added extra " + name + RESET);
                } else {
                    System.out.println(GREEN + "  -> Added " + name + RESET);
                }
                item.addTopping(new Topping(name, category));
            }
        }
    }

    // Lets the customer change a signature platter: add toppings or remove one
    private void customizeItem(Item item) {
        boolean done = false;
        while (!done) {
            System.out.println("\n" + item.getDescription());
            System.out.println("Price: " + GREEN + Menu.formatMoney(item.getPrice()) + RESET);
            System.out.println("1) Add toppings");
            System.out.println("2) Remove a topping");
            System.out.println("0) Done");

            int choice = input.readInt("Choose an option: ", 0, 2);
            switch (choice) {
                case 1:
                    chooseAllToppings(item);
                    break;
                case 2:
                    removeTopping(item);
                    break;
                case 0:
                    done = true;
                    break;
            }
        }
    }

    // Shows the platter's toppings numbered and removes the one the customer picks
    private void removeTopping(Item item) {
        ArrayList<Topping> toppings = item.getToppings();
        if (toppings.size() == 0) {
            System.out.println(YELLOW + "This platter has no toppings to remove." + RESET);
            return;
        }
        for (int i = 0; i < toppings.size(); i++) {
            System.out.println((i + 1) + ") " + toppings.get(i).getName());
        }
        int choice = input.readInt("Remove which one? (0 to go back): ", 0, toppings.size());
        if (choice != 0) {
            String name = toppings.get(choice - 1).getName();
            item.removeTopping(name);
            System.out.println(RED + "Removed one " + name + RESET);
        }
    }

    // Signature platter 1
    private Item createCajaFamiliar() {
        Item item = new Item("Yuca Frita", 3);
        item.addTopping(new Topping("Pica Pollo", Topping.MEAT));
        item.addTopping(new Topping("Alitas de Pollo", Topping.MEAT));
        item.addTopping(new Topping("Queso Frito", Topping.PREMIUM));
        item.addTopping(new Topping("Ensalada de Repollo", Topping.REGULAR));
        item.addTopping(new Topping("Salsa Rosada", Topping.CONDIMENT));
        item.addTopping(new Topping("Picante", Topping.CONDIMENT));
        return item;
    }

    // Signature platter 2
    private Item createComboChicharron() {
        Item item = new Item("Tostones", 2);
        item.addTopping(new Topping("Chicharrón de Pollo", Topping.MEAT));
        item.addTopping(new Topping("Chicharrón de Cerdo", Topping.MEAT));
        item.addTopping(new Topping("Aguacate", Topping.REGULAR));
        item.addTopping(new Topping("Cebolla Roja", Topping.REGULAR));
        item.addTopping(new Topping("Wasakaka", Topping.CONDIMENT));
        item.setExtraCrocante(true);
        return item;
    }

    // Add Drink screen: size first, then flavor
    private void addDrink() {
        System.out.println(CYAN + BOLD + "\n+----------------------------------------+" + RESET);
        System.out.println(CYAN + BOLD + "|               ADD DRINK                |" + RESET);
        System.out.println(CYAN + BOLD + "+----------------------------------------+" + RESET);
        System.out.println("Choose your size:");
        for (int size = 1; size <= 3; size++) {
            System.out.println(size + ") " + Menu.getDrinkSizeNames(size) + " - " + GREEN + Menu.formatMoney(Menu.getDrinkPrice(size)) + RESET);
        }
        int size = input.readInt("Size: ", 1, 3);

        String[] flavors = Menu.getDrinkFlavors();
        System.out.println("\nChoose your flavor:");
        for (int i = 0; i < flavors.length; i++) {
            System.out.println((i + 1) + ") " + flavors[i]);
        }
        int flavorChoice = input.readInt("Flavor: ", 1, flavors.length);

        order.addLine(new Drink(flavors[flavorChoice - 1], size));
        System.out.println(GREEN + "Drink added to your order." + RESET);
    }

    // Add Main Side screen
    private void addMainSide() {
        System.out.println(CYAN + BOLD + "\n+----------------------------------------+" + RESET);
        System.out.println(CYAN + BOLD + "|        ADD MAIN SIDE (" + Menu.formatMoney(Menu.getMainSidePrice()) + " each)       |" + RESET);
        System.out.println(CYAN + BOLD + "+----------------------------------------+" + RESET);
        String[] sides = Menu.getMainSides();
        for (int i = 0; i < sides.length; i++) {
            System.out.println((i + 1) + ") " + sides[i]);
        }
        int choice = input.readInt("Main side: ", 1, sides.length);

        order.addLine(new MainSide(sides[choice - 1]));
        System.out.println(GREEN + "Main side added to your order." + RESET);
    }

    // Checkout screen
    private boolean checkout() {
        if (!order.canCheckout()) {
            System.out.println(RED + "\nYour order needs at least one platter, drink or main side before checkout." + RESET);
            return false;
        }
        System.out.println(RED + BOLD + "\n==========================================" + RESET);
        System.out.println(RED + BOLD + "                 CHECKOUT                 " + RESET);
        System.out.println(RED + BOLD + "==========================================" + RESET);
        System.out.println(order.getSummaryText());
        System.out.println(RED + BOLD + "==========================================" + RESET);
        System.out.println("1) Confirm order");
        System.out.println("0) Cancel order");

        int choice = input.readInt("Choose an option: ", 0, 1);
        if (choice == 1) {
            String path = receiptManager.saveReceipt(order);
            if (path != null) {
                System.out.println(GREEN + BOLD + "Order confirmed. Receipt saved: " + path + RESET);
            } else {
                System.out.println(RED + "Order confirmed, but the receipt file could not be saved." + RESET);
            }
            System.out.println(YELLOW + BOLD + "Gracias por su compra!" + RESET);
        } else {
            System.out.println(RED + "Order canceled." + RESET);
        }
        order = new Order();
        return true;
    }
}