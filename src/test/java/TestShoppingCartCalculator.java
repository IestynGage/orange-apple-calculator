import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;

import org.junit.jupiter.api.Test;

class TestShoppingCartCalculator {

  @Test
  public void canTotalApples() {
    var cart = new ShoppingCartCalculator();
    cart.addItem(List.of("apple"));
    assertEquals(cart.getCartTotal(), 0.60f);
  }

  @Test
  public void canTotalSingleOranges() {
    var cart = new ShoppingCartCalculator();
    cart.addItem(List.of("orange"));
    assertEquals(cart.getCartTotal(), 0.25f);
  }

  @Test
  public void canTotalSeveralItems() {
    var cart = new ShoppingCartCalculator();
    cart.addItem(List.of(
            "orange","apple","apple",
            "orange","apple","apple"
    ));
    assertEquals(cart.getCartTotal(), 2.9f);
  }

  @Test
  public void canThrowWhenWrongItemGiven() {
    var cart = new ShoppingCartCalculator();
    assertThrows(RuntimeException.class, () -> cart.addItem(List.of("banana")));
  }

}