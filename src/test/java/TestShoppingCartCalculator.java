import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;

import org.junit.jupiter.api.Test;

class TestShoppingCartCalculator {

  @Test
  public void canTotalSingleApple() {
    var cart = new ShoppingCartCalculator();
    cart.addItem(List.of("apple"));
    assertEquals(0.60f, cart.getCartTotal());
  }

  @Test
  public void canTotalAppleDeal() {
    var cart = new ShoppingCartCalculator();
    cart.addItem(List.of("apple", "apple"));
    assertEquals(0.60f, cart.getCartTotal());
  }

  @Test
  public void canTotalSingleOrange() {
    var cart = new ShoppingCartCalculator();
    cart.addItem(List.of("orange", "orange", "orange"));
    assertEquals(0.5f, cart.getCartTotal());
  }

  @Test
  public void canTotalSeveralItems() {
    var cart = new ShoppingCartCalculator();
    cart.addItem(List.of(
            "orange","apple","orange",
            "orange","apple","apple",
            "orange"
    ));
    var orangeCosts = 0.75f;
    var appleCosts = 1.20f;
    assertEquals(orangeCosts + appleCosts, cart.getCartTotal());
  }

  @Test
  public void canThrowWhenWrongItemGiven() {
    var cart = new ShoppingCartCalculator();
    assertThrows(RuntimeException.class, () -> cart.addItem(List.of("banana")));
  }

}