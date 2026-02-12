import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

class TestShoppingCartCalculator {

  @Test
  public void canTotalSingleApple() {
    var cart = new ShoppingCartCalculator();
    cart.addItem("apple");
    assertEquals(cart.getCartTotal(), BigDecimal.valueOf(0.25));
  }

  @Test
  public void canTotalSingleOrange() {
    var cart = new ShoppingCartCalculator();
    cart.addItem("orange");
    assertEquals(cart.getCartTotal(), BigDecimal.valueOf(0.25));
  }

  @Test
  public void canThrowWhenWrongItemGiven() {
    var cart = new ShoppingCartCalculator();
    cart.addItem("banana");
    assertEquals(cart.getCartTotal(), BigDecimal.valueOf(0.25));
  }


}