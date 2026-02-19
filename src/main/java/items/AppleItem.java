package items;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class AppleItem implements ShopItem {

  private final BigDecimal COST_PER_APPLE = new BigDecimal("0.6");

  @Override
  public BigDecimal getCostOfAllItems(final Integer amount) {
    var deals = Math.floor((double) amount / 2);
    return COST_PER_APPLE.multiply(BigDecimal.valueOf( (deals + amount % 2))).setScale(2, RoundingMode.DOWN);
  }

  @Override
  public String getName() {
    return "apple";
  }
}
