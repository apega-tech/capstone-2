package com.pluralsight;
import java.util.ArrayList;

/**
 * Every screen of the application. Reads input through ConsoleInput,
 * builds objects (Item, Drink, MainSide) and puts them on the Order.
 */
public class UserInterface {

    // ANSI escape codes that change the text color in the console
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
            System.out.println("  1) Nueva Orden"); // NEW ORDER
            System.out.println("  0) Se Puede Ir"); // EXIT
            System.out.println(RED + "------------------------------------------" + RESET);

            int choice = input.readInt("Elige una opción: ", 0, 1); // CHOOSE AN OPTION

            switch (choice) {
                case 1:
                    order = new Order();
                    showOrderScreen();
                    break;
                case 0:
                    System.out.println(YELLOW + "Con Dios mio!" + RESET); // BLESS YOU MY FRIEND
                    running = false;
                    break;
            }
        }
    }

    // Prints the compact welcome banner and tropical drink illustration in color
    private void printWelcomeBanner() {
        System.out.println();
        System.out.println(RED + BOLD + "==========================================" + RESET);
        System.out.println(RED + BOLD + "  *  P I C A   P O L L O   C H I N O  *  " + RESET); // DOMINICAN-CHINESE FRIED CHICKEN
        System.out.println(RED + BOLD + "==========================================" + RESET);
        System.out.println(YELLOW + "   Sabor Dominicano & Jugos Naturales     " + RESET); // DOMINICAN FLAVOR & NATURAL JUICES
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
            System.out.println("1) Agregar Plato"); // ADD ITEM
            System.out.println("2) Agregar Bebida"); // ADD DRINK
            System.out.println("3) Agregar Acompañamiento"); // ADD MAIN SIDE
            System.out.println("4) Cobrar"); // CHECKOUT
            System.out.println("0) Cancelar Orden"); // CANCEL ORDER

            int choice = input.readInt("Klk quiere' mio?: ", 0, 4); // WHAT DO YOU WANT MY FRIEND?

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
                    System.out.println(RED + "Orden cancelada." + RESET); // ORDER CANCELED
                    ordering = false;
                    break;
            }
        }
    }

    // Shows the current order, newest line last
    private void printOrder() {
        System.out.println(CYAN + BOLD + "\n+----------------------------------------+" + RESET);
        System.out.println(CYAN + BOLD + "|                SU ORDEN                |" + RESET); // YOUR ORDER
        System.out.println(CYAN + BOLD + "+----------------------------------------+" + RESET);
        System.out.println(order.getSummaryText());
        System.out.print(CYAN + "------------------------------------------\n" + RESET);
    }

    // Add Item screen: build your own or pick a signature platter
    private void addItem() {
        System.out.println(CYAN + BOLD + "\n+----------------------------------------+" + RESET);
        System.out.println(CYAN + BOLD + "|             AGREGAR PLATO              |" + RESET); // ADD ITEM
        System.out.println(CYAN + BOLD + "+----------------------------------------+" + RESET);
        System.out.println("1) Arma Tu Propio Plato"); // BUILD YOUR OWN PLATTER
        System.out.println("2) Caja Familiar (especial)"); // FAMILY BOX (SIGNATURE)
        System.out.println("3) Combo Chicharrón (especial)"); // FRIED PORK BELLY COMBO (SIGNATURE)
        System.out.println("0) Devuélvase"); // BACK

        int choice = input.readInt("Klk quiere' mio?: ", 0, 3); // WHAT DO YOU WANT MY FRIEND?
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
                if (input.readYesNo("¿Le metemo' mano a este plato? (s/n): ")) { // CUSTOMIZE THIS PLATTER?
                    customizeItem(item);
                }
            }
            order.addLine(item);
            System.out.println(GREEN + "¡Ya ta'! Plato en la orden." + RESET); // PLATTER ADDED TO YOUR ORDER
        }
    }

    // Walks the customer through base, size, toppings and Extra Crocante
    private Item buildItem() {
        System.out.println(YELLOW + BOLD + "\n+----------------------------------------+" + RESET);
        System.out.println(YELLOW + BOLD + "|            ARMA TU PLATO               |" + RESET);
        System.out.println(YELLOW + "|            .--.                        |" + RESET);
        System.out.println(YELLOW + "|           (    )===O                   |" + RESET);
        System.out.println(YELLOW + "|            '--'                        |" + RESET);
        System.out.println(YELLOW + BOLD + "+----------------------------------------+" + RESET);

        String[] bases = Menu.getBases();
        System.out.println("¿Con qué base arrancamo'?"); // CHOOSE YOUR BASE
        for (int i = 0; i < bases.length; i++) {
            System.out.println((i + 1) + ") " + bases[i]);
        }
        System.out.println("0) Cancelar Plato"); // CANCEL PLATTER
        int baseChoice = input.readInt("Base: ", 0, bases.length);
        if (baseChoice == 0) {
            return null; // additem sees null and goes back to the order screen
        }

        System.out.println("\n¿De qué tamaño lo quiere'?:"); // CHOOSE YOUR SIZE
        for (int size = 1; size <= 3; size++) {
            System.out.println(size + ") " + Menu.getItemSizeNames(size) + " - " + GREEN + Menu.formatMoney(Menu.getBasePrice(size)) + RESET);
        }
        System.out.println("0) Cancelar Plato"); // CANCEL PLATTER
        int size = input.readInt("Tamaño: ", 0, 3); // SIZE
        if (size == 0) {
            return null;
        }

        Item item = new Item(bases[baseChoice - 1], size);
        chooseAllToppings(item);
        customizeItem(item); // Review screen: add more, remove a topping, or finish

        boolean crocante = input.readYesNo("\n¿Lo quiere' bien crocante? (s/n): "); // YOU WANT IT EXTRA CRISPY? (Y/N)
        item.setExtraCrocante(crocante);
        return item;
    }

    // Goes through the four topping groups one after another
    private void chooseAllToppings(Item item) {
        chooseToppings(item, "LAS CARNES", Menu.getMeats(), Topping.MEAT); // MEATS
        chooseToppings(item, "CARNES PREMIUM", Menu.getPremiumToppings(), Topping.PREMIUM); // PREMIUM TOPPINGS
        chooseToppings(item, "EL ACOMPAÑAMIENTO", Menu.getRegularToppings(), Topping.REGULAR); // REGULAR TOPPINGS/MAIN SIDE
        chooseToppings(item, "LAS SALSAS", Menu.getCondiments(), Topping.CONDIMENT); // SAUCES
    }

    // Shows one group of options. Choosing the same one again adds an extra serving.
    private void chooseToppings(Item item, String title, String[] options, String category) {
        boolean done = false;
        while (!done) {
            System.out.println(CYAN + BOLD + "\n--- " + title + " ---" + RESET);
            if (category.equals(Topping.MEAT)) {
                System.out.println(YELLOW + "  Primera porción: " + Menu.formatMoney(Menu.getMeatPrice(item.getSize()))
                        + " | Porción extra: " + Menu.formatMoney(Menu.getExtraMeatPrice(item.getSize())) + RESET); // FIRST SERVING | EXTRA SERVING
            } else if (category.equals(Topping.PREMIUM)) {
                System.out.println(YELLOW + "  Primera porción: " + Menu.formatMoney(Menu.getPremiumPrice(item.getSize()))
                        + " | Porción extra: " + Menu.formatMoney(Menu.getExtraPremiumPrice(item.getSize())) + RESET); // FIRST SERVING | EXTRA SERVING
            } else {
                System.out.println(GREEN + "  Es gratis mio - pide to' lo que te dé la gana" + RESET); // INCLUDED - CHOOSE AS MANY AS YOU LIKE
            }

            for (int i = 0; i < options.length; i++) {
                System.out.println("  " + (i + 1) + ") " + options[i]);
            }
            System.out.println("  0) Ya tamos listo con " + title.toLowerCase()); // DONE WITH

            int choice = input.readInt("Dime a ver: ", 0, options.length); // CHOOSE
            if (choice == 0) {
                done = true;
            } else {
                String name = options[choice - 1];
                boolean alreadyHad = item.hasTopping(name);
                boolean changed = item.addTopping(new Topping(name, category));

                if (!changed) {
                    System.out.println(YELLOW + "  -> Ya tiene " + name + RESET); // ALREADY HAS
                } else if (alreadyHad) {
                    System.out.println(GREEN + "  -> Se agrego extra " + name + RESET); // ADDED EXTRA
                } else {
                    System.out.println(GREEN + "  -> Se agrego " + name + RESET); // ADDED
                }
            }
        }
    }

    // Lets the customer change a signature platter: add toppings or remove one
    private void customizeItem(Item item) {
        boolean done = false;
        while (!done) {
            System.out.println("\n" + item.getDescription());
            System.out.println("Son: " + GREEN + Menu.formatMoney(item.getPrice()) + RESET); // PRICE
            System.out.println("1) Echarle más vaina"); // ADD TOPPINGS
            System.out.println("2) Sacarle algo"); // REMOVE A TOPPING
            System.out.println("0) Ya ta' bien así"); // DONE

            int choice = input.readInt("Klk quiere' mio?: ", 0, 2); // WHAT DO YOU WANT MY FRIEND?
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
            System.out.println(YELLOW + "Este plato no tiene na' pa' quitarle." + RESET); // THIS PLATTER HAS NO TOPPINGS TO REMOVE
            return;
        }
        for (int i = 0; i < toppings.size(); i++) {
            String label = toppings.get(i).getName();
            if (toppings.get(i).isExtra()){
                label = label + " (Extra)";
            }
            System.out.println((i + 1) + ") " + label);
        }
        int choice = input.readInt("¿Cuál le sacamo'? (0 pa' volver): ", 0, toppings.size()); // REMOVE WHICH ONE? (0 TO GO BACK)
        if (choice != 0) {
            String name = toppings.get(choice - 1).getName();
            item.removeTopping(name);
            System.out.println(RED + "Le sacamo' uno de " + name + RESET); // REMOVED ONE OF
        }
    }

    // Signature platter 1
    private Item createCajaFamiliar() {
        System.out.println(YELLOW + BOLD + "\n+----------------------------------------+" + RESET);
        System.out.println(YELLOW + BOLD + "|            CAJA FAMILIAR               |" + RESET);
        System.out.print(YELLOW + BOLD + "+----------------------------------------+" + RESET);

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
        System.out.println(YELLOW + BOLD + "\n+----------------------------------------+" + RESET);
        System.out.println(YELLOW + BOLD + "|           COMBO CHICHARRÓN             |" + RESET);
        System.out.print(YELLOW + BOLD + "+----------------------------------------+" + RESET);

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
        System.out.println(CYAN + BOLD + "|             AGREGAR BEBIDA             |" + RESET); // ADD DRINK
        System.out.println(CYAN + BOLD + "+----------------------------------------+" + RESET);
        System.out.println("¿De qué tamaño la quiere'?:"); // CHOOSE YOUR SIZE
        for (int size = 1; size <= 3; size++) {
            System.out.println(size + ") " + Menu.getDrinkSizeNames(size) + " - " + GREEN + Menu.formatMoney(Menu.getDrinkPrice(size)) + RESET);
        }
        int size = input.readInt("Tamaño: ", 1, 3); // SIZE

        String[] flavors = Menu.getDrinkFlavors();
        System.out.println("\n¿De qué sabor la quiere'?:"); // CHOOSE YOUR FLAVOR
        for (int i = 0; i < flavors.length; i++) {
            System.out.println((i + 1) + ") " + flavors[i]);
        }
        int flavorChoice = input.readInt("Sabor: ", 1, flavors.length); // FLAVOR

        order.addLine(new Drink(flavors[flavorChoice - 1], size));
        System.out.println(GREEN + "Pa' que no te añugues mio." + RESET); // SO YOU DON'T CHOKE MY FRIEND.
    }

    // Add Main Side screen
    private void addMainSide() {
        System.out.println(CYAN + BOLD + "\n+----------------------------------------+" + RESET);
        System.out.println(CYAN + BOLD + "|   METELE SU ACOMPAÑAMIENTO (" + Menu.formatMoney(Menu.getMainSidePrice()) + ")    |" + RESET); // ADD MAIN SIDE (EACH)
        System.out.println(CYAN + BOLD + "+----------------------------------------+" + RESET);
        String[] sides = Menu.getMainSides();
        for (int i = 0; i < sides.length; i++) {
            System.out.println((i + 1) + ") " + sides[i]);
        }
        int choice = input.readInt("Acompañamiento: ", 1, sides.length); // MAIN SIDE

        order.addLine(new MainSide(sides[choice - 1]));
        System.out.println(GREEN + "¡Ya ta'! Acompañamiento agregado." + RESET); // MAIN SIDE ADDED TO YOUR ORDER
    }

    // Checkout screen
    private boolean checkout() {
        if (!order.canCheckout()) {
            System.out.println(RED + "\n¡Wey mio! Cómprame algo antes de pagar." + RESET); // HEY MY FRIEND! BUY SOMETHING BEFORE CHECKOUT
            return false;
        }
        System.out.println(RED + BOLD + "\n==========================================" + RESET);
        System.out.println(RED + BOLD + "                  COBRAR                  " + RESET); // CHECKOUT
        System.out.println(RED + BOLD + "==========================================" + RESET);
        System.out.println(order.getSummaryText());
        System.out.println(RED + BOLD + "==========================================" + RESET);
        System.out.println("1) Dale, confirma la orden"); // CONFIRM ORDER
        System.out.println("0) Cancelar orden"); // CANCEL ORDER

        int choice = input.readInt("Si o que mio?: ", 0, 1); // YES OR WHAT MY FRIEND?
        if (choice == 1) {
            String path = receiptManager.saveReceipt(order);
            System.out.println("\n" + receiptManager.getReceiptText(order));
            if (path != null) {
                System.out.println(GREEN + BOLD + "Orden confirmada. Recibo guardado: " + path + RESET); // ORDER CONFIRMED. RECEIPT SAVED
            } else {
                System.out.println(RED + "Orden confirmada, pero no se pudo guardar el recibo." + RESET); // ORDER CONFIRMED, BUT THE RECEIPT FILE COULD NOT BE SAVED
            }
            System.out.println(YELLOW + BOLD + "¡Gracias de lo mio, buen provecho!" + RESET); // THANK YOU FOR YOUR PURCHASE!
        } else {
            System.out.println(RED + "Orden cancelada." + RESET); // ORDER CANCELED
        }
        order = new Order();
        return true;
    }
}