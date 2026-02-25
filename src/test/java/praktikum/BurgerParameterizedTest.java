package praktikum;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.mockito.Mockito;

import java.util.Arrays;
import java.util.Collection;

import static org.junit.Assert.assertEquals;

@RunWith(Parameterized.class)
public class BurgerParameterizedTest {

    private Burger burger;

    private final float bunPrice;
    private final float firstIngredientPrice;
    private final float secondIngredientPrice;
    private final float expectedTotal;

    public BurgerParameterizedTest(float bunPrice, float firstIngredientPrice,
                                   float secondIngredientPrice, float expectedTotal) {
        this.bunPrice = bunPrice;
        this.firstIngredientPrice = firstIngredientPrice;
        this.secondIngredientPrice = secondIngredientPrice;
        this.expectedTotal = expectedTotal;
    }

    @Parameterized.Parameters(name = "Цена булки: {0}, цена ингредиента 1: {1}, " +
            "цена ингредиента 2: {2}, ожидаемая цена: {3}")
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][]{
                {100f, 10f, 20f, 230f},
                {200f, 0f, 5.5f, 405.5f},
        });
    }

    @Before
    public void setUp() {
        burger = new Burger();
    }

    private Bun mockBunWithPrice(float price) {
        Bun bun = Mockito.mock(Bun.class);
        Mockito.when(bun.getPrice()).thenReturn(price);
        return bun;
    }

    private Ingredient mockIngredientWithPrice(float price) {
        Ingredient ingredient = Mockito.mock(Ingredient.class);
        Mockito.when(ingredient.getPrice()).thenReturn(price);
        return ingredient;
    }

    @Test
    public void testGetPriceWithDifferentCombinations() {
        burger.setBuns(mockBunWithPrice(bunPrice));
        burger.addIngredient(mockIngredientWithPrice(firstIngredientPrice));
        burger.addIngredient(mockIngredientWithPrice(secondIngredientPrice));

        assertEquals(expectedTotal, burger.getPrice(), 0.001f);
    }
}