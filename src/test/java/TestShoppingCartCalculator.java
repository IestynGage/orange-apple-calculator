import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

class TestShoppingCartCalculator {

  @Test
  public void canTotalSingleApple() {
    var cart = new ShoppingCartCalculator();
    cart.addItem("apple");
    assertEquals(cart.getCartTotal(), 0.25f);
  }

  @Test
  public void canTotalSingleOrange() {
    var cart = new ShoppingCartCalculator();
    cart.addItem("orange");
    assertEquals(cart.getCartTotal(), 0.6f);
  }

  @Test
  public void canThrowWhenWrongItemGiven() {
    var cart = new ShoppingCartCalculator();
    assertThrows(RuntimeException.class, () -> cart.addItem("banana"));
  }

}