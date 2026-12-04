package com.pluralsight;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;

/**
 * Automated JUnit 5 tests verifying platter pricing rules, extra topping logic,
 * drink and main side prices, order totals, and checkout eligibility rules.
 */
public class PricingTest {
    // Verifies a base platter with no toppings only charges the size price ($7.50 for Mediana)
    @Test
    public void platterWithNoToppingsCostsOnlyTheSizePrice(){
        Item item = new Item("Tostones", 2);
        Assertions.assertEquals(new BigDecimal("7.50"), item.getPrice());
    }

    /**
     * Verifies the exact scenario from the spec: Mediana Tostones + 2x Alitas + 2x Queso Frito = $12.60
     * Breakdown: $7.50 (base) + $2.00 (1st meat) + $1.00 (extra meat) + $1.50 (1st premium) + $0.60 (extra premium)
     */
    @Test
    public void requiredExampleCosts1260(){
        Item item = new Item("Tostones", 2);
        item.addTopping(new Topping("Alitas de Pollo", Topping.MEAT));
        item.addTopping(new Topping("Alitas de Pollo", Topping.MEAT));
        item.addTopping(new Topping("Queso Frito", Topping.PREMIUM));
        item.addTopping(new Topping("Queso Frito", Topping.PREMIUM));
        Assertions.assertEquals(new BigDecimal("12.60"), item.getPrice());
    }

    // Verifies the first serving of a meat charges the standard meat price ($2.00 for size 2 -> $9.50 total)
    @Test
    public void firstServingOfOneMeatChargesTheMeatPrice() {
        Item item = new Item("Tostones", 2);
        item.addTopping(new Topping("Pica Pollo", Topping.MEAT));
        Assertions.assertEquals(new BigDecimal("9.50"), item.getPrice());
    }

    // Verifies adding a second serving of the same meat charges the extra meat price ($1.00 for size 2 -> $10.50 total)
    @Test
    public void secondServingOfTheSameMeatChargesTheExtraPrice(){
        Item item = new Item("Tostones", 2);
        item.addTopping(new Topping("Pica Pollo", Topping.MEAT));
        item.addTopping(new Topping("Pica Pollo", Topping.MEAT));
        Assertions.assertEquals(new BigDecimal("10.50"), item.getPrice());
    }

    // Verifies two distinct meats each charge their first-serving meat price rather than an extra price ($11.50 total)
    @Test
    public void twoDifferentMeatsEachChargeTheMeatPrice(){
        Item item = new Item("Tostones", 2);
        item.addTopping(new Topping("Pica Pollo", Topping.MEAT));
        item.addTopping(new Topping("Salami Frito", Topping.MEAT));
        Assertions.assertEquals(new BigDecimal("11.50"), item.getPrice());
    }

    // Verifies regular toppings (even repeated) and condiments stay $0.00 ($3.50 base price for size 1)
    @Test
    public void regularToppingsAndSaucesAreFreeEvenWhenExtra(){
        Item item = new Item("Yuca Frita", 1);
        item.addTopping(new Topping("Aguacate", Topping.REGULAR));
        item.addTopping(new Topping("Aguacate", Topping.REGULAR));
        item.addTopping(new Topping("Picante", Topping.CONDIMENT));
        Assertions.assertEquals(new BigDecimal("3.50"), item.getPrice());
    }

    // Verifies removeTopping removes the most recently added serving first (extra comes off, leaving first serving)
    @Test
    public void removingTheExtraServingLowersThePrice() {
        Item item = new Item("Tostones", 3);
        item.addTopping(new Topping("Queso Frito", Topping.PREMIUM));
        item.addTopping(new Topping("Queso Frito", Topping.PREMIUM));
        item.removeTopping("Queso Frito");
        // Grande base ($9.50) + first premium serving ($2.25) = $11.75
        Assertions.assertEquals(new BigDecimal("11.75"), item.getPrice());
    }

    // Verifies Drink and MainSide use the Menu prices ($3.00 for Grande drink, $1.50 for main side)
    @Test
    public void drinkAndMainSidePricesAreCorrect(){
        Assertions.assertEquals(new BigDecimal("3.00"), new Drink("Soda", 3).getPrice());
        Assertions.assertEquals(new BigDecimal("1.50"), new MainSide("Chofán").getPrice());
    }

    // Verifies Order adds up every line correctly ($3.50 + $2.50 + $1.50 = $7.50)
    @Test
    public void orderTotalAddsEveryLine() {
        Order order = new Order();
        order.addLine(new Item("Tostones", 1));
        order.addLine(new Drink("Agua", 2));
        order.addLine(new MainSide("Arroz Blanco"));
        Assertions.assertEquals(new BigDecimal("7.50"), order.getTotal());
    }

    // Verifies checkout blocks empty orders while allowing platter-only, drink-only, or side-only orders
    @Test
    public void checkoutRuleNeedsAPlatterOrADrinkOrASide(){
        Order empty = new Order();
        Assertions.assertFalse(empty.canCheckout());

        Order drinkOnly = new Order();
        drinkOnly.addLine(new Drink("Soda", 1));
        Assertions.assertTrue(drinkOnly.canCheckout());

        Order sideOnly = new Order();
        sideOnly.addLine(new MainSide("Chofán"));
        Assertions.assertTrue(sideOnly.canCheckout());

        Order platterOnly = new Order();
        platterOnly.addLine(new Item("Yuca Frita", 2));
        Assertions.assertTrue(platterOnly.canCheckout());
    }

    // Verifies a regular topping can't be added twice
    @Test
    public void aRegularToppingCannotBeAddedTwice() {
        Item item = new Item("Yuca Frita", 1);
        item.addTopping(new Topping("Aguacate", Topping.REGULAR));
        boolean second = item.addTopping(new Topping("Aguacate", Topping.REGULAR));
        Assertions.assertFalse(second);
        Assertions.assertEquals(1, item.getToppings().size());
    }

    // Verifies a meat can only be extra once (3rd request ignored) -> $10.50
    @Test
    public void aMealCanOnlyBeExtraOnce() {
        Item item = new Item("Tostones", 2);
        item.addTopping(new Topping("Pica Pollo", Topping.MEAT));
        item.addTopping(new Topping("Pica Pollo", Topping.MEAT));
        item.addTopping(new Topping("Pica Pollo", Topping.MEAT));
        Assertions.assertEquals(1, item.getToppings().size());
        Assertions.assertEquals(new BigDecimal("10.50"), item.getPrice());
    }

    // Verifies only the extra serving is labeled "(Extra)" in the description, not every topping.
    @Test
    public void onlyTheExtraToppingSaysExtraInTheDescription() {
        Item item = new Item("Tostones", 2);
        item.addTopping(new Topping("Pica Pollo", Topping.MEAT));
        item.addTopping(new Topping("Pica Pollo", Topping.MEAT));
        item.addTopping(new Topping("Salami Frito", Topping.MEAT));
        String description = item.getDescription();
        Assertions.assertTrue(description.contains("Pica Pollo (Extra)"));
        Assertions.assertTrue(description.contains("Salami Frito (Extra)"));
    }
}