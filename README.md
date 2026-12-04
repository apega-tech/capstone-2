<img width="1600" height="694" alt="PICA POLLO CHINO UML DIAGRAM" src="https://github.com/user-attachments/assets/1b5b82b3-8f60-47c3-9559-9ad9569e3f62" />
# Pica Pollo Chino POS

A Java console point-of-sale (POS) application for **Pica Pollo Chino**, a Dominican pica pollo and fritura shop.
Customers build custom fried-chicken platters, add drinks and main sides, review the order, and confirm it.
Every confirmed order is saved as a receipt file.

Built for the Year Up LTCA Capstone 2 ("The Custom" version) with Java 17, Maven and IntelliJ IDEA.

## Features

- Home screen that keeps running until you choose Exit
- Build a custom platter one at a time: base, size, meats, premium toppings, regular toppings, sauces, and the Extra Crocante option
- One extra serving per meat or premium topping: choose the same meat or premium topping a second time and it becomes "(Extra)". Extras cost less than the first serving. A third request is ignored
- Regular toppings and sauces are free and can only be added once
- Two signature platters (Caja Familiar and Combo Chicharrón) that the customer can customize
- Drinks in 3 sizes and 5 flavors, and main sides
- Order rule: an order can have zero platters, but then it needs at least one drink or main side. An empty order cannot check out
- Checkout screen shows every line and the total. Confirm saves a receipt and goes Home. Cancel deletes the order and goes Home
- Receipts are saved in `src/main/resources/receipts` as `yyyyMMdd-HHmmss.txt`. Canceled orders make no receipt
- Bad input never crashes the program. It explains the problem and asks again
- Colored text and a welcome banner on the screen (best viewed in the IntelliJ Run window). The receipt file is plain text

## Menu and prices

| Platter size | Price |
|---|---|
| 1) Pequeña | $3.50 |
| 2) Mediana | $7.50 |
| 3) Grande | $9.50 |

The base you choose does not change the price.

| Topping type | Pequeña | Mediana | Grande |
|---|---|---|---|
| Meat, first serving of each kind | $1.00 | $2.00 | $3.00 |
| Meat, extra serving | $0.50 | $1.00 | $1.50 |
| Premium, first serving of each kind | $0.75 | $1.50 | $2.25 |
| Premium, extra serving | $0.30 | $0.60 | $0.90 |
| Regular toppings and sauces | free | free | free |

Extra Crocante costs $0.00.

| Category | Options |
|---|---|
| Bases | Tostones, Papas Fritas, Yuca Frita, Plátanos Maduros |
| Meats | Pica Pollo, Chicharrón de Pollo, Longaniza Frita, Chicharrón de Cerdo, Salami Frito, Alitas de Pollo |
| Premium toppings | Bofe Frito, Queso Frito, Costillitas Fritas, Huevo Frito |
| Regular toppings | Ensalada de Repollo, Tomate Fresco, Cebolla Roja, Pepino, Aguacate, Guineo, Pastelito de Pollo, Pastelito de Res, Pastelito de Queso, Quipes, Lechuga |
| Sauces | Salsa Rosada, Picante, Cachu, Mayonesa, Wasakaka, Chimichurri |
| Drink flavors | Morir Soñando, Jugo de Chinola, Jugo de Limón, Soda, Agua |
| Main sides | Arroz Blanco, Moro de Guandules, Chofán |

Drinks: Pequeña $2.00, Mediana $2.50, Grande $3.00. Main sides: $1.50 each.

Example: Mediana + Tostones + Alitas de Pollo (extra) + Queso Frito (extra) = 7.50 + 2.00 + 1.00 + 1.50 + 0.60 = **$12.60**

## Example receipt

```
==========================================
 *  P I C A   P O L L O   C H I N O  *
   Sabor Dominicano & Jugos Naturales   
==========================================
Fecha y Hora : 2026-12-04 15:30:45
------------------------------------------
DETALLE DE LA ORDEN:

1) Plato MEDIANA - Tostones
   Carne: Alitas de Pollo (Extra)
   Premium: Queso Frito
   Precio: $12.60

TOTAL: $12.60
------------------------------------------
           Con Dios de lo mio!            
==========================================
```

## How to run

You need Java 17 or newer and IntelliJ IDEA (or Maven).

1. Clone the project: `git clone https://github.com/apega-tech/capstone-2.git`
2. Open the folder in IntelliJ IDEA and wait for Maven to finish loading.
3. Open `src/main/java/com/pluralsight/Main.java` and click the green Run arrow.

Or from a terminal with Maven installed:

```
mvn compile
java -cp target/classes com.pluralsight.Main
```

To run the tests, right-click `PricingTest` in IntelliJ and choose **Run 'PricingTest'**.

## How it works

All classes are in the package `com.pluralsight`.

| Class | Job |
|---|---|
| `Main` | Starts the program |
| `UserInterface` | Every screen and menu |
| `ConsoleInput` | Reads what the user types and keeps asking until it is valid |
| `Menu` | Holds every option list and price in one place |
| `Valuable` | Interface: anything with a price and a description |
| `Item` | A platter. Its price is the size price plus the price of each topping |
| `Topping` | One topping with a name, a category and an extra flag |
| `Drink` | A drink with a flavor and size |
| `MainSide` | A main side |
| `Order` | The list of platters, drinks and main sides, the total, and the checkout rule |
| `ReceiptManager` | Writes the receipt file and builds the receipt text |

### Design decisions

- **Extra servings with a flag.** Each topping appears once in the platter's list. Meat and premium toppings have an `extra` flag. When the customer picks the same meat or premium topping again, `Item.addTopping` turns the flag on, and the price adds the lower extra price. A third request returns `false` and is ignored. Regular toppings and sauces are free, so they cannot be extra.
- **One interface for the order.** `Item`, `Drink` and `MainSide` implement `Valuable`, so `Order` keeps them all in one `ArrayList<Valuable>` and adds up the total without knowing which kind each line is. `instanceof` is used to check the checkout rule.
- **All prices in `Menu`.** A price change touches one file.
- **`BigDecimal` for money.** It avoids the rounding errors `double` can have.
- **Signature platters are methods, not subclasses.** A signature platter is a pre-configured `Item`, so no subclass is needed. A subclass would also work, but the only difference between signature platters is their starting toppings, so extra classes would repeat code.
- **Plain text receipts.** The screen version adds color. The file version has no color codes, so it opens cleanly in any text editor.

## Class Diagram

![Pica Pollo Chino POS - Class Diagram](path/to/UML.jpeg)

## Git workflow

Work was done on feature branches (for example `feature/item-model`, `feature/order`, `feature/checkout`, `feature/receipt`) and merged into `main` with merge commits.

## Author

Anastacia Pena - [GitHub](https://github.com/apega-tech)
