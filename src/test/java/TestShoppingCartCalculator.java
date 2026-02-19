import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.params.provider.Arguments.arguments;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class TestShoppingCartCalculator {

  @ParameterizedTest
  @MethodSource("appleDealProvider")
  public void canTotalAppleDeal(final List<String> items, final BigDecimal expectedTotal) {
    var cart = new ShoppingCartCalculator();
    cart.addItem(items);
    assertEquals(expectedTotal, cart.getCartTotal());
  }

  static Stream<Arguments> appleDealProvider() {
    return Stream.of(
            arguments(List.of("apple"), new BigDecimal("0.60")),
            arguments(List.of("apple", "apple"), new BigDecimal("0.60")),
            arguments(List.of("apple", "apple", "apple"), new BigDecimal("1.20")),
            arguments(List.of("apple", "apple", "apple", "apple"), new BigDecimal("1.20")),
            arguments(List.of("apple", "apple", "apple", "apple", "apple"), new BigDecimal("1.80")),
            arguments(List.of("apple", "apple", "apple", "apple", "apple", "apple"), new BigDecimal("1.80"))
    );
  }

  @ParameterizedTest
  @MethodSource("orangeDealProvider")
  public void canTotalOrangeDeal(final List<String> items, final BigDecimal expectedTotal) {
    var cart = new ShoppingCartCalculator();
    cart.addItem(items);
    assertEquals(expectedTotal, cart.getCartTotal());
  }

  static Stream<Arguments> orangeDealProvider() {
    return Stream.of(
            arguments(List.of("orange"), new BigDecimal("0.25")),
            arguments(List.of("orange", "orange"), new BigDecimal("0.50")),
            arguments(List.of("orange", "orange", "orange"), new BigDecimal("0.50")),
            arguments(List.of("orange", "orange", "orange", "orange"), new BigDecimal("0.75")),
            arguments(List.of("orange", "orange", "orange", "orange", "orange"), new BigDecimal("1.00")),
            arguments(List.of("orange", "orange", "orange", "orange", "orange", "orange"), new BigDecimal("1.00"))
    );
  }

  @ParameterizedTest
  @MethodSource("mixDealProvider")
  public void canTotalSeveralItems(final List<String> items, final BigDecimal expectedTotal) {
    var cart = new ShoppingCartCalculator();
    cart.addItem(items);
    assertEquals(expectedTotal, cart.getCartTotal());
  }

  static Stream<Arguments> mixDealProvider() {
    return Stream.of(
            arguments(List.of("orange","apple","orange","orange","apple","apple","orange"), new BigDecimal("1.95")),
            arguments(List.of("orange","apple"), new BigDecimal("0.85"))
    );
  }

  @Test
  public void canThrowWhenWrongItemGiven() {
    var cart = new ShoppingCartCalculator();
    assertThrows(RuntimeException.class, () -> cart.addItem(List.of("banana")));
  }

}