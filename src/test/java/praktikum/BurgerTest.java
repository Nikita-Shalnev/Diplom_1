package praktikum;

import org.junit.Before;
import org.junit.Test;
import org.mockito.Mockito;

import static org.junit.Assert.*;

public class BurgerTest {

    private Burger burger;

    @Before
    public void setUp() {
        burger = new Burger();
    }

    @Test
    public void testSetBuns() {
        Bun newBun = Mockito.mock(Bun.class);
        burger.setBuns(newBun);

        assertSame(newBun, burger.bun);
    }

    @Test
    public void testAddIngredientShouldIncreaseListSize() {
        Ingredient ingredient = Mockito.mock(Ingredient.class);

        burger.addIngredient(ingredient);

        assertEquals(1, burger.ingredients.size());
    }

    @Test
    public void testAddIngredientShouldAddCorrectIngredient() {
        Ingredient ingredient = Mockito.mock(Ingredient.class);

        burger.addIngredient(ingredient);

        assertSame(ingredient, burger.ingredients.get(0));
    }

    @Test
    public void testRemoveIngredientShouldDecreaseListSize() {
        Ingredient firstIngredient = Mockito.mock(Ingredient.class);
        Ingredient secondIngredient = Mockito.mock(Ingredient.class);
        burger.addIngredient(firstIngredient);
        burger.addIngredient(secondIngredient);

        burger.removeIngredient(0);

        assertEquals(1, burger.ingredients.size());
    }

    @Test
    public void testRemoveIngredientShouldRemoveCorrectElement() {
        Ingredient firstIngredient = Mockito.mock(Ingredient.class);
        Ingredient secondIngredient = Mockito.mock(Ingredient.class);
        burger.addIngredient(firstIngredient);
        burger.addIngredient(secondIngredient);

        burger.removeIngredient(0);

        assertSame(secondIngredient, burger.ingredients.get(0));
    }

    @Test
    public void testMoveIngredientShouldChangeOrderFirstToLast() {
        Ingredient firstIngredient = Mockito.mock(Ingredient.class);
        Ingredient secondIngredient = Mockito.mock(Ingredient.class);
        Ingredient thirdIngredient = Mockito.mock(Ingredient.class);
        burger.addIngredient(firstIngredient);
        burger.addIngredient(secondIngredient);
        burger.addIngredient(thirdIngredient);

        burger.moveIngredient(0, 2);

        assertSame(secondIngredient, burger.ingredients.get(0));
    }

    @Test
    public void testMoveIngredientShouldChangeOrderSecondElementBecomesFirst() {
        Ingredient firstIngredient = Mockito.mock(Ingredient.class);
        Ingredient secondIngredient = Mockito.mock(Ingredient.class);
        Ingredient thirdIngredient = Mockito.mock(Ingredient.class);
        burger.addIngredient(firstIngredient);
        burger.addIngredient(secondIngredient);
        burger.addIngredient(thirdIngredient);

        burger.moveIngredient(0, 2);

        assertSame(thirdIngredient, burger.ingredients.get(1));
    }

    @Test
    public void testMoveIngredientShouldChangeOrderFirstElementBecomesLast() {
        Ingredient firstIngredient = Mockito.mock(Ingredient.class);
        Ingredient secondIngredient = Mockito.mock(Ingredient.class);
        Ingredient thirdIngredient = Mockito.mock(Ingredient.class);
        burger.addIngredient(firstIngredient);
        burger.addIngredient(secondIngredient);
        burger.addIngredient(thirdIngredient);

        burger.moveIngredient(0, 2);

        assertSame(firstIngredient, burger.ingredients.get(2));
    }

    @Test
    public void testGetReceiptShouldContainBunName() {
        Bun bun = Mockito.mock(Bun.class);
        Mockito.when(bun.getName()).thenReturn("black bun");
        Mockito.when(bun.getPrice()).thenReturn(100f);

        burger.setBuns(bun);

        String receipt = burger.getReceipt();

        assertTrue(receipt.contains("(==== black bun ====)"));
    }

    @Test
    public void testGetReceiptShouldContainIngredientTypeAndName() {
        Bun bun = Mockito.mock(Bun.class);
        Mockito.when(bun.getName()).thenReturn("black bun");
        Mockito.when(bun.getPrice()).thenReturn(100f);

        Ingredient sauce = Mockito.mock(Ingredient.class);
        Mockito.when(sauce.getType()).thenReturn(IngredientType.SAUCE);
        Mockito.when(sauce.getName()).thenReturn("hot sauce");
        Mockito.when(sauce.getPrice()).thenReturn(50f);

        burger.setBuns(bun);
        burger.addIngredient(sauce);

        String receipt = burger.getReceipt();

        assertTrue(receipt.contains("= sauce hot sauce ="));
    }

    @Test
    public void testGetReceiptShouldContainPriceLabel() {
        Bun bun = Mockito.mock(Bun.class);
        Mockito.when(bun.getName()).thenReturn("black bun");
        Mockito.when(bun.getPrice()).thenReturn(100f);

        Ingredient sauce = Mockito.mock(Ingredient.class);
        Mockito.when(sauce.getType()).thenReturn(IngredientType.SAUCE);
        Mockito.when(sauce.getName()).thenReturn("hot sauce");
        Mockito.when(sauce.getPrice()).thenReturn(50f);

        burger.setBuns(bun);
        burger.addIngredient(sauce);

        String receipt = burger.getReceipt();

        assertTrue(receipt.contains("Price:"));
    }

    @Test
    public void testGetReceiptShouldContainCorrectTotalPrice() {
        Bun bun = Mockito.mock(Bun.class);
        Mockito.when(bun.getName()).thenReturn("black bun");
        Mockito.when(bun.getPrice()).thenReturn(100f);

        Ingredient sauce = Mockito.mock(Ingredient.class);
        Mockito.when(sauce.getType()).thenReturn(IngredientType.SAUCE);
        Mockito.when(sauce.getName()).thenReturn("hot sauce");
        Mockito.when(sauce.getPrice()).thenReturn(50f);

        burger.setBuns(bun);
        burger.addIngredient(sauce);

        String receipt = burger.getReceipt();

        assertTrue(receipt.contains("250"));
    }
}